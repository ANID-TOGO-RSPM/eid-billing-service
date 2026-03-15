# e-ID BILLING — User Stories

---

## Révisions

| Version | Date       | Statut   | Description      | Auteur                                                    |
|---------|------------|----------|------------------|-----------------------------------------------------------|
| 0.0.1   | 13/02/2026 | Création | Version initiale | AHIABU Kodjo Constant, ANANI Hervé, POSSIAN Junior |

---

## Glossaire

| Sigle | Définition                            |
|-------|---------------------------------------|
| US    | User Story                            |
| TS    | Technical Story                       |
| BDR   | Base de Données Relationnelle         |
| BPMN  | Business Process Model and Notation   |

---

## Qu'est-ce qu'une User Story ?

Une **User Story**, ou récit utilisateur, est une description d'exigences pour toutes fonctionnalités nécessaires au fonctionnement du produit ou du service en développement. Les user stories constituent un excellent moyen pour définir votre produit avec clarté.

Dans ce document, nous allons élaborer les user stories du module **e-ID BILLING**. Pour ces divers modules, ci-dessous la liste des **Definition of Done (DoD)** que le livrable doit respecter pour être considéré comme fini :

- Les critères d'acceptation de l'User Story sont tous validés.
- Les maquettes graphiques sont respectées.
- Les différents tests ont été finalisés et acceptés par les acteurs de la qualité du produit (QA, PO, développeurs).
- La documentation a été mise à jour.
- Livré sur un environnement stable.

---

## User Stories

### Product Backlog

| Feature                                        | ID    | User Story                                                                                                                              | SIZE | EFFORT | PRIORITY |
|------------------------------------------------|-------|-----------------------------------------------------------------------------------------------------------------------------------------|------|--------|----------|
| Création d'un partenaire                       | US001 | En tant qu'administrateur, je souhaite créer un partenaire afin de pouvoir lui facturer les transactions API consommées.               | M    | E2     | P1       |
| Consulter les transactions                     | US002 | En tant qu'administrateur, je souhaite consulter les transactions effectuées par les partenaires.                                       | S    | E3     | P2       |
| Consulter les transactions d'un partenaire     | US003 | En tant qu'administrateur, je souhaite consulter les transactions d'un partenaire sur une période donnée afin de préparer la facturation. | M    | E2     | P1       |
| Activer / désactiver un partenaire             | US004 | En tant qu'administrateur, je souhaite activer ou désactiver un partenaire.                                                             | S    | E3     | P1       |
| Générer une facture                            | US005 | En tant qu'administrateur, je souhaite générer une facture pour un partenaire en fonction de ses transactions.                          | M    | E2     | P1       |
| Générer les factures en lots                   | US006 | En tant qu'administrateur, je souhaite générer les factures en lots pour tous les partenaires afin d'automatiser le processus mensuel.  | M    | E2     | P1       |
| Consulter la liste filtrée des factures        | US007 | En tant qu'administrateur, je souhaite consulter la liste des factures afin de suivre les paiements.                                    | M    | E2     | P1       |
| Éditer une facture                             | US008 | En tant qu'administrateur, je souhaite éditer une facture afin de corriger des erreurs ou ajuster les informations.                     | M    | E3     | P2       |
| Enregistrer un paiement                        | US009 | En tant qu'administrateur, je souhaite enregistrer un paiement afin de mettre à jour le statut de la facture.                          | M    | E2     | P2       |
| Gérer les états de la facture                  | US010 | En tant qu'administrateur, je souhaite mettre à jour les statuts de la facture afin de connaître son cycle de vie jusqu'au paiement.    | M    | E2     | P2       |

**Légende :**

| SIZE        | PRIORITY      | EFFORT      |
|-------------|---------------|-------------|
| S : Small   | P1 : High     | E1 : High   |
| M : Medium  | P2 : Medium   | E2 : Medium |
| H : High    | P3 : Small    | E3 : Small  |

---

## Technical Stories

### Product Backlog

| Feature                        | TS ID | Technical Story                                                                                                                             | SIZE | EFFORT | PRIORITY |
|-------------------------------|-------|---------------------------------------------------------------------------------------------------------------------------------------------|------|--------|----------|
| Calcul du montant à facturer  | TS001 | En tant que système, je souhaite calculer automatiquement le montant basé sur le nombre de transactions afin de générer une facture correcte. | H    | E1     | P1       |

**Légende :**

