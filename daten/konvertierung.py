"""Erzeugt daten/daten.sql aus dem CSV-Download der Weltbank.

Quelle: World Bank, Indikator EN.GHG.CO2.MT.CE.AR5 (CC BY 4.0)
https://data.worldbank.org/indicator/EN.GHG.CO2.MT.CE.AR5

Aufruf (im Ordner mit den entpackten CSV-Dateien):
    python3 konvertierung.py > daten.sql

Schritte:
1. Nur Einträge mit Region in der Metadatendatei übernehmen,
   Aggregate wie "World" oder "Euro area" haben keine Region.
2. Breitformat (eine Spalte je Jahr) in Zeilen (Land, Jahr, Wert) umwandeln.
3. Leere Zellen auslassen.
"""
import csv
import glob
import sys

BATCH = 500  # Zeilen pro INSERT, damit die Anweisungen handlich bleiben


def datei(muster):
    treffer = glob.glob(muster)
    if len(treffer) != 1:
        sys.exit(f"Datei nicht eindeutig gefunden: {muster}")
    return treffer[0]


def sql_text(s):
    return "'" + s.replace("'", "''") + "'"


def main():
    meta = datei("Metadata_Country_API_EN.GHG.CO2.MT.CE.AR5*.csv")
    daten = datei("API_EN.GHG.CO2.MT.CE.AR5*.csv")

    with open(meta, encoding="utf-8-sig", newline="") as f:
        laender_codes = {z["Country Code"] for z in csv.DictReader(f) if z["Region"].strip()}

    with open(daten, encoding="utf-8-sig", newline="") as f:
        zeilen = list(csv.reader(f))
    kopf_index = next(i for i, z in enumerate(zeilen) if z and z[0] == "Country Name")
    kopf = zeilen[kopf_index]
    jahres_spalten = [(i, int(k)) for i, k in enumerate(kopf) if k.strip().isdigit()]

    laender = {}
    werte = []
    for z in zeilen[kopf_index + 1:]:
        if len(z) < 2 or z[1] not in laender_codes:
            continue
        laender[z[1]] = z[0]
        for i, jahr in jahres_spalten:
            if i < len(z) and z[i].strip():
                werte.append((z[1], jahr, float(z[i])))

    werte.sort()
    out = sys.stdout
    out.write('-- Daten für "Like Hero To Zero"\n')
    out.write("-- Quelle: World Bank, EN.GHG.CO2.MT.CE.AR5 (Stand 11.11.2026), Lizenz CC BY 4.0\n")
    out.write("-- Aufbereitet aus der CSV: nur Länder mit Region in Metadata_Country (ohne Aggregate),\n")
    out.write("-- Breitformat (eine Spalte je Jahr) in Zeilen (Land, Jahr, Wert) umgewandelt.\n")
    out.write("-- Ausführen als root NACH schema.sql.\n\n")
    out.write("USE like_hero_to_zero;\n\n")

    out.write("INSERT INTO LAND (laendercode, name) VALUES\n")
    out.write(",\n".join(f"  ({sql_text(c)}, {sql_text(n)})" for c, n in sorted(laender.items())))
    out.write(";\n")

    for start in range(0, len(werte), BATCH):
        teil = werte[start:start + BATCH]
        out.write("\nINSERT INTO EMISSION (laendercode, jahr, wert_mt) VALUES\n")
        out.write(",\n".join(f"  ({sql_text(c)}, {j}, {w:.4f})" for c, j, w in teil))
        out.write(";\n")

    print(f"{len(laender)} Länder, {len(werte)} Werte", file=sys.stderr)


if __name__ == "__main__":
    main()
