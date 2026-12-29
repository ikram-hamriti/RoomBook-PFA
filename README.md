# RoomBook API — Projet support PFA DevOps

Petit projet Java 17 / Maven de gestion de réservations de salles, préparé pour pratiquer Git, Docker, Docker Compose, Docker Hub, GitHub Actions, Azure Pipelines et Terraform.

## Prérequis
- JDK 17, Maven, Git
- Docker Desktop démarré
- (plus tard) compte GitHub, Docker Hub et Azure DevOps

## Lancer en local
```powershell
mvn clean verify
java -jar target/roombook-api-1.0.0-SNAPSHOT.jar
```
Puis ouvrir http://localhost:5000/sante (et `/api/salles`).

## Lancer avec Docker Compose
```powershell
Copy-Item .env.example .env
docker compose config
docker compose up -d --build
docker compose ps
```
Ouvrir http://localhost:8000. Adminer (optionnel): `docker compose --profile outils up -d adminer`, puis http://localhost:8080.

## Arrêter
```powershell
docker compose down
```
Pour supprimer aussi les données locales (ATTENTION, suppression irréversible des volumes):
```powershell
docker compose down -v
```

## Endpoints
- `GET /` — informations
- `GET /sante` — health endpoint
- `GET /api/salles` — exemple de salles
- `GET /api/reservations` — exemple de réservations

Note pédagogique: l'API expose des données de démonstration en mémoire. PostgreSQL et Redis sont orchestrés pour les TPs Docker/Compose, mais ne sont pas encore utilisés par le code Java.