| SIZE        | PRIORITY      | EFFORT      |
|-------------|---------------|-------------|
| S : Small   | P1 : High     | E1 : High   |
| M : Medium  | P2 : Medium   | E2 : Medium |
| H : High    | P3 : Small    | E3 : Small  |

---

## Conception

### US001 — Créer un partenaire

| Champ       | Contenu |
|-------------|---------|
| **ID**      | US001   |
| **Titre**   | Créer un partenaire |
| **Description** | En tant qu'administrateur, je souhaite créer un partenaire afin de pouvoir lui facturer les transactions API consommées. |

**Critères d'acceptation :**

- L'administrateur accède au formulaire de création de partenaire.
- L'administrateur saisit les informations du partenaire : `id_representant`, `nom_representant`, `prenom_representant`, `email_representant`, `telephone_representant`, `Id_entité`, `nom_entite`, `NIF_entite`, `domaine_activité`, `email_entite`, `téléphone_entite`, `adresse_entite`, `plage_adresse_IP`, `Logo_entite`, `exonération_tva`, `date_creation_partenaire`.
- Le système valide les données et crée le partenaire.
- Un message de confirmation est affiché.
- Le partenaire est ajouté à la liste des partenaires.

**Règles métier :**

- Le nom du partenaire doit être unique.
- L'email doit être valide et unique.
- Tous les champs obligatoires doivent être renseignés.
- Le numéro de téléphone doit être au format international.

---

### US002 — Consulter les transactions

| Champ       | Contenu |
|-------------|---------|
| **ID**      | US002   |
| **Titre**   | Consulter les transactions |
| **Description** | En tant qu'administrateur, je souhaite consulter les transactions effectuées par les partenaires. |

**Critères d'acceptation :**

- L'administrateur accède à la page des transactions.
- Le système affiche la liste de toutes les transactions.
- Les transactions sont paginées (20 par page).
- L'administrateur peut trier par date, partenaire, montant.
- L'administrateur peut exporter la liste en CSV ou Excel.

**Règles métier :**

- Les transactions doivent être affichées du plus récent au plus ancien par défaut.
- Seules les transactions validées sont affichées.
- L'export ne doit pas dépasser 10 000 transactions.
- Chaque transaction doit être associée à son partenaire.
- Le coût de la transaction doit être affiché.

---

### US003 — Consulter les transactions d'un partenaire (filtre)

| Champ       | Contenu |
|-------------|---------|
| **ID**      | US003   |
| **Titre**   | Consulter les transactions d'un partenaire |
| **Description** | En tant qu'administrateur, je veux consulter les transactions d'un partenaire sur une période donnée afin de préparer la facturation. |

**Critères d'acceptation :**

- L'administrateur sélectionne un partenaire.
- L'administrateur définit une période (date début et date fin).
- Le système affiche les transactions du partenaire pour la période.
- Le total des transactions est affiché.
- L'administrateur peut exporter le résultat.

**Règles métier :**

- La période maximale de filtrage est de 12 mois.
- Si aucune date n'est spécifiée, le mois en cours est utilisé par défaut.
- Le total affiché correspond à la somme des montants des transactions.

---

### US004 — Activer / désactiver un partenaire comme consommateur API

| Champ       | Contenu |
|-------------|---------|
| **ID**      | US004   |
| **Titre**   | Activer / désactiver un partenaire |
| **Description** | En tant qu'administrateur, je souhaite activer ou désactiver un partenaire. |

**Critères d'acceptation :**

- L'administrateur accède à la fiche du partenaire.
- L'administrateur clique sur le bouton Activer / Désactiver.
- L'administrateur envoie un mail d'approbation de l'activation ou de la désactivation du partenaire (`email_representant`, `telephone_representant`, `message_validation`).
- Le système met en attente la demande.
- L'administrateur met à jour le statut du partenaire.
- Un message de confirmation est affiché.
- Si désactivé, le partenaire ne peut plus consommer d'API.

**Règles métier :**

- L'activation ou la désactivation nécessite une confirmation du partenaire.
- Un partenaire désactivé ne peut plus effectuer de nouvelles transactions.
- Les transactions existantes d'un partenaire désactivé restent visibles.

---

### US005 — Générer une facture

| Champ       | Contenu |
|-------------|---------|
| **ID**      | US005   |
| **Titre**   | Générer une facture |
| **Description** | En tant qu'administrateur, je veux générer une facture pour un partenaire en fonction de ses transactions. |

**Critères d'acceptation :**

