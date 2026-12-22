# Like Hero To Zero

Prototyp einer Webanwendung zur Fallstudie IPWA02-01 (IU Internationale Hochschule, Aufgabenstellung 1).
Bürger\*innen können ohne Anmeldung den aktuellsten CO2-Ausstoß ihres Landes nachlesen.
Angemeldete Wissenschaftler\*innen können Werte ergänzen und korrigieren.

## Technik

- Java 17
- Jakarta EE 10: Jakarta Faces 4.0 (Mojarra), CDI 4.0 (Weld), Jakarta Persistence 3.1 (Hibernate 6.6)
- PrimeFaces 14
- MySQL 8.4
- Apache Tomcat 10.1
- Maven

## Voraussetzungen

- JDK 17
- Apache Tomcat 10.1
- MySQL Server 8.4 (z. B. mit MySQL Workbench)
- Eclipse IDE for Enterprise Java and Web Developers oder Maven auf der Kommandozeile

## Datenbank einrichten

Die folgenden Schritte als `root` ausführen, zum Beispiel in MySQL Workbench.

1. Datenbank und App-Benutzer anlegen. Das Passwort frei wählen und für Schritt 3 merken.

   ```sql
   CREATE DATABASE like_hero_to_zero CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
   CREATE USER 'lhtz_app'@'localhost' IDENTIFIED BY 'eigenes_passwort';
   GRANT SELECT, INSERT, UPDATE, DELETE ON like_hero_to_zero.* TO 'lhtz_app'@'localhost';
   ```

   Die App bekommt nur Lese- und Schreibrechte auf Daten. Tabellen anlegen oder löschen kann sie nicht.

2. Die Skripte aus dem Ordner `daten` in dieser Reihenfolge ausführen:
   - `daten/schema.sql` legt die Tabellen `LAND`, `EMISSION` und `WISSENSCHAFTLER` an.
   - `daten/daten.sql` lädt 217 Länder und 11.165 Emissionswerte (1970 bis 2024).

## Konfiguration

3. Die Datei `src/main/resources/META-INF/persistence.example.xml` kopieren, die Kopie `persistence.xml` nennen und im selben Ordner speichern.
   Darin `HIER_PASSWORT_EINTRAGEN` durch das Passwort aus Schritt 1 ersetzen.

   Die `persistence.xml` steht in der `.gitignore`, damit keine Zugangsdaten im öffentlichen Repository landen.

## Starten

**In Eclipse:**
1. File → Import → Maven → Existing Maven Projects → diesen Ordner wählen.
2. Rechtsklick auf das Projekt → Run As → Run on Server → Tomcat 10.1.
3. Im Browser öffnen: <http://localhost:8080/like-hero-to-zero/index.xhtml>

**Ohne IDE:**
1. `mvn package` ausführen.
2. Die Datei target/like-hero-to-zero.war in den Ordner webapps von Tomcat kopieren.
3. Tomcat starten und dieselbe Adresse öffnen.

## Demo-Zugang

| Benutzername | Passwort |
|---|---|
| `sam` | `Porter2026` |

Das Konto wird beim ersten Aufruf der Anmeldung automatisch angelegt.
Das Passwort wird nur als PBKDF2-Hash gespeichert.
Einen Standardzugang mit veröffentlichtem Passwort gibt es nur, weil es ein Prototyp ist. Im echten Betrieb dürfte es ihn nicht geben.

## Seiten

| Seite | Zugang | Inhalt |
|---|---|---|
| `index.xhtml` | öffentlich | Land wählen, aktuellster CO2-Wert mit Jahr und Quellenhinweis |
| `login.xhtml` | öffentlich | Anmeldung für Wissenschaftler\*innen |
| `backend/datenpflege.xhtml` | nur nach Anmeldung | Werte eines Landes ansehen, ergänzen und korrigieren |

Alle Seiten unter `/backend/` schützt ein Servlet-Filter (`LoginFilter`).

## Projektstruktur

```
like-hero-to-zero/
├── daten/                      SQL-Skripte für Schema und Daten
├── src/main/java/de/likeherotozero/
│   ├── controller/             EmissionController, LoginController, BackendController
│   ├── dao/                    EmissionDAO, WissenschaftlerDAO
│   ├── entity/                 Land, Emission, Wissenschaftler
│   ├── filter/                 LoginFilter
│   ├── session/                CurrentUser
│   └── util/                   JpaUtil, PasswortHasher
├── src/main/resources/META-INF/
│   └── persistence.example.xml Vorlage ohne Zugangsdaten
└── src/main/webapp/
    ├── index.xhtml
    ├── login.xhtml
    ├── backend/datenpflege.xhtml
    └── resources/css/style.css
```

## Datenquelle und Lizenz

World Bank: Carbon dioxide (CO2) emissions (total) excluding LULUCF (Mt CO2e), Indikator `EN.GHG.CO2.MT.CE.AR5`, Stand 11.11.2026.
Die Werte stammen aus der Emissionsdatenbank EDGAR und sind Schätzwerte.
Lizenz: [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/)

Für `daten.sql` wurde die CSV-Datei der Weltbank einmalig aufbereitet: Regionen und Aggregate wie „World“ wurden entfernt, und die Jahresspalten wurden in Zeilen (Land, Jahr, Wert) umgewandelt.
Das Skript daten/konvertierung.py erzeugt die Datei aus dem CSV-Download.

---

Keep on keeping on.
