# Endpoints API

Base URL: `/api`

## Authentification

- `POST /api/auth/login`  
  Description: Authentifie l'administrateur et retourne un JWT.
  Body JSON:
  - `username` (string)
  - `password` (string)

## Partenaires (apim_metrics)

- `POST /api/partners`  
  Description: Cree un partenaire a partir de `application_name`.
  Body JSON:
  - `applicationName` (string)

- `GET /api/partners`  
  Description: Liste tous les partenaires.

- `PUT /api/partners/{partnerId}/info`  
  Description: Cree ou met a jour les infos d'un partenaire.
  Body JSON:
  - `nif` (string)
  - `domaineActivite` (string)
  - `emailEntite` (string)
  - `adresseEntite` (string)

- `GET /api/partners/{partnerId}/info`  
  Description: Recupere les infos d'un partenaire.

- `GET /api/partners/info`  
  Description: Liste toutes les infos des partenaires.

## Transactions

- `POST /api/transactions`  
  Description: Cree une transaction.
  Body JSON:
  - `partnerId` (number)
  - `ipAddress` (string)
  - `apiEndpoint` (string)
  - `amount` (number)
  - `status` (string)

- `GET /api/transactions`  
  Description: Liste toutes les transactions.

## Factures

- `POST /api/invoices/generate`  
  Description: Genere une facture pour un partenaire sur une periode donnee.
  Body JSON:
  - `partnerId` (number)
  - `periodStart` (date, format `YYYY-MM-DD`)
  - `periodEnd` (date, format `YYYY-MM-DD`)
  - `taxRate` (number)

- `GET /api/invoices`  
  Description: Liste toutes les factures.

- `GET /api/invoices/{id}/download`  
  Description: Telecharge la facture au format PDF.

## Paiements

- `POST /api/payments`  
  Description: Enregistre un paiement.
  Body JSON:
  - `invoiceId` (number)
  - `amount` (number)
  - `paymentMethod` (string)
  - `paymentDate` (date, format `YYYY-MM-DD`)

## Tarification API

- `POST /api/pricing`  
  Description: Cree un tarif pour un endpoint.
  Body JSON:
  - `endpointName` (string)
  - `unitPrice` (number)
  - `description` (string)

- `GET /api/pricing`  
  Description: Liste tous les tarifs.

## Dashboard

- `GET /api/dashboard`  
  Description: Retourne un resume global (partenaires, transactions, factures, paiements).

## Historique des factures

- `GET /api/invoice-history`  
  Description: Liste l'historique des modifications de factures.
