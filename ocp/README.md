# OCP — Open-Closed Principle

## Énoncé du principe

> Les entités logicielles (classes, packages, etc.) doivent être
> **ouvertes à l'extension** et **fermées à la modification**.

- **Ouvertes à l'extension** : on peut ajouter de nouvelles fonctionnalités
  non prévues à la création.
- **Fermées à la modification** : l'ajout d'une fonctionnalité ne doit pas
  modifier le code existant déjà testé et livré.

L'abstraction et le polymorphisme sont les moyens d'y parvenir.

## Le problème dans `avant/`

`AreaCalculator.calculateArea(Object shape)` utilise une cascade de
`instanceof` pour reconnaître le type de forme :

```java
if (shape instanceof Rectangle) { ... }
else if (shape instanceof Circle) { ... }
else { throw new IllegalArgumentException("Unknown shape"); }
```

Conséquences :

- Ajouter un `Triangle` oblige à **modifier** `AreaCalculator`, donc à rouvrir
  une classe déjà testée et livrée.
- Chaque nouveau type augmente la taille de la méthode et le risque de
  régression.
- La classe dépend des détails concrets (`Rectangle`, `Circle`) au lieu d'une
  abstraction.
- On obtient un code **rigide** (difficile à étendre) et **fragile** (une
  modification peut casser les cas existants).

## La correction dans `apres/`

On introduit l'interface `Shape` avec la méthode `calculateArea()`. Chaque
forme implémente son propre calcul :

- `Rectangle implements Shape`
- `Circle implements Shape`

`AreaCalculator2` ne connaît plus que l'abstraction :

```java
public double calculateArea(Shape shape) {
    return shape.calculateArea();
}
```

Ajouter une nouvelle forme consiste désormais à **créer une nouvelle classe**
qui implémente `Shape`, sans toucher au code existant. Le calculateur reste
fermé à la modification et le système est ouvert à l'extension.

## Exécution

```bash
javac ocp/avant/*.java && java ocp.avant.Main
javac ocp/apres/*.java && java ocp.apres.Main
```
