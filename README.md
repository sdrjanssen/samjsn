# Autogarage Web-API

**Student:** Sam Janssen  
**Datum:** 23-11-2025  
**Leerlijn:** Backend 2.0 - Eindopdracht

## Inhoudsopgave
1. [Projectbeschrijving](#projectbeschrijving)
2. [Kernfunctionaliteiten](#kernfunctionaliteiten)
3. [Technische Specificaties](#technische-specificaties)
4. [Vereisten](#vereisten)
5. [Installatie Instructies](#installatie-instructies)
6. [Database Configuratie](#database-configuratie)
7. [Project Structuur](#project-structuur)
8. [API Endpoints](#api-endpoints)
9. [Gebruikersrollen](#gebruikersrollen)
10. [Test Accounts](#test-accounts)
11. [Testing](#testing)
12. [Postman Collectie](#postman-collectie)
13. [Bekende Limitaties](#bekende-limitaties)
14. [GitHub Repository](#github-repository)

## Projectbeschrijving

Deze REST web-API is ontwikkeld voor een autogarage om het probleem van fysieke reparatiebriefjes op te lossen. De handgeschreven briefjes zijn vaak moeilijk leesbaar en leiden tot fouten bij het maken van bonnetjes. Deze applicatie digitaliseert het volledige proces van klantregistratie, auto-onderhoud, keuringen en het genereren van bonnen.

## Kernfunctionaliteiten

De vier belangrijkste functionaliteiten van deze web-API zijn:

1. **Authenticatie & Autorisatie** - Registreren en inloggen met verschillende gebruikersrollen (KASSAMEDEWERKER, MONTEUR)
2. **Klant- en Autobeheer** - Kassamedewerkers kunnen klanten en hun auto's toevoegen en beheren in het systeem
3. **Keuringen en Reparaties** - Monteurs kunnen keuringen uitvoeren, tekortkomingen registreren en reparaties beheren
4. **Bonnen Genereren** - Kassamedewerkers kunnen automatisch bonnen genereren op basis van uitgevoerde reparaties (inclusief bestandsupload/download functionaliteit)

## Technische Specificaties

- **Framework:** Spring Boot 3.5.6
- **Java versie:** 17 (LTS)
- **Database:** PostgreSQL
- **Security:** Spring Security met JWT tokens
- **Build tool:** Maven
- **Package structuur:** `com.samjsn`

## Vereisten

Voor het draaien van deze applicatie heb je nodig:
- Java 17 of hoger
- Maven 3.6 of hoger
- PostgreSQL database
- IntelliJ IDEA (aanbevolen) of andere Java IDE

## Installatie Instructies

### Stap 1: Project clonen
```bash
git clone https://github.com/sdrjanssen/samjsn.git
cd samjsn
```

### Stap 2: Database opzetten
1. Installeer PostgreSQL indien nog niet geÃ¯nstalleerd
2. Maak een nieuwe database aan:
```sql
CREATE DATABASE autogarage_db;
```

### Stap 3: Application.properties configureren
Pas het bestand `src/main/resources/application.properties` aan met jouw database gegevens:
```properties
# Database configuratie
spring.datasource.url=jdbc:postgresql://localhost:5432/autogarage_db
spring.datasource.username=jouw_username
spring.datasource.password=jouw_password
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect

# JWT configuratie
jwt.secret=mySecretKey123!@#$%^&*()_+mySecretKey123!@#$%^&*()_+
jwt.expiration=86400000

# Server port
server.port=8080
```

### Stap 4: Dependencies installeren
```bash
mvn clean install
```

### Stap 5: Applicatie starten
```bash
mvn spring-boot:run
```

De applicatie is nu bereikbaar op: `http://localhost:8080`

## Database Configuratie

De applicatie gebruikt PostgreSQL als database. Bij het opstarten worden automatisch de benodigde tabellen aangemaakt via Hibernate. Testdata wordt geladen via `src/main/resources/data.sql`.

**Database schema bevat:**
- Gebruikers tabel (voor authenticatie)
- Klanten tabel
- Auto's tabel (Many-to-One relatie met Klanten)
- Keuringen tabel (Many-to-One relatie met Auto's)
- Tekortkomingen tabel (Many-to-One relatie met Keuringen)
- Reparaties tabel (Many-to-One relatie met Auto's)
- Reparatiehandelingen tabel (Many-to-One relatie met Reparaties)

## Project Structuur

```
samjsn/
â”œâ”€â”€ src/
â”‚   â”œâ”€â”€ main/
â”‚   â”‚   â”œâ”€â”€ java/
â”‚   â”‚   â”‚   â””â”€â”€ com/
â”‚   â”‚   â”‚       â””â”€â”€ samjsn/
â”‚   â”‚   â”‚           â”œâ”€â”€ config/             # Security en JWT configuratie
â”‚   â”‚   â”‚           â”œâ”€â”€ controller/         # REST controllers
â”‚   â”‚   â”‚           â”œâ”€â”€ dto/               # Data Transfer Objects
â”‚   â”‚   â”‚           â”œâ”€â”€ exception/         # Custom exceptions en handlers
â”‚   â”‚   â”‚           â”œâ”€â”€ model/             # JPA Entity classes
â”‚   â”‚   â”‚           â”œâ”€â”€ repository/        # JPA Repository interfaces
â”‚   â”‚   â”‚           â”œâ”€â”€ service/           # Business logic services
â”‚   â”‚   â”‚           â””â”€â”€ SamjsnApplication.java
â”‚   â”‚   â””â”€â”€ resources/
â”‚   â”‚       â”œâ”€â”€ application.properties     # Configuratie bestand
â”‚   â”‚       â””â”€â”€ data.sql                  # InitiÃ«le test data
â”‚   â””â”€â”€ test/
â”‚       â””â”€â”€ java/                         # Unit en integratie tests
â”œâ”€â”€ pom.xml                               # Maven dependencies
â”œâ”€â”€ README.md                             # Dit bestand
â””â”€â”€ Collection__BA_samjsn_postman_collection.json # Postman collectie
```

## API Endpoints

### Authenticatie Endpoints
- `POST /api/auth/registreer` - Nieuwe gebruiker registreren
- `POST /api/auth/inloggen` - Inloggen (returnt JWT token)

### Klanten Endpoints (Alleen KASSAMEDEWERKER)
- `GET /api/klanten` - Alle klanten ophalen
- `GET /api/klanten/{id}` - Specifieke klant ophalen
- `POST /api/klanten` - Nieuwe klant toevoegen
- `PUT /api/klanten/{id}` - Klant gegevens updaten
- `DELETE /api/klanten/{id}` - Klant verwijderen

### Auto's Endpoints (Alleen KASSAMEDEWERKER)
- `GET /api/autos` - Alle auto's ophalen
- `GET /api/autos/{id}` - Specifieke auto ophalen
- `GET /api/autos/klant/{klantId}` - Auto's van specifieke klant
- `POST /api/autos` - Nieuwe auto toevoegen
- `PUT /api/autos/{id}` - Auto gegevens updaten
- `DELETE /api/autos/{id}` - Auto verwijderen

### Keuringen Endpoints (Alleen MONTEUR)
- `GET /api/keuringen` - Alle keuringen ophalen
- `GET /api/keuringen/{id}` - Specifieke keuring ophalen
- `POST /api/keuringen` - Nieuwe keuring toevoegen
- `PUT /api/keuringen/{id}` - Keuring updaten

### Tekortkomingen Endpoints (Alleen MONTEUR)
- `GET /api/keuringen/{keuringId}/tekortkomingen` - Tekortkomingen van keuring
- `POST /api/keuringen/{keuringId}/tekortkomingen` - Tekortkoming toevoegen
- `DELETE /api/tekortkomingen/{id}` - Tekortkoming verwijderen

### Reparaties Endpoints (Alleen MONTEUR)
- `GET /api/reparaties` - Alle reparaties ophalen
- `GET /api/reparaties/{id}` - Specifieke reparatie ophalen
- `POST /api/reparaties` - Nieuwe reparatie starten
- `PUT /api/reparaties/{id}/status` - Reparatie status updaten

### Bonnen Endpoints (Alleen KASSAMEDEWERKER)
- `POST /api/bonnen/genereer/{reparatieId}` - PDF bon genereren
- `GET /api/bonnen/{id}/download` - Bon downloaden als PDF bestand

## Gebruikersrollen

Het systeem kent 2 actieve rollen (de 3e rol BACKOFFICE is optioneel en niet geÃ¯mplementeerd):

| Rol | Rechten |
|-----|---------|
| **KASSAMEDEWERKER** | Klanten beheren, auto's beheren, bonnen genereren |
| **MONTEUR** | Keuringen uitvoeren, tekortkomingen toevoegen, reparaties beheren |

## Test Accounts

De volgende test accounts zijn beschikbaar na het laden van `data.sql`:

| Gebruikersnaam | Wachtwoord | Rol |
|----------------|------------|-----|
| kassa01        | wachtwoord123 | KASSAMEDEWERKER |
| monteur01      | wachtwoord123 | MONTEUR |

## Testing

### Unit Tests uitvoeren:
```bash
mvn test
```

### Integratie Tests uitvoeren:
```bash
mvn verify
```

### Test Coverage rapport:
De test coverage kan bekeken worden in:
`target/site/jacoco/index.html`

**Test structuur:**
- 2 integratietests voor de controller laag
- 10+ unit tests voor de service laag met 100% line coverage
- Gebruik van de AAA pattern (Arrange, Act, Assert)

## Postman Collectie

Een complete Postman collectie is beschikbaar: `Collection__BA_samjsn_postman_collection.json`

**Importeren in Postman:**
1. Open Postman
2. Klik op "Import"
3. Selecteer het bestand `Collection__BA_samjsn_postman_collection.json`
4. De collectie bevat alle endpoints met voorbeelddata

**Gebruik:**
1. Eerst inloggen via `/api/auth/inloggen` endpoint
2. Kopieer de JWT token uit de response
3. Gebruik de token in de Authorization header: `Bearer {token}`

## Bekende Limitaties

- JWT tokens zijn 24 uur geldig
- Bestandsupload is gelimiteerd tot 5MB
- Geen implementatie van wachtwoord reset functionaliteit
- BACKOFFICE rol is niet geÃ¯mplementeerd
- Geen onderdelen/voorraad beheer

## GitHub Repository

Het project is beschikbaar op GitHub:
https://github.com/sdrjanssen/samjsn

---

*Dit project is ontwikkeld als eindopdracht voor de Backend leerlijn van NOVI Hogeschool.*