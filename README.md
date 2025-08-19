# Devoir Project

Application Java modulaire construite avec Maven, illustrant une architecture en couches, une intégration avec PostgreSQL, et un service web SOAP via JAX-WS.

# Structure du Projet

```
Devoir-Project/
├── metier/              # Module métier (DAO, DTO, entités, mappers)
│   ├── dao/             # Accès aux données
│   ├── dto/             # Objets de transfert de données
│   ├── entity/          # Entités
│   ├── mapper/          # Mappers entre entités et DTO
│   ├── config/          # Connexion PostgreSQL
│   └── exception/       # Exceptions personnalisées
│   └── service/         # Services
├── soap/                # Module service web SOAP (JAX-WS)
│   ├── endpoint/        # Implémentation du service SOAP
│   ├── factory/         # Fabrique de services
│   └── webapp/          # Fichiers de configuration (web.xml, sun-jaxws.xml)
├── pom.xml              # Fichier Maven parent
```

# Fonctionnalités

- Architecture en couches : DAO, DTO, entités, mappers
- Conception modulaire : séparation du métier et des services SOAP
- Connexion à PostgreSQL via JDBC
- Service Web SOAP avec JAX-WS
- Déploiement au format `.war`

# Technologies utilisées

- Java 8+
- Maven
- PostgreSQL
- JAX-WS (Java API for XML Web Services)
- Servlet API
- Apache Tomcat

## Installation et exécution

### 1. Cloner le dépôt

```bash
git https://github.com/mouh10/Devoir-Soap-Metier.git
cd Devoir-Project
```

### 2. Configuration de la base de données

Modifier les paramètres de connexion dans le fichier : java/metier/src/main/java/com/isi/metier/config/PGSQLConnection.java

# Base de données
Exécutez `database.sql` dans PgAdmin et adaptez si besoin (user et password).

Assurez-vous que votre base de données PostgreSQL est active et accessible.

# 3. Compiler le projet

```bash
mvn clean install
```

# 4. Déployer le service SOAP

Le module `soap` est généré sous forme de `.war`. Pour le déployer :

- Copier le fichier `soap/target/soap_war.war` dans le dossier `webapps/` de votre serveur Tomcat.
- Démarrer le serveur.
- Accéder au service via : `http://localhost:8080/soap_war/`

# 5. Accéder au WSDL

Le WSDL sera exposé à :

```
http://localhost:8080/soap_war/ImplementationService?wsdl
```
2025 Mohamed Devopto — Tous droits réservés.