# SRP — Single Responsibility Principle

## Énoncé du principe

> Une classe ne doit avoir qu'une seule responsabilité, c'est-à-dire
> **une seule raison de changer**.

Une responsabilité regroupe ce qu'une classe **sait** et ce qu'elle est
**capable de faire**. Si deux raisons différentes peuvent amener à modifier
la même classe, alors elle viole le SRP.

## Le problème dans `avant/`

La classe `Book` porte quatre responsabilités distinctes :

1. **Modèle de données** : stocker le titre, l'auteur et le contenu.
2. **Présentation** : afficher le livre avec `printToScreen()`.
3. **Persistance** : sauvegarder le livre avec `saveToDatabase()`.
4. **Logique métier** : gérer l'emprunt avec `emprunter()`.

Conséquences :

- Modifier le format d'affichage, changer la base de données ou faire évoluer
  la règle d'emprunt oblige à toucher **la même classe `Book`**.
- La classe est fortement couplée à des détails techniques (affichage, stockage)
  alors qu'elle devrait représenter uniquement une entité métier.
- Les tests sont plus difficiles : impossible de tester la persistance sans
  charger aussi la présentation et la logique métier.
- La cohésion est faible et la maintenabilité se dégrade.

## La correction dans `apres/`

La solution sépare les quatre responsabilités en classes dédiées :

| Classe | Responsabilité |
| --- | --- |
| `BookSRP` | Données du livre (entité) |
| `BookPrinter` | Présentation (écran, HTML) |
| `BookSaver` | Persistance (base de données, fichier) |
| `BookBusinessLogic` | Logique métier (emprunt, autres services) |

Ainsi, chaque classe n'a plus qu'une seule raison de changer. On peut ajouter
un nouveau format d'affichage ou un nouveau mode de sauvegarde sans modifier
`BookSRP`.

## Exécution

```bash
javac srp/avant/*.java && java srp.avant.Main
javac srp/apres/*.java && java srp.apres.Main
```
