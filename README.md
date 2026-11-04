# GestionStock

Application web de gestion de produits et de catégories réalisée avec **Spring MVC**, **JSP**, **JSTL**, **JPA/Hibernate** et **PostgreSQL**.

L’objectif du projet est de proposer une interface simple pour organiser un catalogue : créer, consulter, modifier et supprimer des catégories et des produits.

## Aperçu de l’interface

La navigation reprend une présentation claire et compacte : logo, nom de l’application et accès direct aux différentes parties du catalogue.

![Aperçu de la navigation](docs/screenshots/navbar.png)

Les pages Produits et Catégories utilisent la même identité visuelle :

- navbar commune ;
- styles Bootstrap et Font Awesome ;
- cartes et formulaires responsives ;
- messages de confirmation ou d’erreur ;
- actions de modification et de suppression ;
- footer commun.

> Les captures complémentaires des pages Produits et Catégories peuvent être ajoutées dans `docs/screenshots/` puis référencées ici avec la syntaxe Markdown `![Description](chemin/vers/image.png)`.

## Fonctionnalités

### Catégories

- afficher toutes les catégories ;
- ajouter une catégorie ;
- modifier une catégorie ;
- supprimer une catégorie ;
- afficher un message après chaque action ;
- afficher un état vide lorsqu’aucune catégorie n’existe.

### Produits

- afficher tous les produits ;
- ajouter un produit avec son prix et sa catégorie ;
- modifier un produit ;
- supprimer un produit ;
- associer un produit à une catégorie ;
- valider le nom, le prix et la catégorie ;
- afficher un état vide lorsqu’aucun produit n’existe.

## Routes principales

| Méthode | URL | Description |
|---|---|---|
| `GET` | `/` | Redirige vers la page d’accueil |
| `GET` | `/welcome` | Affiche la page d’accueil |
| `GET` | `/categories` | Liste et formulaire des catégories |
| `POST` | `/categories` | Crée une catégorie |
| `GET` | `/categories/{id}/edit` | Affiche le formulaire de modification |
| `POST` | `/categories/{id}` | Modifie une catégorie |
| `POST` | `/categories/{id}/delete` | Supprime une catégorie |
| `GET` | `/produits` | Liste et formulaire des produits |
| `POST` | `/produits` | Crée un produit |
| `GET` | `/produits/{id}/edit` | Affiche le formulaire de modification |
| `POST` | `/produits/{id}` | Modifie un produit |
| `POST` | `/produits/{id}/delete` | Supprime un produit |

## Architecture

```text
src/main
├── java/com/aboulma
│   ├── config
│   │   ├── JpaConfig.java
│   │   └── SpringWebConfig.java
│   ├── controller
│   │   ├── WelcomeController.java
│   │   ├── CategorieController.java
│   │   └── ProduitController.java
│   ├── dao
│   ├── dto
│   ├── entities
│   ├── mapper
│   └── service
├── resources
│   └── application.properties
└── webapp/WEB-INF/views
    ├── fragments
    │   ├── head.jspf
    │   ├── navbar.jspf
    │   └── footer.jspf
    ├── welcom.jsp
    ├── categories.jsp
    ├── categorie-edit.jsp
    ├── produits.jsp
    └── produit-edit.jsp
```

Les vues JSP partagent les fragments suivants :

```jsp
<%@ include file="fragments/head.jspf" %>
<%@ include file="fragments/navbar.jspf" %>
<%@ include file="fragments/footer.jspf" %>
```

Cette organisation évite de dupliquer la navbar, le footer, les dépendances WebJars et les styles communs.

## Technologies

- Java 17 ;
- Spring Framework 5.3 ;
- Spring MVC ;
- JSP et JSTL ;
- JPA avec Hibernate ;
- PostgreSQL ;
- Bootstrap 5.3.3 ;
- Font Awesome 6.4.2 ;
- Maven ;
- Tomcat 9.

## Configuration de la base de données

Créer une base PostgreSQL, puis renseigner les propriétés dans :

```text
src/main/resources/application.properties
```

Exemple :

```properties
db.url=jdbc:postgresql://localhost:5432/springmvcJsp
db.username=postgres
db.password=mot_de_passe
```

En production, le mot de passe doit être fourni par une variable d’environnement ou un gestionnaire de secrets plutôt que versionné dans le projet.

## Lancer le projet

Compiler et générer le fichier WAR :

```bash
mvn clean package
```

Le fichier généré se trouve dans :

```text
target/springmvc-jsp.war
```

Déployer ensuite ce fichier sur Tomcat 9 et ouvrir :

```text
http://localhost:8080/springmvc-jsp/
```

## Accès aux interfaces

Après le déploiement sur Tomcat, les principales interfaces sont accessibles avec les URLs suivantes :

| Interface | URL |
|---|---|
| Accueil | [http://localhost:8080/springmvc-jsp/](http://localhost:8080/springmvc-jsp/) |
| Accueil directe | [http://localhost:8080/springmvc-jsp/welcome](http://localhost:8080/springmvc-jsp/welcome) |
| Gestion des catégories | [http://localhost:8080/springmvc-jsp/categories](http://localhost:8080/springmvc-jsp/categories) |
| Modification d’une catégorie | `http://localhost:8080/springmvc-jsp/categories/{id}/edit` |
| Gestion des produits | [http://localhost:8080/springmvc-jsp/produits](http://localhost:8080/springmvc-jsp/produits) |
| Modification d’un produit | `http://localhost:8080/springmvc-jsp/produits/{id}/edit` |

## Encodage

Le projet force UTF-8 à deux niveaux :

- `CharacterEncodingFilter` dans `MyServletInitializer` pour les requêtes HTTP ;
- `pageEncoding="UTF-8"` dans les pages et fragments JSP pour afficher correctement les accents.

## Vérification

La commande suivante permet de vérifier que le projet compile et que le WAR est généré :

```bash
mvn clean package -DskipTests
```
