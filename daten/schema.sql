-- Schema für "Like Hero To Zero"
-- Ausführen als root in MySQL Workbench

USE like_hero_to_zero;

-- Länder und Territorien (ohne Aggregate wie "World")
CREATE TABLE LAND (
  laendercode CHAR(3)      NOT NULL,
  name        VARCHAR(100) NOT NULL,
  PRIMARY KEY (laendercode)
);

-- Konten der Wissenschaftler*innen
CREATE TABLE WISSENSCHAFTLER (
  id             INT          NOT NULL AUTO_INCREMENT,
  benutzername   VARCHAR(50)  NOT NULL,
  passwort_hash  VARCHAR(255) NOT NULL,
  name           VARCHAR(100) NOT NULL,
  PRIMARY KEY (id),
  UNIQUE (benutzername)
);

-- Emissionswerte: höchstens ein Wert pro Land und Jahr
CREATE TABLE EMISSION (
  id            BIGINT        NOT NULL AUTO_INCREMENT,
  laendercode   CHAR(3)       NOT NULL,
  jahr          SMALLINT      NOT NULL,
  wert_mt       DECIMAL(12,4) NOT NULL,
  geaendert_von INT           NULL,
  geaendert_am  DATETIME      NULL,
  PRIMARY KEY (id),
  UNIQUE (laendercode, jahr),
  -- Should we have connected? Hier: ja.
  FOREIGN KEY (laendercode)   REFERENCES LAND (laendercode),
  FOREIGN KEY (geaendert_von) REFERENCES WISSENSCHAFTLER (id),
  CHECK (wert_mt >= 0),
  CHECK (jahr >= 1970)
);