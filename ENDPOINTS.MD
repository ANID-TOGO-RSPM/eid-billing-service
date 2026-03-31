# Endpoints API

Base URL: `/api`

## Authentification

- `POST /api/auth/login`  
  Description: Authentifie l'administrateur et retourne un JWT.
  Body JSON:
  - `username` (string)
  - `password` (string)

## Partenaires (apim_metrics)

- `GET /api/partners`  
  Description: Liste les partenaires avec pagination et recherche.
  Query params:
  - `applicationName` (string, optionnel)
  - `page` (number, defaut 0)
  - `size` (number, defaut 10)
  - `sortBy` (string, defaut `applicationName`)
  - `direction` (string, defaut `asc`)

- `GET /api/partners/{partnerId}/info`  
  Description: Recupere les infos d'un partenaire.

- `GET /api/partners/info`  
  Description: Liste toutes les infos des partenaires.

## Transactions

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

- `GET /api/pricing`  
  Description: Liste tous les tarifs.

## Dashboard

- `GET /api/dashboard`  
  Description: Retourne un resume global (partenaires, transactions, factures, paiements).

- `GET /api/dashboard/partners-ranking`  
  Description: Classe les partenaires selon leur consommation d'API et leurs paiements.

- `GET /api/dashboard/delinquent-payments`  
  Description: Liste tous les partenaires ayant des factures impayees ou partiellement payees.

- `GET /api/dashboard/financial-summary`  
  Description: Resume financier consolide du systeme.

- `GET /api/dashboard/transactions-summary`  
  Description: Resume des transactions par periode et par type.

## Historique des factures

- `GET /api/invoice-history`  
  Description: Liste l'historique des modifications de factures.
