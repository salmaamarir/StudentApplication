# StudentApplication - Gestion de Produits

Ce projet est une application Spring Boot développée dans le cadre de ma formation en ingénierie informatique à l'EMSI. Elle permet de gérer un catalogue de produits en utilisant une architecture backend robuste.

## 🚀 Technologies Utilisées

* **Backend :** Java 17, Spring Boot 3
* **Base de Données :** MySQL
* **Persistance :** Spring Data JPA / Hibernate
* **Outils :** Lombok (pour réduire le code boilerplate), Maven
* **Interface de gestion :** phpMyAdmin

## 📁 Structure du Projet

* `entities/` : Contient l'entité `Product` mappée à la base de données.
* `Repository/` : Contient `ProductRepository` pour les opérations CRUD.
* `resources/application.properties` : Configuration de la connexion MySQL.

## ⚙️ Configuration

Pour faire fonctionner le projet localement :

1.  Assurez-vous que **XAMPP** ou **WAMP** est lancé avec MySQL.
2.  Créez une base de données nommée `products_db`.
3.  Configurez le fichier `src/main/resources/application.properties` :
    ```properties
    spring.datasource.url=jdbc:mysql://localhost:3306/products_db
    spring.datasource.username=root
    spring.datasource.password=
    spring.jpa.hibernate.ddl-auto=update
    ```

## 🛠️ Fonctionnalités implémentées

- [x] Connexion à une base de données MySQL.
- [x] Mapping Objet-Relationnel avec JPA.
- [x] Création automatique des tables via Hibernate.
- [x] Gestion des produits (ID, Nom, Prix, Quantité).

## 👤 Auteur
**Salma Amarir** Élève Ingénieure en Informatique