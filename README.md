# Gestion des Prêts et Remboursements

## Description

Ce projet permet de gérer les prêts et remboursements pour les clients, incluant l'ajout de clients, la création de prêts, l'enregistrement de remboursements, et la visualisation de statistiques détaillées. L'application offre une interface graphique intuitive avec synchronisation automatique en temps réel entre tous les panneaux.

**Note importante** : L'application est entièrement synchronisée en temps réel. Lorsque vous ajoutez, modifiez ou supprimez un élément (client, prêt ou remboursement), tous les panneaux de l'application se mettent à jour automatiquement sans nécessiter de rafraîchissement manuel.

## Fonctionnalités

### 1. Gestion des Clients
Permet de gérer les clients de l'application en offrant les fonctionnalités suivantes :
- **Ajouter un client** : Créer un nouveau client avec nom, catégorie et ville
- **Modifier un client** : Mettre à jour les informations d'un client existant
- **Supprimer un client** : Retirer un client de la base de données (supprime également ses prêts et remboursements associés)
- **Rechercher un client** : Filtrer les clients par catégorie
- **Visualiser la liste** : Afficher tous les clients dans un tableau

### 2. Gestion des Prêts
Permet de créer et gérer les prêts accordés aux clients :
- **Ajouter un prêt** : Créer un nouveau prêt en spécifiant :
  - Le client bénéficiaire
  - Le montant du prêt
  - Le taux d'intérêt (en %)
  - La date de début du prêt
- **Modifier un prêt** : Mettre à jour les informations d'un prêt existant
- **Supprimer un prêt** : Retirer un prêt de la base de données (supprime également les remboursements associés)
- **Filtrer les prêts** : Rechercher des prêts non remboursés
- **Visualiser les détails** : Afficher tous les prêts avec leurs informations complètes

### 3. Gestion des Remboursements
Permet d'enregistrer et suivre les remboursements effectués sur les prêts :
- **Ajouter un remboursement** : Enregistrer un nouveau remboursement en précisant :
  - Le prêt concerné
  - La date du remboursement
  - Le montant remboursé
- **Modifier un remboursement** : Mettre à jour les informations d'un remboursement
- **Supprimer un remboursement** : Retirer un remboursement de la base de données
- **Encours du client** : Afficher l'encours du client bénéficiaire du prêt séléctionné
- **Visualiser l'historique** : Afficher tous les remboursements avec leurs détails

### 4. Statistiques et Visualisation
Affiche des statistiques détaillées et des graphiques pour analyser les données :
- **Statistiques des clients** : Nombre total des des clients enregistrés.
- **Graphiques interactifs** : Visualisation graphique des données avec JFreeChart.
- **Calculs automatiques** : nombre des prêts restants à rembourser, totaux, etc.

## Tables

### 1. Client
- `id` (int) : Identifiant unique du client (clé primaire, auto-incrémenté)
- `nom` (varchar) : Nom du client
- `categorie` (varchar) : Catégorie du client (particulier, entreprise, etc.)
- `ville` (varchar) : Ville du client

### 2. Pret
- `id` (int) : Identifiant unique du prêt (clé primaire, auto-incrémenté)
- `client_id` (int) : Identifiant du client (clé étrangère vers Client)
- `montant` (decimal) : Montant du prêt
- `taux` (int) : Taux d'intérêt en pourcentage
- `date_debut` (date) : Date de début du prêt
- `FOREIGN KEY (client_id)` : Référence à `Client(id)` avec suppression en cascade

### 3. Remboursement
- `id` (int) : Identifiant unique du remboursement (clé primaire, auto-incrémenté)
- `pret_id` (int) : Identifiant du prêt (clé étrangère vers Pret)
- `date_remboursement` (date) : Date du remboursement
- `montant` (decimal) : Montant remboursé
- `FOREIGN KEY (pret_id)` : Référence à `Pret(id)` avec suppression en cascade

## Codes SQL

Voici les requêtes SQL pour créer les tables et insérer des données :

### Création des tables

