# ISP — Interface Segregation Principle

## Énoncé du principe

> Un client ne doit pas être forcé de dépendre de méthodes qu'il n'utilise pas.

Il vaut mieux **plusieurs petites interfaces ciblées** qu'une seule grosse
interface générale. Le client ne doit voir que les services dont il a
réellement besoin.

## Le problème dans `avant/`

L'interface `Worker` impose deux méthodes à toutes ses implémentations :

```java
public interface Worker {
    void work();
    void eat();
}
```

Or `RobotWorker` ne mange pas. Il est pourtant contraint d'implémenter `eat()`
et doit lever une exception :

```java
throw new UnsupportedOperationException("Les Robots ne mangent pas");
```

Conséquences :

- `RobotWorker` dépend d'une méthode qu'il n'utilise pas et ne peut pas
  honorer.
- Le contrat de `Worker` est mensonger pour les robots : l'appel à `eat()`
  échoue à l'exécution.
- Tout client manipulant un `Worker` ne peut pas savoir, à la compilation, si
  `eat()` est réellement supporté.
- L'interface est trop large : elle mélange deux responsabilités distinctes
  (travailler et manger).

## La correction dans `apres/`

On découpe l'interface en interfaces plus petites :

```java
interface Workable {
    void work();
}

interface Eatable extends Workable {
    void eat();
}
```

- `HumanWorker implements Eatable` : il travaille et mange.
- `RobotWorker implements Workable` : il travaille uniquement.

Chaque classe ne dépend plus que des méthodes qui la concernent. Aucune
implémentation n'est forcée de fournir un comportement qu'elle ne peut pas
assurer.

## Exécution

```bash
javac isp/avant/*.java && java isp.avant.Main
javac isp/apres/*.java && java isp.apres.MainISP
```
