# Documentation API - Endpoints, Tests, Resultats

Base URL: http://localhost:8080/api

## Authentification

### POST /api/auth/login
But: Authentifier un utilisateur et retourner un token JWT.

Requete (exemple):
```bash
curl -X POST "http://localhost:8080/api/auth/login" \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123"}'
```

Reponse attendue (200):
```json
{
  "token": "<JWT>",
  "username": "admin"
}
```

En cas d'echec (401):
- Mauvais identifiants
- Profil local non actif (admin seed non cree)

---

## Authentification pour les autres endpoints
Tous les endpoints ci-dessous (sauf login) necessitent:

Header:
```
Authorization: Bearer <JWT>
```

---

## Partenaires

### GET /api/partners
But: Lister les partenaires (pagination et recherche).

Requete (exemple):
```bash
curl -X GET "http://localhost:8080/api/partners?page=0&size=10&sortBy=applicationName&direction=asc" \
  -H "Authorization: Bearer <JWT>"
```

Reponse attendue (200):
```json
{
  "content": [
    {
      "applicationId": 1,
      "applicationName": "UTB",
      "info": {
        "id": 1,
        "applicationId": 1,
        "nif": "NIF-UTB-001",
        "domaineActivite": "Banque",
        "emailEntite": "contact@utb.tg",
        "adresseEntite": "Lome"
      }
    }
  ],
  "pageable": {
    "pageNumber": 0,
    "pageSize": 10
  },
  "totalElements": 1,
  "totalPages": 1
}
```

---

## Infos Partenaires

### GET /api/partners/{partnerId}/info
But: Recuperer les infos d'un partenaire.

Requete (exemple):
```bash
curl -X GET "http://localhost:8080/api/partners/1/info" \
  -H "Authorization: Bearer <JWT>"
```

Reponse attendue (200):
```json
{
  "id": 1,
  "applicationId": 1,
  "nif": "NIF-UTB-001",
  "domaineActivite": "Banque",
  "emailEntite": "contact@utb.tg",
  "adresseEntite": "Lome"
}
```

### GET /api/partners/info
But: Lister toutes les infos partenaires.

Requete (exemple):
```bash
curl -X GET "http://localhost:8080/api/partners/info" \
  -H "Authorization: Bearer <JWT>"
```

Reponse attendue (200):
```json
[
  {
    "id": 1,
    "applicationId": 1,
    "nif": "NIF-UTB-001",
    "domaineActivite": "Banque",
    "emailEntite": "contact@utb.tg",
    "adresseEntite": "Lome"
  }
]
```

---

## Transactions

### GET /api/transactions
But: Lister toutes les transactions.

Requete (exemple):
```bash
curl -X GET "http://localhost:8080/api/transactions" \
  -H "Authorization: Bearer <JWT>"
```

Reponse attendue (200):
```json
[
  {
    "id": 1,
    "apiEndpoint": "/v1/kyc",
    "amount": 1000,
    "status": "VALIDATED",
    "partnerName": "UTB"
  }
]
```

---

## Factures

### POST /api/invoices/generate
But: Generer une facture pour un partenaire et une periode.

Requete (exemple):
```bash
curl -X POST "http://localhost:8080/api/invoices/generate" \
  -H "Authorization: Bearer <JWT>" \
  -H "Content-Type: application/json" \
  -d '{
    "partnerId": 1,
    "periodStart": "2026-03-01",
    "periodEnd": "2026-03-31",
    "taxRate": 18
  }'
```

Reponse attendue (200):
```json
{
  "id": 1,
  "invoiceNumber": "INV-2026-1",
  "partnerName": "UTB",
  "amountHt": 1000,
  "taxRate": 18,
  "amountTtc": 1180,
  "status": "EMITTED"
}
```

### GET /api/invoices
But: Lister toutes les factures.

Requete (exemple):
```bash
curl -X GET "http://localhost:8080/api/invoices" \
  -H "Authorization: Bearer <JWT>"
```

Reponse attendue (200):
```json
[
  {
    "id": 1,
    "invoiceNumber": "INV-2026-1",
    "partnerName": "UTB",
    "amountHt": 1000,
    "taxRate": 18,
    "amountTtc": 1180,
    "status": "EMITTED"
  }
]
```

### GET /api/invoices/{id}/download
But: Telecharger la facture au format PDF.

Requete (exemple):
```bash
curl -X GET "http://localhost:8080/api/invoices/1/download" \
  -H "Authorization: Bearer <JWT>" \
  -o invoice.pdf
```

Reponse attendue (200):
- Fichier PDF telecharge (invoice.pdf)