```sql
CREATE TABLE IF NOT EXISTS client (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    categorie VARCHAR(50) NOT NULL,
    ville VARCHAR(50) NOT NULL
);

CREATE TABLE IF NOT EXISTS pret (
    id INT AUTO_INCREMENT PRIMARY KEY,
    client_id INT NOT NULL,
    montant DECIMAL(10,2) NOT NULL,
    taux INT NOT NULL,
    date_debut DATE NOT NULL,
    FOREIGN KEY (client_id) REFERENCES client(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS remboursement (
    id INT AUTO_INCREMENT PRIMARY KEY,
    pret_id INT NOT NULL,
    date_remboursement DATE NOT NULL,
    montant DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (pret_id) REFERENCES pret(id) ON DELETE CASCADE
);
```

### Exemples d'insertion de données

```sql
-- Insertion de clients
INSERT INTO client (nom, categorie, ville) VALUES 
('Salma Issis', 'Particulier', 'Marrakech'),
('Entreprise ABC', 'Entreprise', 'Rabat'),
('Aya Elfaizani', 'Particulier', 'Casablanca');

-- Insertion de prêts
INSERT INTO pret (client_id, montant, taux, date_debut) VALUES 
(1, 50000.00, 5, '2026-01-15'),
(2, 200000.00, 4, '2025-02-01'),
(3, 30000.00, 6, '2025-03-10');

-- Insertion de remboursements
INSERT INTO remboursement (pret_id, date_remboursement, montant) VALUES 
(1, '2026-02-15', 5000.00),
(1, '2025-03-15', 5000.00),
(2, '2025-03-01', 20000.00);
```

## Technologies utilisées

- **Langage** : Java 21
- **Framework d'interface graphique** : Java Swing
- **Base de données** : MySQL
- **Bibliothèque graphique** : JFreeChart
- **Gestionnaire de build** : Maven
- **Outils de développement** :
  - IDE : NetBeans
  - Outil de gestion de base de données : phpMyAdmin
- **Accès aux données** : JDBC (MySQL Connector/J 8.0.33)
  
## Diagramme de classe

<img width="898" height="609" alt="image" src="https://github.com/user-attachments/assets/8dde6c59-37c6-4067-920c-34d2ea040caf" />


## Architecture du projet

L'application suit une architecture en couches (MVC - Model-View-Controller) avec les composants suivants :

### Couche Présentation (View)
- **MainFrame** : Fenêtre principale de l'application avec un système d'onglets
- **ClientPanel** : Interface pour la gestion des clients
- **PretPanel** : Interface pour la gestion des prêts
- **RemboursementPanel** : Interface pour la gestion des remboursements
- **StatPanel** : Interface pour l'affichage des statistiques et graphiques

### Couche Modèle (Model)
- **Client** : Représente un client avec ses attributs (id, nom, catégorie, ville)
- **Pret** : Représente un prêt avec ses attributs (id, client, montant, taux, date_debut)
- **Remboursement** : Représente un remboursement avec ses attributs (id, pret, date, montant)

### Couche Service (Business Logic)
- **ClientService** : Gestion de la logique métier pour les clients
- **PretService** : Gestion de la logique métier pour les prêts
- **RemboursementService** : Gestion de la logique métier pour les remboursements

### Couche DAO (Data Access Object)
- **IDAO** : Interface générique définissant les opérations CRUD
- **ClientDAO / ClientDAOImpl** : Accès aux données des clients
- **PretDAO / PretDAOImpl** : Accès aux données des prêts
- **RemboursementDAO / RemboursementDAOImpl** : Accès aux données des remboursements

### Couche Utilitaire (Util)
- **DBConnection** : Gestion de la connexion à la base de données MySQL
- **DatabaseInitializer** : Initialisation automatique des tables de la base de données
- **AppDataManager** : Gestionnaire centralisé de données (Singleton) qui coordonne la synchronisation
- **DataChangeListener** : Interface pour le pattern Observer permettant la synchronisation en temps réel

