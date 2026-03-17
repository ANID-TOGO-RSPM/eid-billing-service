# Demarrage du projet

## Prerequis
- Java 17
- Maven 3.9+
- PostgreSQL 17+

## Configuration base de donnees
Les parametres sont dans `billing-api/src/main/resources/application.yaml`.
Par defaut:
- Base: `e_id_billing`
- User: `postgres`
- Password: `admin`

Creer la base si besoin:
- `CREATE DATABASE e_id_billing;`

## Lancer en local (profil local)
Le profil `local`:
- Cree la table `apim_metrics` si elle n'existe pas
- Lance les migrations Flyway (V1, V2, V3, V4)
- Ajoute des donnees de seed (admin, partenaires, infos partenaires, pricing)

Commandes:
```powershell
cd billing-api
$env:SPRING_PROFILES_ACTIVE='local'
mvn -DskipTests spring-boot:run
```

## Authentification
En local, un compte admin est cree automatiquement:
- username: `admin`
- password: `admin123`

Obtenir un token:
```bash
POST http://localhost:8080/api/auth/login
{
  "username": "admin",
  "password": "admin123"
}
```

## Postman
Importer la collection:
- `e-ID BILLING.postman_collection.json`

Variables:
- `API_URL` = `http://localhost:8080/api`
- `TOKEN` = token JWT obtenu via `/api/auth/login`

## Swagger (OpenAPI)
UI Swagger:
- `http://localhost:8080/swagger-ui/index.html`

Spec OpenAPI:
- `http://localhost:8080/v3/api-docs`
