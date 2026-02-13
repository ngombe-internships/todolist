RAPPORT DE DÉVELOPPEMENT
Projet : API REST – Todo List

Technologie : Spring Boot & MySQL

1)	Introduction
Dans le cadre de l’apprentissage du développement backend avec Spring Boot, nous avons développé une API REST de gestion de tâches (Todo List). L’objectif principal était de comprendre l’architecture d’une application Spring Boot, mettre en place un CRUD complet, appliquer les bonnes pratiques REST et intégrer une base de données relationnelle (MySQL).
2)	 Objectifs du projet

	Permettre la création d’une tâche ;
	Permettre la consultation des tâches ;
	 Permettre la modification d’une tâche ;
	Permettre la suppression d’une tâche ;
	Assurer la persistance des données en base. 

3)	 Architecture de l’application
L’application suit une architecture en couches (Layered Architecture) :

Client (Postman)
    ↓
Controller Layer
    ↓
DTO (Data Transfer Object)
    ↓
Service Layer
    ↓
Repository Layer
    ↓
Database (MySQL)

Description des couches :
	Controller : Gère les requêtes HTTP et retourne les réponses REST ;
	DTO : Permet de transférer les données entre les couches sans exposer directement l'entité ;
	 Service : Contient la logique métier ;
	 Repository : Communication avec la base via Spring Data JPA ;
	 Entity : Représentation des tables en base de données ;
	 Lombok : Réduction du code boilerplate (getters, setters, constructeurs).

4)	Les dépendances utiliser
	Spring Boot Starter Web: Création et gestion de l’API REST (requêtes HTTP + JSON);
	Spring Boot Starter Data JPA :  Gestion de la base de données et des opérations CRUD via ORM ;
	MySQL Connector : Connexion entre l’application et la base MySQL ;
	Spring Boot Starter Validation : Validation des données entrantes ;
	Lombok:  Réduction du code répétitif (getters, setters, constructeurs).
5)	Fonctionnalités implémentées

	 Création d’une tâche (POST /api/tasks) ;
	 Récupération de toutes les tâches (GET /api/tasks) ;
	 Récupération d’une tâche par ID (GET /api/tasks/{id}) ;
	 Modification d’une tâche (PUT /api/tasks/{id}) ;
	 Suppression d’une tâche (DELETE /api/tasks/{id}) ;
	 Gestion des statuts HTTP (201, 200, 204, 404, 400) ;
	 Validation des données avec @NotBlank et @Valid.
