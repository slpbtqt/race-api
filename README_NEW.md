# 🏃 Race API — Gestion d'inscriptions à des courses

## 📌 Description

Ce projet est une **API REST développée avec Spring Boot** permettant de gérer :

- des **coureurs (runners)**
- des **courses (races)**
- des **inscriptions (registrations)** entre coureurs et courses

L'objectif est de modéliser une relation **many-to-many** entre les coureurs et les courses via une entité intermédiaire `Registration`.

Les données sont persistées dans une base **PostgreSQL**, avec gestion des migrations via **Flyway**.


Note : la seule chose de ce tp qui a été généré avec un llm est ce ReadMe. 

---

## ⚙️ Stack technique

- **Java 21+**
- **Spring Boot 4**
- **Spring Web**
- **Spring Data JPA**
- **PostgreSQL**
- **Flyway**
- **Docker**
- **Adminer**

---

## 🚀 Lancer le projet

### 1. Lancer la base de données

```bash
docker compose up -d
```

### 2. Accéder à Adminer

URL : http://localhost:8081

| Champ    | Valeur         |
|----------|----------------|
| System   | PostgreSQL     |
| Server   | race_postgres  |
| Username | race           |
| Password | race           |
| Database | race_db        |

---

### 3. Lancer l'application

```bash
mvn spring-boot:run
```

API disponible sur : 
    http://localhost:8080

## 🧱 Architecture

Le projet suit une architecture classique en couches :
controller → service → repository → database

### 📂 Controllers
- `RunnerController` : gestion des endpoints liés aux coureurs
- `RaceController` : gestion des endpoints liés aux courses et inscriptions

### 📂 Services
- `RunnerService` : logique métier liée aux coureurs (CRUD + validation email)
- `RaceService` : logique métier liée aux courses
- `RegistrationService` : gestion des inscriptions, règles métier (doublons, capacité)

### 📂 Repositories
- `RunnerRepository`
- `RaceRepository`
- `RegistrationRepository` *(ajouté pour gérer la relation runner ↔ race)*

### 📂 Exceptions
Gestion des erreurs métier avec mapping HTTP :

- `AlreadyRegisteredException` → **409 Conflict**
- `MaxRunnerException` → **409 Conflict**
- `CorrectEmailException` → **400 Bad Request**
- `DoesNotExistsException` → **404 Not Found**

---

## 🗃️ Modèle de données

### Runner
- `id`
- `firstName`
- `lastName`
- `email`
- `age`

### Race
- `id`
- `name`
- `date`
- `location`
- `maxParticipants`

### Registration
- `id`
- `runnerId`
- `raceId`
- `registrationDate`

---

## 🔗 Endpoints

### 🧍 Runners

| Méthode | Endpoint               | Description          |
|--------|-----------------------|----------------------|
| GET    | `/runners`            | Liste des coureurs   |
| GET    | `/runners/{id}`       | Détail d’un coureur  |
| POST   | `/runners`            | Créer un coureur     |
| PUT    | `/runners/{id}`       | Modifier un coureur  |
| DELETE | `/runners/{id}`       | Supprimer un coureur |
| GET    | `/runners/{id}/races` | Courses d’un coureur |

---

### 🏁 Races

| Méthode | Endpoint                             | Description            |
|--------|--------------------------------------|------------------------|
| GET    | `/races`                             | Liste des courses      |
| POST   | `/races`                             | Créer une course       |
| GET    | `/races/{id}`                        | Détail d’une course    |
| GET    | `/races/{raceId}/participants/count` | Nombre de participants |

---

### 📝 Registrations

| Méthode | Endpoint                                | Description                      |
|--------|------------------------------------------|----------------------------------|
| POST   | `/races/{raceId}/registrations`          | Inscrire un coureur à une course |
| GET    | `/races/{raceId}/registrations`          | Liste des participants           |

---

## 📥 Exemple de requêtes

### Créer un runner

```json
POST /runners

{
  "firstName": "Alice",
  "lastName": "Martin",
  "email": "alice.martin@example.com",
  "age": 30
}
```
### Inscrire un runner à une course : 
```json
POST /races/1/registrations

{
  "runnerId": 5
}
```
## 🧠 Règles métier implémentées

### ❌ Email invalide
- Si l’email ne contient pas `@`
- → **400 Bad Request**

### ❌ Ressource inexistante
- Runner ou Race introuvable
- → **404 Not Found**

### ❌ Inscription en double
- Un runner ne peut pas être inscrit deux fois à la même course
- → **409 Conflict**

### ❌ Course complète
- Si le nombre de participants atteint `maxParticipants`
- → **409 Conflict**