- L'administrateur sélectionne un partenaire.
- L'administrateur définit la période de facturation.
- Le système calcule le montant total des transactions.
- Le système génère la facture au format PDF.
- La facture inclut : numéro, date, détails partenaire, nombre de transactions, montant total.
- La facture est enregistrée dans le système.

**Règles métier :**

- Une facture ne peut être générée que pour une période ouverte.
- Le numéro de facture doit être unique.
- La facture doit avoir un préfixe paramétrable suivi d'un format défini.
- Une seule facture par partenaire et par période.
- Le calcul est basé sur le tarif configuré pour chaque type de transaction.

---

### US006 — Générer les factures en lots

| Champ       | Contenu |
|-------------|---------|
| **ID**      | US006   |
| **Titre**   | Générer les factures en lots |
| **Description** | En tant qu'administrateur, je veux générer les factures en lots pour tous les partenaires afin d'automatiser le processus de facturation mensuel. |

**Critères d'acceptation :**

- L'administrateur accède à la page de génération en lots.
- L'administrateur sélectionne la période de facturation.
- L'administrateur sélectionne les partenaires concernés.
- Le système génère les factures pour chaque partenaire ayant des transactions.
- Le système affiche un résumé : nombre de factures générées, montant total.
- L'administrateur peut envoyer les factures par mail aux partenaires (optionnel).

**Règles métier :**

- Seuls les partenaires avec des transactions sur la période sont facturés.
- Les partenaires désactivés sont exclus de la génération en lots.
- Si une facture existe déjà pour un partenaire sur la période, elle n'est pas régénérée.
- Un rapport détaillé est généré, listant les factures créées et les erreurs éventuelles.

---

### US007 — Consulter la liste filtrée des factures

| Champ       | Contenu |
|-------------|---------|
| **ID**      | US007   |
| **Titre**   | Consulter la liste des factures |
| **Description** | En tant qu'administrateur, je veux consulter la liste des factures afin de suivre les paiements. |

**Critères d'acceptation :**

- L'administrateur accède à la page des factures.
- Le système affiche la liste des factures.
- L'administrateur peut filtrer par : partenaire, période, statut (payé / impayé).
- L'administrateur peut télécharger une facture en PDF.
- L'administrateur peut voir le détail d'une facture.

**Règles métier :**

- Les factures sont triées par date de création (plus récente en premier).
- Le statut de paiement est mis à jour automatiquement lors de l'enregistrement d'un paiement.
- Les factures en retard de paiement sont marquées visuellement.

---

### US008 — Éditer une facture

| Champ       | Contenu |
|-------------|---------|
| **ID**      | US008   |
| **Titre**   | Éditer une facture |
| **Description** | En tant qu'administrateur, je veux éditer une facture afin de corriger des erreurs ou ajuster les informations. |

**Critères d'acceptation :**

- L'administrateur sélectionne une facture non payée.
- L'administrateur accède au formulaire d'édition.
- L'administrateur modifie les informations (transaction, montant, remise, date).
- Le système recalcule automatiquement les montants.
- L'administrateur valide les modifications.
- Le système met à jour la facture et régénère le PDF.

**Règles métier :**

- Seules les factures non payées peuvent être éditées.
- L'édition nécessite une confirmation.
- Après édition, un nouveau PDF est généré avec la mention « Facture modifiée ».
- L'historique des modifications est conservé.
- Le numéro de facture reste inchangé.
- Les transactions ne peuvent pas être supprimées, seulement ajoutées.

---

### US009 — Enregistrer un paiement

| Champ       | Contenu |
|-------------|---------|
| **ID**      | US009   |
| **Titre**   | Enregistrer un paiement |
| **Description** | En tant qu'administrateur, je veux enregistrer un paiement afin de mettre à jour le statut de la facture. |

**Critères d'acceptation :**

- L'administrateur sélectionne une facture.
- L'administrateur saisit les informations du paiement (date, montant, mode).
- Le système vérifie que le montant correspond au montant de la facture.
- Le système met à jour le statut de la facture à « Payé ».
- Un reçu de paiement est généré.

**Règles métier :**

- Le montant du paiement doit correspondre exactement au montant de la facture.
- Une facture payée ne peut plus être modifiée.
- La date de paiement ne peut pas être antérieure à la date de facture.
- Les modes de paiement acceptés sont : virement, chèque, espèces, carte bancaire.

---

### US010 — Gérer les états de la facture

