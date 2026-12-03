# Principes SOLID — INF463

Dépôt pédagogique regroupant les cinq principes SOLID étudiés dans le cours
**INF463 : Développement sous Java CMS** (Université de Yaoundé I, 2026-2027).

Pour chaque principe, le dépôt contient :

- une version **erronée** du code (`avant/`) tirée du support de cours ;
- un fichier `README.md` qui énonce le principe et explique précisément le problème ;
- une version **corrigée** du code (`apres/`).

## Contenu

| Principe | Sigle | Exemple | Dossier |
| --- | --- | --- | --- |
| Single Responsibility Principle | SRP | Classe `Book` | [`srp/`](srp/) |
| Open-Closed Principle | OCP | `AreaCalculator` | [`ocp/`](ocp/) |
| Liskov Substitution Principle | LSP | `Rectangle` / `Square` | [`lsp/`](lsp/) |
| Interface Segregation Principle | ISP | `Worker` / `RobotWorker` | [`isp/`](isp/) |
| Dependency Inversion Principle | DIP | `OrderProcessor` / `MySQLDatabase` | [`dip/`](dip/) |

## Prérequis

- Java 17 ou supérieur (`javac` et `java` disponibles dans le `PATH`).
- Aucun outil de build externe n'est nécessaire.

## Structure type

```text
<principe>/
├── README.md      # énoncé du principe + analyse du problème
├── avant/         # code qui viole le principe
└── apres/         # code corrigé
```

## Compiler et exécuter

Depuis la racine du dépôt, pour un principe donné :

```bash
# Version erronée (exemple avec le SRP)
javac srp/avant/*.java
java srp.avant.Main

# Version corrigée
javac srp/apres/*.java
java srp.apres.Main
```

Remplacez `srp` par `ocp`, `lsp`, `isp` ou `dip`, et la classe `Main`
par celle indiquée dans le `README.md` du principe concerné.

## Nettoyer les fichiers compilés

```bash
find . -name "*.class" -delete
```

## Source

Exemples adaptés du support de cours
**INF463 — Principes SOLID (26-27)**, Valéry MONTHE, Université de Yaoundé I.
