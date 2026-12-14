# 🧶 Site Web Tricot

## 📌 Présentation du projet

Site web dédié à l'univers du tricot, développé en Java avec une architecture MVC (Modèle-Vue-Contrôleur).

L'application utilise Apache Tomcat 10 comme serveur d'applications.

## 🛠️ Technologies utilisées

- Java / JDK
- Apache Tomcat 10
- Jakarta Servlet
- JSP (JavaServer Pages)
- JSTL
- JDBC
- HTML5
- CSS3
- Eclipse IDE
- Git et GitHub

## 📋 Prérequis

Avant de lancer le projet, installer :

- Java JDK
- Eclipse IDE for Enterprise Java and Web Developers
- Apache Tomcat 10.0
- Git
- Un serveur de base de données compatible avec le projet

## 🚀 Installation et lancement

### 1. Cloner le dépôt GitHub

```bash
git clone https://github.com/hernandeznicolasB/Site_web_tricot_30.git
```

### 2. Importer le projet dans Eclipse

- Ouvrir Eclipse IDE.
- Aller dans `File > Import`.
- Sélectionner `General > Existing Projects into Workspace`.
- Sélectionner le dossier du projet.
- Cliquer sur `Finish`.

### 3. Configurer Apache Tomcat 10

- Télécharger Apache Tomcat depuis https://tomcat.apache.org/
- Ouvrir l'onglet `Servers` dans Eclipse.
- Créer un nouveau serveur.
- Sélectionner `Apache > Tomcat v10.0 Server`.
- Indiquer le dossier d'installation de Tomcat.
- Ajouter le projet `Site_web_tricot_30` au serveur.

### 4. Configurer la base de données

Renseigner les paramètres de connexion à la base de données dans le fichier :

`src/main/webapp/WEB-INF/ressources/bddconf.properties`

Les identifiants de connexion doivent être configurés localement et ne doivent pas être publiés sur GitHub.

### 5. Démarrer l'application

Effectuer un clic droit sur le projet :

`Run As > Run on Server`

Sélectionner Apache Tomcat 10 et démarrer le serveur.

L'application est accessible par défaut à l'adresse :

http://localhost:8080/Site_web_tricot_30/

## 📂 Architecture du projet

- `src/main/java` : code source Java.
- `beans` : modèles et objets Java.
- `controlers` : contrôleurs de l'application.
- `DAO` : accès à la base de données.
- `requests` : gestion des requêtes.
- `tools` : classes utilitaires.
- `src/main/webapp` : ressources web.
- `css` : feuilles de style.
- `images` : ressources graphiques.
- `WEB-INF/pages_jsp` : pages JSP.
- `WEB-INF/pages_jstl` : pages JSTL.
- `WEB-INF/lib` : bibliothèques Java.
- `WEB-INF/web.xml` : configuration de l'application.

## 👤 Auteur

Nicolas Hernandez

GitHub : https://github.com/hernandeznicolasB