| Champ       | Contenu |
|-------------|---------|
| **ID**      | US010   |
| **Titre**   | Gérer les états de la facture |
| **Description** | En tant qu'administrateur, je souhaite mettre à jour les statuts de la facture afin de connaître son cycle de vie jusqu'au paiement. |

**Critères d'acceptation :**

- L'administrateur sélectionne une facture dont le statut est différent de « Payé ».
- L'administrateur accède au formulaire d'édition de la facture.
- L'administrateur modifie le statut (Brouillon, Émise, Partiellement payée).
- L'administrateur valide les modifications.
- Le système refait les calculs et met à jour la facture.

**Règles métier :**

- Une facture payée ne peut plus changer d'état.
- Toute transition d'état est horodatée.
- Une facture est déclarée « En retard » lorsque le délai dépasse 30 jours.

---

### TS001 — Calcul du montant à facturer

| Champ       | Contenu |
|-------------|---------|
| **ID**      | TS001   |
| **Titre**   | Calculer automatiquement le montant |
| **Description** | En tant que système, je souhaite calculer automatiquement le montant basé sur le nombre de transactions afin de générer une facture correcte. |

**Critères d'acceptation :**

- Le système récupère toutes les transactions du partenaire pour la période.
- Pour chaque transaction, le système applique le tarif configuré.
- Le système calcule le montant total.
- Le système applique les éventuelles remises ou promotions.
- Le système calcule les taxes (TVA).
- Le système génère le montant total TTC.

**Règles métier :**

- Le tarif est défini par type de transaction API.
- Les remises sont appliquées avant le calcul de la TVA.
- Les montants sont arrondis à 2 décimales.
- Le système calcule la TVA lorsque le partenaire n'est pas exonéré de TVA.

---

## Modèle de données

- **Table PARTNER :** `id_representative`, `representative_last_name`, `representative_first_name`, `representative_email`, `representative_phone`, `entity_id`, `entity_name`, `entity_tax_id`, `business_activity_domain`, `entity_email`, `entity_phone`, `entity_address`, `ip_address_range`, `entity_logo`, `vat_exemption`, `partner_creation_date`
- **Table TRANSACTION :** `id`, `partner_id`, `ip_address`, `api_endpoint`, `timestamp`, `amount`, `status`
- **Table INVOICE :** `id`, `invoice_number`, `partner_id`, `period_start`, `period_end`, `amount_ht`, `tax_rate`, `amount_ttc`, `status`, `created_at`, `modified_at`
- **Table PAYMENT :** `id`, `invoice_id`, `payment_date`, `amount`, `payment_method`, `receipt_number`
- **Table API_PRICING :** `id`, `endpoint_name`, `unit_price`, `description`
- **Table INVOICE_HISTORY :** `id`, `invoice_id`, `modified_by`, `modified_at`, `changes_description`

---

## Contrats API

### Authentification

| Méthode | Endpoint             | Description |
|---------|----------------------|-------------|
| POST    | `/api/auth/login`    | Authentifie l'administrateur et retourne un JWT permettant d'accéder aux endpoints sécurisés. |
| POST    | `/api/auth/logout`   | Déconnecte l'administrateur et invalide le token JWT actif. |

---

### Gestion des partenaires

| Méthode | Endpoint                                      | Description |
|---------|-----------------------------------------------|-------------|
| POST    | `/api/partners`                               | Créer un nouveau partenaire afin de pouvoir lui facturer ses transactions API. |
| GET     | `/api/partners`                               | Lister tous les partenaires (avec pagination, tri et filtres possibles). |
| GET     | `/api/partners/{partnerId}`                   | Afficher les détails d'un partenaire spécifique. |
| PUT     | `/api/partners/{partnerId}`                   | Modifier les informations d'un partenaire. |
| PATCH   | `/api/partners/{partnerId}/status`            | Activer ou désactiver un partenaire. |
| GET     | `/api/partners/{partnerId}/summary`           | Afficher le résumé financier d'un partenaire (total transactions, total facturé, total payé, solde restant). |
| GET     | `/api/partners/{partnerId}/transactions`      | Lister toutes les transactions d'un partenaire spécifique avec filtres par période. |
| GET     | `/api/partners/{partnerId}/invoices`          | Lister toutes les factures associées à un partenaire spécifique. |
| GET     | `/api/partners/{partnerId}/payments`          | Lister tous les paiements effectués pour un partenaire spécifique. |

---

### Gestion des transactions

