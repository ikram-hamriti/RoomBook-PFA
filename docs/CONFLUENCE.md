# RoomBook — Documentation technique

## Objectif
RoomBook est une application de démonstration pour gérer des réservations de salles.

## Règles métier
- Le nombre de participants doit être positif et inférieur ou égal à la capacité.
- Une salle ne peut pas avoir deux réservations qui se chevauchent.
- Deux réservations successives sont autorisées.

## Architecture
- Java 17 et Maven pour le code et les tests.
- Docker multi-stage pour construire et exécuter le JAR.
- Compose orchestre API, Nginx, PostgreSQL, Redis et Adminer (profil outils).
- GitHub Actions et Azure Pipelines automatisent build et tests.
- Terraform décrit un réseau, un volume PostgreSQL et Adminer.

## Procédure de validation
Exécuter `mvn clean verify`, puis `docker compose config`, puis `docker compose up -d --build`.
Vérifier `/sante`, `/api/salles`, les statuts des services et les journaux.

## Limitation pédagogique
Les données API sont statiques/en mémoire; PostgreSQL et Redis servent aux exercices d'orchestration et ne sont pas encore intégrés au code métier.
