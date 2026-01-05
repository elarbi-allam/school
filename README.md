# Mini-Projet Spring Boot : Application de Gestion Scolaire

**Année Universitaire** : 2025-2026  
**Étudiant** : Elarbi Allam

---

## 📋 Présentation du Projet

Application web de gestion scolaire développée avec Spring Boot permettant la gestion complète des élèves, filières, cours et dossiers administratifs. Le projet implémente une architecture MVC avec Spring Data JPA pour la persistance et Thymeleaf pour le rendu des vues.

---

## 🛠️ Technologies Utilisées

### Backend
- **Spring Boot 3.2.0** : Framework principal
- **Spring Data JPA** : Gestion de la persistance
- **Spring MVC** : Architecture Model-View-Controller
- **Lombok** : Réduction du code boilerplate

### Frontend
- **Thymeleaf** : Moteur de templates
- **Bootstrap 5** : Framework CSS responsive
- **JavaScript** : Interactivité côté client

### Base de Données
- **H2 Database** : Base de données en mémoire
- **MySQL/PostgreSQL** : Support pour migration en production

### Outils
- **Maven** : Gestion des dépendances
- **Java 17** : Version du JDK

---

## 📊 Modèle de Données

### Entités Principales

#### 1. Élève
- `id` : Identifiant unique
- `nom` : Nom de l'élève
- `prenom` : Prénom de l'élève
- Relations : Filière (ManyToOne), Cours (ManyToMany), DossierAdministratif (OneToOne)

#### 2. Filière
- `id` : Identifiant unique
- `code` : Code unique de la filière
- `nom` : Nom de la filière
- Relations : Élèves (OneToMany), Cours (OneToMany)

#### 3. Cours
- `id` : Identifiant unique
- `code` : Code unique du cours
- `intitule` : Intitulé du cours
- Relations : Filière (ManyToOne), Élèves (ManyToMany)

#### 4. DossierAdministratif
- `id` : Identifiant unique
- `numeroInscription` : Format FILIERE-ANNEE-ID (ex: INFO-2025-1)
- `dateCreation` : Date de création automatique
- Relations : Élève (OneToOne)

### Relations entre Entités

```
ELEVE (N) ←→ (1) FILIERE
ELEVE (1) ←→ (1) DOSSIER_ADMINISTRATIF
ELEVE (N) ←→ (N) COURS
FILIERE (1) ←→ (N) COURS
```

---

## 🏗️ Architecture du Projet

```
src/main/java/com/elarbiallam/school/
├── controllers/              # Contrôleurs MVC
│   ├── HomeController.java
│   ├── EleveController.java
│   ├── FiliereController.java
│   ├── CoursController.java
│   └── DossierAdministratifController.java
├── entities/                 # Entités JPA
│   ├── Eleve.java
│   ├── Filiere.java
│   ├── Cours.java
│   └── DossierAdministratif.java
├── repositories/             # Repositories Spring Data
│   ├── EleveRepository.java
│   ├── FiliereRepository.java
│   ├── CoursRepository.java
│   └── DossierAdministratifRepository.java
├── services/                 # Services métier
│   ├── EleveService.java
│   ├── FiliereService.java
│   └── CoursService.java
├── DataLoader.java          # Chargement données de test
└── SchoolApplication.java   # Classe principale

src/main/resources/
├── templates/               # Vues Thymeleaf
│   ├── index.html          # Page d'accueil
│   ├── eleves/             # Gestion élèves
│   │   ├── list.html
│   │   ├── form.html
│   │   └── details.html
│   ├── filieres/           # Gestion filières
│   │   ├── list.html
│   │   ├── form.html
│   │   └── details.html
│   ├── cours/              # Gestion cours
│   │   ├── list.html
│   │   └── form.html
│   └── dossiers/           # Gestion dossiers
│       └── list.html
└── application.yml          # Configuration
```

---

## ✨ Fonctionnalités Implémentées

### 1. Gestion des Élèves
- ✅ CRUD complet (Create, Read, Update, Delete)
- ✅ Affectation à une filière
- ✅ Inscription/désinscription à des cours
- ✅ Création automatique du dossier administratif
- ✅ Affichage des détails complets (filière, cours, dossier)

