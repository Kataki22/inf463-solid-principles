# LSP — Liskov Substitution Principle

## Énoncé du principe

> Un sous-type `S` doit pouvoir être substitué à son type de base `T` dans
> toute l'application où `T` est utilisé, **sans provoquer de comportement
> indésirable**.

Autrement dit, si `B` et `C` sont deux implémentations de `A`, alors `B` et
`C` doivent être interchangeables sans affecter l'exécution du programme. Une
sous-classe doit respecter le contrat de sa classe parente.

## Le problème dans `avant/`

`Square` hérite de `Rectangle`. Or un rectangle possède deux dimensions
indépendantes (`width` et `height`), tandis qu'un carré impose l'égalité des
côtés. La redéfinition de `setWidth` et `setHeight` dans `Square` casse le
contrat :

```java
Rectangle rectangle1 = new Square();
rectangle1.setWidth(5);
rectangle1.setHeight(4);
// Attendu : aire = 5 * 4 = 20
// Obtenu  : aire = 4 * 4 = 16
```

Conséquences :

- Le code client qui manipule un `Rectangle` obtient un résultat inattendu
  lorsqu'on lui substitue un `Square`.
- Le contrat implicite de `Rectangle` (« largeur et hauteur sont indépendantes »)
  n'est pas respecté par `Square`.
- Le polymorphisme devient dangereux : la sous-classe n'est pas réellement
  substituable à la classe parente.

## La correction dans `apres/`

On supprime l'héritage `Square extends Rectangle` et on introduit une
abstraction commune `Shape` avec `getArea()`. `Square` et `Rectangle`
implémentent chacun `Shape` indépendamment :

- `Square` possède un seul côté et calcule `side * side`.
- `Rectangle` possède une largeur et une hauteur et calcule `width * height`.

Les deux types sont désormais interchangeables lorsqu'on ne dépend que de
`Shape`, et aucun contrat de dimension n'est violé. Le carré n'étant plus un
sous-type de rectangle, il n'est pas tenu d'en respecter le contrat.

## Exécution

```bash
javac lsp/avant/*.java && java lsp.avant.Mainlsp
javac lsp/apres/*.java && java lsp.apres.Mainlsp2
```
