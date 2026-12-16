# 📚 Book Library API

API REST de gestion d'une bibliothèque personnelle, développée avec Spring Boot.

Projet d'apprentissage : je construis cette API étape par étape, à partir de la documentation officielle, pour apprendre Spring Boot et les principes REST.

> **En cours de développement.** Les livres sont pour l'instant stockés en mémoire : ils reviennent à leur état initial à chaque redémarrage. PostgreSQL arrive à la prochaine étape.

## Technologies

- Java 21
- Spring Boot 4.2 (Spring Web)
- Maven
- Postman pour les tests manuels

## Lancer le projet

**Prérequis :** Java 21

```bash
git clone https://github.com/Kenaaann/book-library-api.git
cd book-library-api
./mvnw spring-boot:run
```

L'API démarre sur `http://localhost:8080`.

## Endpoints

| Méthode | URL | Description | Réponses |
|---|---|---|---|
| `GET` | `/books` | Liste tous les livres | `200` |
| `GET` | `/books/{id}` | Renvoie un livre | `200`, `404` |
| `POST` | `/books` | Crée un livre | `201` |
| `PUT` | `/books/{id}` | Modifie un livre | `200`, `404` |
| `DELETE` | `/books/{id}` | Supprime un livre | `204`, `404` |

### Exemple : créer un livre

```http
POST /books
Content-Type: application/json

{ "title": "Dune", "author": "Frank Herbert", "pages": 896, "read": false }
```

Réponse `201 Created` :

```json
{ "id": 4, "title": "Dune", "author": "Frank Herbert", "pages": 896, "read": false }
```

L'`id` est toujours attribué par le serveur.

## Feuille de route

- [x] Liste de livres en JSON
- [x] CRUD complet en mémoire, avec les codes HTTP adaptés
- [ ] Persistance avec PostgreSQL (Docker + Spring Data JPA)
- [ ] DTO et validation des données
- [ ] Gestion centralisée des erreurs
- [ ] Recherche par statut de lecture et par auteur
- [ ] Tests unitaires et d'intégration (JUnit, Mockito, MockMvc)
- [ ] Documentation Swagger / OpenAPI

## Auteur

Kenan Yumer - étudiant en BUT Informatique à l'IUT de Lille
[Portfolio](https://github.com/Kenaaann/book-library-api) · [LinkedIn](https://www.linkedin.com/in/kenan-yumer/)