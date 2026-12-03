# DIP — Dependency Inversion Principle

## Énoncé du principe

> Les modules de haut niveau (aspect métier) ne doivent pas dépendre des
> modules de bas niveau (aspect implémentation). Les deux doivent dépendre
> d'**abstractions**.

- Les abstractions ne doivent pas dépendre des détails.
- Les détails doivent dépendre des abstractions.

Une classe ne doit pas connaître l'implémentation concrète de ses dépendances.

## Le problème dans `avant/`

`OrderProcessor` (module de haut niveau, logique métier) instancie lui-même
une base de données concrète :

```java
public class OrderProcessor {
    private MySQLDatabase database;

    public OrderProcessor() {
        this.database = new MySQLDatabase();
    }
}
```

Conséquences :

- `OrderProcessor` est **fortement couplé** à `MySQLDatabase`.
- Impossible de réutiliser `OrderProcessor` avec MongoDB, PostgreSQL ou un
  simple stockage en mémoire sans modifier la classe.
- Impossible de remplacer la base par un double de test : les tests unitaires
  dépendent d'une vraie implémentation.
- La logique métier dépend d'un détail technique, alors que la dépendance
  devrait aller dans le sens inverse (le détail dépend de l'abstraction).

## La correction dans `apres/`

On introduit l'interface `Database`, puis on injecte la dépendance par le
constructeur :

```java
public class OrderProcessor {
    private Database database;

    public OrderProcessor(Database database) {
        this.database = database;
    }
}
```

`MySQLDatabase` et `MongoDBDatabase` implémentent tous deux `Database`.
`OrderProcessor` ne dépend plus que de l'abstraction et ne connaît plus les
détails. C'est le `Main` (ou un conteneur d'injection) qui choisit
l'implémentation concrète.

Ainsi :

- le module de haut niveau dépend d'une abstraction ;
- les détails (MySQL, MongoDB) dépendent aussi de cette abstraction ;
- les implémentations sont interchangeables et testables.

## Exécution

```bash
javac dip/avant/*.java && java dip.avant.Main
javac dip/apres/*.java && java dip.apres.Main
```
