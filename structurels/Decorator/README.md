# 🎁 Pattern Decorator

![Catégorie](https://img.shields.io/badge/Cat%C3%A9gorie-Structure-1f6feb?style=flat-square) ![GoF](https://img.shields.io/badge/Gang%20of%20Four-informational?style=flat-square)

⬅️ Retour aux [notes Design Patterns](README.md)

## 📖 Définition

**Ajouter dynamiquement des responsabilités (comportements) à un objet**, sans modifier sa classe, en l'**enveloppant** dans des objets « décorateurs » qui ont la **même interface** que lui.

C'est une alternative flexible à l'héritage pour étendre un objet.

**Use cases** : boissons avec suppléments, flux Java (`BufferedInputStream(new FileInputStream(...))`), options d'un produit, filtres/middlewares, compression et chiffrement de données.

## ❌ Le problème (sans Decorator)

Une boisson avec des suppléments : avec l'héritage, chaque combinaison devient une classe.

```
EspressoNoisette, EspressoChocolat, EspressoNoisetteChocolat,
EspressoNoisetteChocolatChantilly, DecaVanille, DecaNoisetteVanille ...
```

* **Explosion de classes** : N boissons × toutes les combinaisons de suppléments.
* Impossible d'ajouter ou de retirer un supplément **à l'exécution**.
* Changer le prix d'un supplément = modifier de nombreuses classes.

## 🎁 Analogie : le cadeau emballé

Un objet (le cadeau) : on l'enveloppe dans du papier, puis un ruban, puis une boîte. Chaque couche **ajoute** quelque chose, mais le cadeau reste le même à l'intérieur. On peut empiler les couches dans l'ordre et en nombre qu'on veut.

Pareil pour un `Espresso` : on l'enveloppe dans `Vanilla`, puis `Chocolat`, puis `Chantilly`. Chaque couche ajoute sa description et son prix.

## 🧠 Vocabulaire

* **Component** : classe/interface commune à l'objet de base et aux décorateurs (`Boisson`).
* **ConcreteComponent** : l'objet de base qu'on décore (`Espresso`, `Deca`).
* **Decorator** : classe abstraite qui **est une** `Boisson` et **possède une** `Boisson` (`DecoratorBoisson`).
* **ConcreteDecorator** : ajoute un comportement avant/après la délégation (`Noisette`, `Chocolat`, `Chantilly`, `Vanilla`).

## 🗺️ Diagramme de classe

```mermaid
classDiagram
    class Boisson {
        <<abstract>>
        #description: String
        +getDescription() String
        +count()* double
    }
    class Espresso {
        +count() double
    }
    class Deca {
        +count() double
    }
    class DecoratorBoisson {
        <<abstract>>
        #boisson: Boisson
        +DecoratorBoisson(b: Boisson)
    }
    class Noisette {
        +getDescription() String
        +count() double
    }
    class Chocolat {
        +getDescription() String
        +count() double
    }
    class Chantilly
    class Vanilla
    Boisson <|-- Espresso
    Boisson <|-- Deca
    Boisson <|-- DecoratorBoisson
    DecoratorBoisson <|-- Noisette
    DecoratorBoisson <|-- Chocolat
    DecoratorBoisson <|-- Chantilly
    DecoratorBoisson <|-- Vanilla
    DecoratorBoisson o-- Boisson : boisson
```

## 💡 Explication

* Le décorateur a **une double relation** avec `Boisson` :
  * **hérite** de `Boisson` → le client le traite comme une boisson normale ;
  * **contient** une `Boisson` (`boisson`) → il peut déléguer à l'objet enveloppé.
* Chaque décorateur **délègue** puis **ajoute** son comportement :
  * `getDescription()` → `boisson.getDescription() + " au noisette"`
  * `count()` → `2.5 + boisson.count()`
* Comme un décorateur est une `Boisson`, on peut **l'envelopper à son tour** : empilement illimité.
* La classe `Espresso` n'est **jamais modifiée** → respect du principe ouvert/fermé (OCP).
* Ajouter un supplément : créer **une seule** nouvelle classe décorateur.

## 🔄 Déroulement (l'appel traverse les couches)

```java
Boisson b = new Chocolat(new Vanilla(new Espresso()));
b.count();
```

```mermaid
sequenceDiagram
    participant C as Client
    participant Ch as Chocolat
    participant V as Vanilla
    participant E as Espresso
    C->>Ch: count()
    Ch->>V: count()
    V->>E: count()
    E-->>V: prix Espresso
    V-->>Ch: prix Espresso + Vanilla
    Ch-->>C: prix Espresso + Vanilla + Chocolat
```

Chaque couche **ajoute son prix** au résultat de la couche intérieure. Le prix final = somme de tous.

## 🎁 Structure en oignon

```mermaid
flowchart LR
    C[Client] --> A["Chocolat"] --> B["Vanilla"] --> D["Espresso"]
```

## 💻 Exemple Java

```java
// Component
public abstract class Boisson {
    protected String description;

    public String getDescription() { return description; }

    public abstract double count();
}

// ConcreteComponent
public class Deca extends Boisson {
    public Deca() { description = "Deca"; }

    @Override
    public double count() { return 11.5; }
}

// Decorator (est une Boisson ET a une Boisson)
public abstract class DecoratorBoisson extends Boisson {
    protected Boisson boisson;

    public DecoratorBoisson(Boisson boisson) { this.boisson = boisson; }
}

// ConcreteDecorator
public class Noisette extends DecoratorBoisson {

    public Noisette(Boisson boisson) { super(boisson); }

    @Override
    public String getDescription() {
        return boisson.getDescription() + " au noisette";
    }

    @Override
    public double count() {
        return 2.5 + boisson.count();
    }
}

// Client
public class Main {
    public static void main(String[] args) {
        Boisson boisson = new Espresso();
        System.out.println(boisson.getDescription());
        System.out.println(boisson.count());

        boisson = new Noisette(boisson);                 // + noisette
        System.out.println(boisson.getDescription());
        System.out.println(boisson.count());

        // Empilement de plusieurs décorateurs
        boisson = new Noisette(new Chantilly(new Chocolat(new Vanilla(boisson))));
        System.out.println(boisson.getDescription());
        System.out.println(boisson.count());
    }
}
```

💡 On peut mettre **deux fois le même décorateur** (ici `Noisette` est appliqué deux fois : le prix est ajouté deux fois). C'est impossible à faire avec une simple classe par combinaison.

## ⚖️ Decorator vs autres patterns

| | **Decorator** | **Proxy** | **Composite** | **Adapter** |
|---|---|---|---|---|
| But | **Ajouter** des fonctionnalités | **Contrôler l'accès** | Traiter **arbre** d'objets uniformément | **Rendre compatible** |
| Interface | **Identique** | **Identique** | Identique | **Différente** |
| Objets enveloppés | 1 (empilable) | 1 | **Plusieurs** enfants | 1 |
| Choix à l'exécution | ✅ Empilement libre | Souvent fixe | ✅ | Fixe |

> **Decorator vs Composite** : même structure (un objet qui contient un `Component`), mais Decorator a **un seul** enfant et **ajoute** du comportement, alors que Composite a **plusieurs** enfants et sert à **agréger**.

## ⚖️ Decorator vs héritage

| | Héritage | Decorator |
|---|---|---|
| Moment | À la **compilation** | À l'**exécution** |
| Combinaisons | Une classe par combinaison | **Empilement** libre |
| Nombre de classes | Explose | 1 par supplément |

## ⚠️ Limites

* **Beaucoup de petits objets** : difficile à lire et à déboguer.
* **L'ordre peut compter** (ex. chiffrer puis compresser ≠ compresser puis chiffrer).
* Retirer un décorateur au milieu de la pile est difficile.
* Le client voit un type `Boisson` : impossible d'accéder à une méthode propre à un décorateur sans cast.

## 🌍 Exemples réels

* **Java I/O** : `new BufferedReader(new InputStreamReader(new FileInputStream("a.txt")))`
* **Collections** : `Collections.unmodifiableList(list)`, `Collections.synchronizedList(list)`
* **Web** : middlewares, filtres de servlets (logging, authentification, compression)

## 📌 Résumé

| Rôle | Exemple |
|---|---|
| **Component** | `Boisson` |
| **ConcreteComponent** | `Espresso`, `Deca` |
| **Decorator** | `DecoratorBoisson` |
| **ConcreteDecorator** | `Noisette`, `Chocolat`, `Chantilly`, `Vanilla` |
| **Client** | `Main` |

> **Decorator = envelopper un objet dans des couches qui ajoutent du comportement, tout en gardant la même interface. Chaque couche délègue à l'objet intérieur puis ajoute sa part.**

**Catégorie** : Structure (structural)
