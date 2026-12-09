# ALEX MORPH

Fabric 1.21.11 custom player-morph mod. Target runtime: Java 21. Android/Zalith compatibility is a design target and must be verified in-game.

## Foundation 0.1.0
- Fabric common and client entrypoints
- Morph profile registry
- Internal bone/cube model representation
- Importer interfaces and file-format detection for Blockbench .bbmodel and Bedrock .geo.json
- Explicit import size/count limits

## Build
Install JDK 21 and run:
```bash
./gradlew build
```
The JAR is produced in build/libs.

## Current limitations
The importer classes are scaffolding only: full Blockbench/Bedrock conversion, UV/texture pipeline, renderer integration, animation playback, GUI, server-authoritative networking, and abilities are not implemented yet. No build or in-game test is claimed until CI/device testing passes.
