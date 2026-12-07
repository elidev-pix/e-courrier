# e-COURRIER — Backend

API REST Java 21 / Spring Boot / PostgreSQL. Le modèle métier suit les classes principales du rapport UML : Courrier (arrivé/départ), Imputation, Agent/Directeur/Secrétaire général, Correspondant, Pièce jointe et Dossier d'archives.

## Démarrage local

1. Créer la base PostgreSQL :
```sql
CREATE USER ecourrier WITH PASSWORD 'ChangeThisLocalPassword';
CREATE DATABASE ecourrier_db OWNER ecourrier;
```

2. Configurer les variables d'environnement puis lancer :
```bash
export DB_URL=jdbc:postgresql://localhost:5432/ecourrier_db
export DB_USERNAME=ecourrier
export DB_PASSWORD=ChangeThisLocalPassword
export STORAGE_LOCATION=./uploads
export DEMO_DATA_ENABLED=true
export DEMO_PASSWORD='ChangeMe2026!'
mvn spring-boot:run
```

API : `http://localhost:8080` — santé : `GET /api/health`.

## Comptes temporaires

Lorsque `DEMO_DATA_ENABLED=true` et que la table des agents est vide, cinq comptes sont créés. Le mot de passe initial est la valeur de `DEMO_PASSWORD` (par défaut `ChangeMe2026!`). Change-le avant toute utilisation hors démonstration.

- `bureau@ecourrier.local` — BUREAU_ORDRE
- `directeur@ecourrier.local` — DIRECTEUR
- `sg@ecourrier.local` — SECRETAIRE_GENERAL
- `traitant@ecourrier.local` — AGENT_TRAITANT
- `archiviste@ecourrier.local` — ARCHIVISTE

## Authentification et API

La connexion est basée sur une session HTTP. Appeler d'abord `GET /api/auth/csrf`, puis `POST /api/auth/login` avec `{"email":"...","password":"..." }`. Conserver les cookies de session et le cookie `XSRF-TOKEN`; envoyer sa valeur dans `X-XSRF-TOKEN` pour les requêtes qui modifient les données.

Routes principales :
- `GET/POST /api/courriers` — liste et création multipart (`courrier` JSON + `files` PDF/JPG/PNG).
- `GET /api/courriers/{id}` — détail.
- `POST /api/courriers/{id}/imputations` — affectation par la direction.
- `PATCH /api/courriers/{id}/etat` — mise à jour de l'état.
- `GET /api/pieces-jointes/{id}` — téléchargement protégé.
- `GET /api/agents` — annuaire interne réservé à la direction.
- `GET/POST /api/archives` — dossiers d'archives.
- `GET /api/suivi/{numeroRecepisse}` — suivi public non confidentiel.

## Configuration

- `PORT` (8080)
- `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`
- `CORS_ALLOWED_ORIGINS` (défaut : `http://localhost:5173`)
- `STORAGE_LOCATION` (défaut : `./uploads`)
- `DEMO_DATA_ENABLED` et `DEMO_PASSWORD`

Le stockage documentaire est local et configurable. Sur Render, le disque local n'est pas pérenne sans volume persistant ; prévoir un volume ou un stockage externe/NAS avant production. Active Directory/LDAPS, Exchange/SMTP et scanner physique ne sont pas connectés dans ce mini-projet.

## Tests

Validation continue via GitHub Actions sur les commits et les pull requests.

`mvn test` utilise H2 via le profil `test`; la base PostgreSQL n'est pas nécessaire pour les tests de contexte.