| Méthode | Endpoint                          | Description |
|---------|-----------------------------------|-------------|
| GET     | `/api/transactions`               | Lister toutes les transactions avec filtres possibles (par partenaire, par semaine, par mois, par année, par période personnalisée), avec pagination et tri. |
| GET     | `/api/transactions/{transactionId}` | Afficher les détails d'une transaction spécifique. |
| GET     | `/api/transactions/stats`         | Afficher les statistiques des transactions (groupées par jour, semaine, mois ou année). |
| GET     | `/api/transactions/summary`       | Retourner un résumé consolidé de toutes les transactions selon les filtres appliqués. |
| GET     | `/api/transactions/export`        | Télécharger les transactions selon les filtres appliqués, pour archivage ou rapports officiels. |

---

### Gestion des factures

| Méthode | Endpoint                                      | Description |
|---------|-----------------------------------------------|-------------|
| GET     | `/api/invoices`                               | Lister toutes les factures avec possibilité de filtrer. |
| POST    | `/api/invoices/generate`                      | Générer une facture pour un partenaire spécifique sur une période donnée. |
| POST    | `/api/invoices/generate-weekly`               | Générer automatiquement la facture hebdomadaire pour un partenaire. |
| POST    | `/api/invoices/generate-monthly`              | Générer automatiquement la facture mensuelle pour un partenaire. |
| POST    | `/api/invoices/generate-year`                 | Générer automatiquement la facture annuelle pour un partenaire. |
| POST    | `/api/invoices/generate-bulk`                 | Générer les factures pour tous les partenaires actifs pour une période donnée. |
| GET     | `/api/invoices/{invoiceId}`                   | Afficher les détails d'une facture spécifique. |
| PUT     | `/api/invoices/{invoiceId}`                   | Modifier une facture existante (correction ou ajustement). |
| PATCH   | `/api/invoices/{invoiceId}/status`            | Modifier le statut d'une facture. |
| POST    | `/api/invoices/{invoiceId}/rollback`          | Annuler une facture et restaurer les transactions associées pour correction. |
| GET     | `/api/invoices/{invoiceId}/transactions`      | Lister toutes les transactions incluses dans une facture. |
| GET     | `/api/invoices/{invoiceId}/payments`          | Lister tous les paiements liés à une facture. |
| GET     | `/api/invoices/{invoiceId}/download`          | Télécharger la facture au format PDF officiel. |
| GET     | `/api/invoices/download-bulk`                 | Télécharger plusieurs factures en une seule opération (ex. ZIP). |
| GET     | `/api/invoices/export`                        | Exporter les factures avec tous les détails pour audit, reporting ou intégration comptable. |

---

### Gestion des paiements

| Méthode | Endpoint                                | Description |
|---------|-----------------------------------------|-------------|
| POST    | `/api/payments`                         | Enregistrer un nouveau paiement effectué pour une facture d'un partenaire. |
| GET     | `/api/payments`                         | Lister tous les paiements du système, avec filtres avancés. |
| GET     | `/api/payments/{paymentId}`             | Afficher les détails d'un paiement spécifique. |
| PATCH   | `/api/payments/{paymentId}/status`      | Mettre à jour le statut d'un paiement. |
| GET     | `/api/payments/export`                  | Exporter tous les paiements pour audit, reporting ou archivage légal. |
| POST    | `/api/payments/{paymentId}/rollback`    | Annuler un paiement et restaurer les transactions associées pour correction. |

---

### Dashboard & Reporting

| Méthode | Endpoint                                        | Description |
|---------|-------------------------------------------------|-------------|
| GET     | `/api/dashboard`                                | Afficher un aperçu général du système pour l'administrateur. |
| GET     | `/api/dashboard/financial-summary`              | Résumé financier consolidé du système. |
| GET     | `/api/dashboard/transactions-summary`           | Résumé des transactions par période et par type. |
| GET     | `/api/dashboard/invoices-summary`               | Résumé des factures émises et payées. |
| GET     | `/api/dashboard/partners-performance`           | Performance des partenaires selon consommation API et paiements. |
| GET     | `/api/dashboard/transactions-by-service`        | Répartition des transactions par type de service ou API. |
| GET     | `/api/dashboard/partners-ranking`               | Classement des partenaires selon leur consommation d'API et leurs paiements. |
| GET     | `/api/dashboard/delinquent-payments`            | Liste de tous les partenaires ayant des factures impayées ou partiellement payées. |