Spring Boot JWT Autentimise ja Netflix API Projekt
See on Spring Bootil põhinev rakendus, mis demonstreerib turvalist
 kasutajate autentimist JSON Web Token (JWT) abil ja pakub API-d Netflixi saadete haldamiseks.
Tehnoloogiad
Java 21
Spring Boot 3.x
Spring Security (JWT autentimine)
PostgreSQL (Andmebaas)
Hibernate/JPA (ORM)

Funktsioonid
Kasutajate registreerimine ja sisselogimine.
Turvaline autentimine JWT märkide (token) abil (toetatud nii päised kui ka HttpOnly küpsised).
CORS seadistus Front-end rakenduste jaoks (React, Angular).
Netflixi saadete andmete haldamine (/api/v1/netflix-shows).
RSA krüpteering JWT allkirjastamiseks.

Seadistamine
1. Andmebaas
Veendu, et sul on töötav PostgreSQL instants. Loo andmebaas nimega jwt_db:
code
SQL
CREATE DATABASE jwt_db;
Andmebaasi kasutajanimi ja parool on vaikimisi postgres. Neid saad muuta failis src/main/resources/application.properties.
2. Turvavõtmed
Rakendus kasutab RSA algoritmi. Veendu, et failid private.pem ja public.pem asuvad järgmisel teel:
C:/projects/spring-Boot-JWT-Auth/src/main/resources/
3. Rakenduse käivitamine
Käivita rakendus Maveni abil:
code
Bash
mvn spring-boot:run
Rakendus käivitub aadressil: http://localhost:8080
API Lõpp-punktid
Avalikud lõpp-punktid (autentimist ei nõuta):
POST /auth/register - Uue kasutaja loomine.
POST /auth/login - Sisselogimine ja JWT väljastamine.
GET /v3/api-docs - OpenAPI dokumentatsioon.
GET /swagger-ui/** - Swaggeri veebiliides.
Kaitstud lõpp-punktid (nõuavad JWT-d):
GET /api/v1/netflix-shows - Kõigi kirjete nimekiri.
GET /api/v1/netflix-shows/{id} - Ühe kirje vaatamine ID põhjal.
POST /api/v1/netflix-shows - Uue kirje lisamine.
JWT Seadistus
Rakendus on seadistatud kasutama JWT-d kahel viisil:
Authorization Päis: Bearer <token>
HttpOnly Küpsis: Nimega jwt-token, mis on turvalisuse huvides JavaScriptile kättesaamatu.
Märgi kehtivusaeg:
Access Token: 24 tundi (86400000 ms)
Refresh Token: 7 päeva (604800000 ms)
CORS Poliitika
Lubatud on päringud järgmistelt aadressidelt:
http://localhost:3000 (React)
http://localhost:4200 (Angular)
http://localhost:8080 (Local)
Näidisandmed (Netflix API)
Päringu GET /api/v1/netflix-shows/5 vastuse näidis:
code
JSON
{
    "message": "Record retrieved successfully",
    "status": 200,
    "data": {
        "id": 5,
        "showType": "TV_SHOW",
        "title": "Stranger Things",
        "releaseYear": 2016,
        "rating": "TV-14",
        "description": "A group of young friends witness supernatural forces..."
    }
}
