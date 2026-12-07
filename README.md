# AllTheLeaks — backport Forge 1.16.5 et 1.18.2

Backport non officiel des correctifs mémoire **vanilla** d’[AllTheLeaks](https://github.com/pietro-lopes/AllTheLeaks) 1.1.6 (Uncandango, MIT). Le dépôt officiel ne fournit que 1.20.1 et 1.21.

Ce n’est pas le port complet du jar 1.20.1. Les correctifs des mods tiers (JEI, AE2, Create, GeckoLib, etc.) ne sont pas inclus : leurs mixins visent du bytecode 1.20.1.

Mod id : `alltheleaks`.

## Projets

| Dossier | Minecraft | Forge | Java |
| --- | --- | --- | --- |
| `1.18.2/` | 1.18.2 | 40.3.12 | 17 |
| `1.16.5/` | 1.16.5 | 36.2.42 | 17 pour Gradle, bytecode 8 |

## Build

```bat
cd 1.18.2
gradlew build
```

```bat
cd 1.16.5
gradlew build
```

Le jar est dans `build/libs`.

En 1.16.5, le build génère localement `build/mappings/official_to_srg.tsrg` à partir de MCPConfig. Ce fichier de mappings Mojang n’est pas dans le dépôt.

## Correctifs

- la source de dégâts d’une entité vivante est relâchée toutes les 41 ticks
- le modèle de l’Ender Dragon ne garde plus l’entité après le rendu
- la cible du curseur et le `hitResult` sont vidés au changement de monde
- un FakePlayer ne reste plus enregistré sur les advancements
- les `ResourceLocation` internent leurs chaînes
- 1.18.2 seulement : la liste passive d’`EntityTickList` est vidée (cette classe n’existe pas en 1.16.5)
