Officina

Progetto Java con Quarkus per gestire clienti e automobili

Cosa serve:
Java 21
PostgreSQL

Avvio:
Creare un database PostgreSQL chiamato officina
Importare il file OFFICINA_DB.sql
Impostare le credenziali nel file officina_java/src/main/resources/application.properties

Per avviare il progetto:
cd officina_java
.\mvnw.cmd quarkus:dev

L'applicazione sarà disponibile all'indirizzo http://localhost:8080

API principali:
/customer per i clienti
/car per le automobili