---

## Paiements

### POST /api/payments
But: Enregistrer un paiement.

Requete (exemple):
```bash
curl -X POST "http://localhost:8080/api/payments" \
  -H "Authorization: Bearer <JWT>" \
  -H "Content-Type: application/json" \
  -d '{
    "invoiceId": 1,
    "amount": 1180,
    "paymentMethod": "BANK_TRANSFER",
    "paymentDate": "2026-03-31"
  }'
```

Reponse attendue (200):
```json
{
  "id": 1,
  "invoiceId": 1,
  "amount": 1180,
  "paymentMethod": "BANK_TRANSFER",
  "paymentDate": "2026-03-31"
}
```

---

## Tarification API

### GET /api/pricing
But: Lister tous les tarifs.

Requete (exemple):
```bash
curl -X GET "http://localhost:8080/api/pricing" \
  -H "Authorization: Bearer <JWT>"
```

Reponse attendue (200):
```json
[
  {
    "id": 1,
    "endpointName": "/v1/kyc",
    "unitPrice": 1000,
    "description": "Tarif test"
  }
]
```

---

## Dashboard

### GET /api/dashboard
But: Retourner un resume global.

Requete (exemple):
```bash
curl -X GET "http://localhost:8080/api/dashboard" \
  -H "Authorization: Bearer <JWT>"
```

Reponse attendue (200):
```json
{
  "totalPartners": 2,
  "totalTransactions": 10,
  "totalInvoices": 3,
  "totalPayments": 1
}
```

### GET /api/dashboard/partners-ranking
But: Classer les partenaires selon leur consommation d'API et leurs paiements.

Requete (exemple):
```bash
curl -X GET "http://localhost:8080/api/dashboard/partners-ranking" \
  -H "Authorization: Bearer <JWT>"
```

Reponse attendue (200):
```json
[
  {
    "partnerId": 1,
    "applicationName": "UTB",
    "totalTransactions": 120,
    "totalTransactionAmount": 240000,
    "totalPaidAmount": 180000
  }
]
```

### GET /api/dashboard/delinquent-payments
But: Lister les partenaires avec des factures impayees ou partiellement payees.

Requete (exemple):
```bash
curl -X GET "http://localhost:8080/api/dashboard/delinquent-payments" \
  -H "Authorization: Bearer <JWT>"
```

Reponse attendue (200):
```json
[
  {
    "partnerId": 1,
    "applicationName": "UTB",
    "unpaidInvoiceCount": 2,
    "totalInvoiced": 150000,
    "totalPaid": 50000,
    "totalOutstanding": 100000
  }
]
```

### GET /api/dashboard/financial-summary
But: Resume financier consolide du systeme.

Requete (exemple):
```bash
curl -X GET "http://localhost:8080/api/dashboard/financial-summary" \
  -H "Authorization: Bearer <JWT>"
```

Reponse attendue (200):
```json
{
  "totalInvoices": 5,
  "totalInvoiced": 250000,
  "totalPaid": 180000,
  "totalOutstanding": 70000
}
```

### GET /api/dashboard/transactions-summary
But: Resume des transactions par periode et par type.

Requete (exemple):
```bash
curl -X GET "http://localhost:8080/api/dashboard/transactions-summary" \
  -H "Authorization: Bearer <JWT>"
```

Reponse attendue (200):
```json
{
  "totalTransactions": 120,
  "totalAmount": 240000,
  "byType": [
    {"apiEndpoint": "/v1/kyc", "totalTransactions": 80, "totalAmount": 160000}
  ],
  "byPeriod": [
    {"period": "2026-03", "totalTransactions": 120, "totalAmount": 240000}
  ]
}
```

---

## Historique des factures

### GET /api/invoice-history
But: Lister l'historique des modifications des factures.

Requete (exemple):
```bash
curl -X GET "http://localhost:8080/api/invoice-history" \
  -H "Authorization: Bearer <JWT>"
```

Reponse attendue (200):
```json
[
  {
    "id": 1,
    "invoiceId": 1,
    "modifiedBy": "admin",
    "modifiedAt": "2026-03-01T10:00:00",
    "changesDescription": "Status changed to PAID"
  }
]
```

---

## Codes d'erreur courants
- 401 Unauthorized: Token manquant ou invalide
- 404 Not Found: Ressource introuvable
- 500 Internal Server Error: Erreur serveur ou donnees manquantes

---

## Remarque
Les exemples ci-dessus sont bases sur les seeders locaux et sur les schemas actuels. Les valeurs peuvent varier selon l'environnement.
