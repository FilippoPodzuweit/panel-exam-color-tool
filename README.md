# panel-exam-color-tool

[![Build & Package](https://github.com/FilippoPodzuweit/panel-exam-color-tool/actions/workflows/maven.yml/badge.svg?branch=main)](https://github.com/FilippoPodzuweit/panel-exam-color-tool/actions/workflows/maven.yml)

Kleines Tool, das zu einer Eingabefarbe die Komplementärfarbe und die RGB-Werte ausgibt.

## So führst du das Tool lokal aus

Voraussetzung: Java 17 + Maven installiert.

## RGB-Werte eines Farbnamen

Neben der Komplementärfarbe gibt das Tool auch die **RGB-Werte** der eingegebenen Farbe aus.

```bash
mvn -q clean package
java -jar target/panel-exam-color-tool-1.0.0.jar blue
``