### Flux de données
1. L'utilisateur interagit avec les **Panels** (View)
2. Les Panels appellent les **Services** appropriés
3. Les Services exécutent la logique métier et appellent les **DAO**
4. Les DAO utilisent **JDBC** pour interagir avec la **base de données MySQL**
5. Après chaque modification, **AppDataManager** notifie tous les listeners enregistrés
6. Tous les Panels reçoivent la notification et se mettent à jour automatiquement

### Synchronisation en temps réel
Le système utilise le pattern **Observer** via `AppDataManager` et `DataChangeListener` :
- Chaque panel s'enregistre comme listener auprès de l'AppDataManager
- Lors d'une modification (ajout, suppression, mise à jour), le service notifie l'AppDataManager
- L'AppDataManager diffuse la notification à tous les panels enregistrés
- Chaque panel se rafraîchit automatiquement pour afficher les données à jour
- **Résultat** : Aucun rafraîchissement manuel n'est nécessaire, tous les panneaux restent synchronisés

## Structure du projet

```
prets-remboursements/
│
├── src/
│   └── main/
│       └── java/
│           ├── model/
│           │   ├── Client.java
│           │   ├── Pret.java
│           │   └── Remboursement.java
│           │
│           ├── dao/
│           │   ├── IDAO.java
│           │   ├── ClientDAO.java
│           │   ├── PretDAO.java
│           │   ├── RemboursementDAO.java
│           │   └── impl/
│           │       ├── ClientDAOImpl.java
│           │       ├── PretDAOImpl.java
│           │       └── RemboursementDAOImpl.java
│           │
│           ├── service/
│           │   ├── ClientService.java
│           │   ├── PretService.java
│           │   └── RemboursementService.java
│           │
│           ├── view/
│           │   ├── MainFrame.java
│           │   ├── ClientPanel.java
│           │   ├── PretPanel.java
│           │   ├── RemboursementPanel.java
│           │   └── StatPanel.java
│           │
│           ├── util/
│           │   ├── DBConnection.java
│           │   ├── DatabaseInitializer.java
│           │   ├── AppDataManager.java
│           │   └── DataChangeListener.java
│           │
│           └── test/
│               └── Main.java
│
├── pom.xml
└── README.md
```

## Installation et Configuration

### Prérequis
- Java JDK 21 ou supérieur
- MySQL Server 8.0 ou supérieur
- Maven 3.6 ou supérieur
- NetBeans IDE (recommandé) ou tout autre IDE Java

### Étapes d'installation

1. **Cloner le projet**
   ```bash
   git clone <url-du-repository>
   cd prets-remboursements
   ```

2. **Configurer la base de données**
   - Créer une base de données MySQL nommée `prets_remboursements`
   ```sql
   CREATE DATABASE prets_remboursements;
   ```
   - Mettre à jour les informations de connexion dans `DBConnection.java` :
     - URL de la base de données
     - Nom d'utilisateur
     - Mot de passe

3. **Compiler le projet avec Maven**
   ```bash
   mvn clean install
   ```

4. **Exécuter l'application**
   - Via Maven :
   ```bash
   mvn exec:java
   ```
   - Via NetBeans : Clic droit sur le projet → Run
   - Via ligne de commande :
   ```bash
   java -jar target/prets-remboursements-1.0-SNAPSHOT.jar
   ```

5. **Initialisation automatique**
   - Au premier lancement, les tables seront créées automatiquement
   - Vous pouvez commencer à utiliser l'application immédiatement

## Guide d'utilisation

1. **Lancer l'application** : Exécuter la classe `Main.java`
2. **Gérer les clients** : Onglet "Clients" pour ajouter, modifier ou supprimer des clients
3. **Créer des prêts** : Onglet "Prêts" pour enregistrer de nouveaux prêts
4. **Enregistrer des remboursements** : Onglet "Remboursements" pour suivre les paiements
5. **Consulter les statistiques** : Onglet "Statistiques" pour visualiser les graphiques et analyses
6. **Synchronisation automatique** : Toute modification est immédiatement visible dans tous les onglets sans rafraîchissement


## Vidéo de démo


https://github.com/user-attachments/assets/9e4287e6-92b1-436a-9212-746d95c6c2ec


## Auteur

**Salma Issis**