### 2. Gestion des Filières
- ✅ CRUD complet
- ✅ Affichage de la liste des élèves par filière
- ✅ Affichage de la liste des cours par filière
- ✅ Statistiques (nombre d'élèves, nombre de cours)

### 3. Gestion des Cours
- ✅ CRUD complet
- ✅ Rattachement à une filière
- ✅ Visualisation du nombre d'élèves inscrits
- ✅ Liste des élèves par cours

### 4. Gestion des Dossiers Administratifs
- ✅ Création automatique lors de l'ajout d'un élève
- ✅ Génération du numéro d'inscription (format: FILIERE-ANNEE-ID)
- ✅ Mise à jour automatique si changement de filière
- ✅ Affichage centralisé de tous les dossiers

---

## 🚀 Installation et Exécution

### Prérequis
- JDK 17 ou supérieur
- Maven 3.6+

### Étapes d'Installation

1. **Extraire le projet**
```bash
unzip school.zip
cd school
```

2. **Compiler le projet**
```bash
mvn clean install
```

3. **Lancer l'application**
```bash
mvn spring-boot:run
```

4. **Accéder à l'application**
- URL principale : http://localhost:8080
- Console H2 : http://localhost:8080/h2-console
  - JDBC URL : `jdbc:h2:mem:schooldb`
  - Username : `sa`
  - Password : (vide)

---

## 🗂️ Données de Test

L'application charge automatiquement des données de test au démarrage :

### Filières
- INFO - Informatique
- MATH - Mathématiques
- PHYS - Physique

### Cours
- CS101 - Introduction à la programmation (Informatique)
- CS201 - Structures de données (Informatique)
- MATH101 - Algèbre linéaire (Mathématiques)

### Élèves
- Ahmed Alami (Informatique) - Inscrit à CS101 et CS201
- Fatima Benali (Mathématiques) - Inscrit à MATH101
- Youssef El Idrissi (Informatique) - Inscrit à CS101

---

## 🔍 Points Techniques Importants

### 1. Génération Automatique du Numéro d'Inscription

Le numéro d'inscription est généré automatiquement selon le format :
```
CODE_FILIERE-ANNEE-ID_ELEVE
```

Exemple : `INFO-2025-1`

Implémentation dans `EleveService.java` :
```java
private String generateNumeroInscription(Eleve eleve) {
    String filiereCode = eleve.getFiliere() != null ? 
        eleve.getFiliere().getCode() : "NONE";
    int annee = LocalDate.now().getYear();
    Long eleveId = eleve.getId();
    
    return String.format("%s-%d-%d", filiereCode, annee, eleveId);
}
```

### 2. Gestion des Relations Bidirectionnelles

Les relations ManyToMany sont maintenues de manière cohérente grâce à des méthodes utilitaires :

```java
public void addCours(Cours c) {
    this.cours.add(c);
    c.getEleves().add(this);
}

public void removeCours(Cours c) {
    this.cours.remove(c);
    c.getEleves().remove(this);
}
```

### 3. Transactions et Cascade

Les opérations CRUD respectent les contraintes de cascade :
- Suppression d'une filière → suppression des cours associés
- Suppression d'un élève → suppression du dossier administratif
- Désinscription maintient la cohérence bidirectionnelle

---

## 📱 Interface Utilisateur

### Pages Principales

1. **Page d'Accueil** (`/`)
  - 4 cartes d'accès rapide (Élèves, Filières, Cours, Dossiers)
  - Menu de navigation global

2. **Liste des Élèves** (`/eleves`)
  - Tableau avec toutes les informations
  - Actions : Détails, Modifier, Supprimer
  - Bouton d'ajout

3. **Détails Élève** (`/eleves/{id}`)
  - Informations personnelles
  - Filière affectée
  - Dossier administratif (numéro d'inscription, date)
  - Liste des cours suivis
  - Formulaire d'inscription à un cours

4. **Liste des Filières** (`/filieres`)
  - Tableau avec statistiques
  - Actions CRUD

5. **Détails Filière** (`/filieres/{id}`)
  - Informations de la filière
  - Liste des élèves
  - Liste des cours

6. **Liste des Cours** (`/cours`)
  - Tableau avec filière et nombre d'inscrits
  - Actions CRUD

7. **Liste des Dossiers** (`/dossiers`)
  - Vue centralisée de tous les dossiers administratifs
  - Informations complètes par élève

### Design
- Interface responsive (Bootstrap 5)
- Navigation intuitive
- Codes couleur cohérents
- Confirmations pour les suppressions
- Badges pour les statuts

---

## 🔧 Configuration

### Fichier application.yml

```yaml
spring:
  application:
    name: school
  
  datasource:
    url: jdbc:h2:mem:schooldb
    driver-class-name: org.h2.Driver
    username: sa
    password: ""
  
  jpa:
    database-platform: org.hibernate.dialect.H2Dialect
    hibernate:
      ddl-auto: create-drop
    show-sql: true
    properties:
      hibernate:
        format_sql: true
  
  h2:
    console:
      enabled: true
      path: /h2-console
  
  thymeleaf:
    cache: false
```

### Migration vers MySQL

Pour utiliser MySQL en production, modifier `application.yml` :

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/schooldb
    driver-class-name: com.mysql.cj.jdbc.Driver
    username: root
    password: your_password
  
  jpa:
    database-platform: org.hibernate.dialect.MySQLDialect
    hibernate:
      ddl-auto: update
```

Et ajouter la dépendance MySQL dans `pom.xml` :
```xml
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <scope>runtime</scope>
</dependency>
```

---

## 📦 Dépendances Maven

```xml
<dependencies>
    <!-- Spring Boot Starters -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-data-jpa</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-thymeleaf</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-validation</artifactId>
    </dependency>
    
    <!-- Database -->
    <dependency>
        <groupId>com.h2database</groupId>
        <artifactId>h2</artifactId>
        <scope>runtime</scope>
    </dependency>
    
    <!-- Lombok -->
    <dependency>
        <groupId>org.projectlombok</groupId>
        <artifactId>lombok</artifactId>
        <scope>provided</scope>
    </dependency>
    
    <!-- Bootstrap (WebJars) -->
    <dependency>
        <groupId>org.webjars</groupId>
        <artifactId>bootstrap</artifactId>
        <version>5.3.0</version>
    </dependency>
</dependencies>
```

---

## ✅ Conformité avec le Cahier des Charges

| Exigence | Statut | Détails |
|----------|--------|---------|
| Entités JPA | ✅ | 4 entités implémentées |
| Relations | ✅ | OneToOne, OneToMany, ManyToMany |
| Repositories | ✅ | Spring Data JPA |
| Base H2/MySQL | ✅ | H2 configurée, MySQL supportée |
| CRUD Filières | ✅ | + liste élèves/cours |
| CRUD Cours | ✅ | + rattachement filière |
| CRUD Élèves | ✅ | + affectation + inscription |
| Dossier Auto | ✅ | Création automatique |
| N° Inscription | ✅ | Format FILIERE-ANNEE-ID |
| Interface Thymeleaf | ✅ | Bootstrap 5 responsive |
| Page d'accueil | ✅ | Menu de navigation |
| Liste élèves | ✅ | CRUD complet |
| Détails élève | ✅ | Filière, cours, dossier |
| Liste filières | ✅ | Implémentée |
| Liste cours | ✅ | Implémentée |

---

## 🎓 Compétences Mises en Pratique

- Architecture MVC avec Spring Boot
- Persistance avec Spring Data JPA
- Gestion des relations JPA complexes
- Services transactionnels
- Templates Thymeleaf dynamiques
- Interface responsive Bootstrap
- Gestion des formulaires
- Validation des données
- Navigation entre entités liées

---

## 📝 Notes

- Les données sont en mémoire (H2) et se réinitialisent au redémarrage
- La console H2 permet de visualiser et requêter la base de données
- Les logs SQL sont activés pour le débogage
- L'application peut être packagée en JAR exécutable avec `mvn package`

---

**Projet réalisé dans le cadre du cours de Spring Boot - Année Universitaire 2025-2026**