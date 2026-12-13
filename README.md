# Cleaner Hit

Fabric-Mod für Minecraft 1.21.11 (nur Client). Das Item in der Hand taucht beim Schlagen
nicht mehr nach unten weg, Schlagen sieht aus wie Abbauen.

Die Idee stammt aus der Funktion "Cleaner Hit" von John's Tweaks (Modrinth).
Der Code ist eine eigene Neuumsetzung.

## Ausschalten

`config/cleanerhit.json` öffnen und `"enabled": false` setzen, dann Spiel neu starten.

## Jar bauen

Auf GitHub pushen, der Workflow `build` baut die Jar (Reiter Actions, Artifact `cleanerhit-jar`).
Für ein Release einen Tag pushen, z. B. `v1.0.0`.
