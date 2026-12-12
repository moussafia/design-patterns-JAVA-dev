# 🧱 Pattern Template Method

![Catégorie](https://img.shields.io/badge/Cat%C3%A9gorie-Comportement-d29922?style=flat-square) ![GoF](https://img.shields.io/badge/Gang%20of%20Four-informational?style=flat-square)

⬅️ Retour aux [notes Design Patterns](README.md)

## 📖 Définition

Définir le **squelette d'un algorithme** dans une classe parente, en laissant les **sous-classes redéfinir certaines étapes** sans changer la structure (l'ordre) de l'algorithme.

**Use cases** : import de données (CSV, JSON, XML), génération de rapports (PDF, HTML), cycle de test (setUp, test, tearDown), servlets (`doGet`, `doPost`).

## 📝 Analogie : l'examen

L'administration fixe le processus : distribuer les copies, **répondre aux questions**, ramasser les copies, **corriger**. Chaque enseignant remplit seulement les étapes qui dépendent de sa matière. Il ne peut ni changer l'ordre, ni sauter le ramassage.

## 🧠 Vocabulaire

* **AbstractClass** : classe parente qui contient le template method.
* **Template method** : méthode `final` qui définit l'ordre des étapes.
* **Étapes communes** : méthodes concrètes écrites une seule fois dans le parent.
* **Étapes abstraites** : méthodes que chaque sous-classe doit implémenter.
* **Hook** : méthode avec un comportement **par défaut**, que la sous-classe **peut** redéfinir.
* **ConcreteClass** : sous-classe qui implémente les étapes variables.

## 🗺️ Diagramme de classe

```mermaid
classDiagram
    class AbstractClass {
        <<abstract>>
        +templateMethod() final
        -etapeCommune()
        #etapeA()*
        #etapeB()*
        #hook()
    }
    class ConcreteClass1 {
        #etapeA()
        #etapeB()
    }
    class ConcreteClass2 {
        #etapeA()
        #etapeB()
        #hook()
    }
    AbstractClass <|-- ConcreteClass1
    AbstractClass <|-- ConcreteClass2
```

## 💡 Explication

* `templateMethod()` est `final` : les sous-classes **ne peuvent pas changer l'ordre** des étapes.
* Les étapes communes sont écrites **une seule fois** dans le parent (pas de duplication).
* Les étapes qui varient sont **abstraites** : chaque sous-classe fournit les siennes.
* Le **hook** est facultatif : comportement par défaut, redéfini seulement si nécessaire.
* Ajouter une variante : créer une nouvelle sous-classe, **sans modifier le parent** → OCP.

## 🔄 Déroulement

```mermaid
sequenceDiagram
    participant C as Client
    participant T as Tea
    C->>T: prepare()
    Note over T: prepare() est défini dans Beverage
    T->>T: boilWater() (Beverage)
    T->>T: brew() (version de Tea)
    T->>T: pourInCup() (Beverage)
    T->>T: addCondiments() (version de Tea)
```

Le parent **appelle** les méthodes de l'enfant (polymorphisme).

## 💻 Exemple Java

```java
abstract class Beverage {

    // 🧱 Template method : ordre fixé, non redéfinissable
    public final void prepare() {
        boilWater();
        brew();
        pourInCup();
        if (customerWantsCondiments()) {
            addCondiments();
        }
    }

    // Étapes communes
    private void boilWater() { System.out.println("1. Boil water"); }
    private void pourInCup() { System.out.println("3. Pour in cup"); }

    // Étapes abstraites
    protected abstract void brew();
    protected abstract void addCondiments();

    // 🪝 Hook (comportement par défaut)
    protected boolean customerWantsCondiments() { return true; }
}

class Tea extends Beverage {
    @Override protected void brew()          { System.out.println("2. Steep the tea bag"); }
    @Override protected void addCondiments() { System.out.println("4. Add lemon"); }
}

class Coffee extends Beverage {
    @Override protected void brew()          { System.out.println("2. Brew the coffee"); }
    @Override protected void addCondiments() { System.out.println("4. Add sugar and milk"); }
}

class BlackCoffee extends Beverage {
    @Override protected void brew()          { System.out.println("2. Brew the coffee"); }
    @Override protected void addCondiments() { System.out.println("4. Add sugar and milk"); }
    @Override protected boolean customerWantsCondiments() { return false; }
}

public class Main {
    public static void main(String[] args) {
        new Tea().prepare();
        new Coffee().prepare();
        new BlackCoffee().prepare();
    }
}
```

## 🪝 Principe d'Hollywood

> **« Ne nous appelez pas, nous vous appellerons. »**
> Le parent appelle les méthodes de l'enfant, pas l'inverse.

## ⚖️ Template Method vs Strategy vs Factory Method

| | Template Method | Strategy | Factory Method |
|---|---|---|---|
| Mécanisme | **Héritage** | **Composition** | **Héritage** |
| Ce qui varie | Quelques **étapes** | **L'algorithme entier** | L'**objet créé** |
| Choix | À la compilation (sous-classe) | À l'exécution | Selon la sous-classe |

Factory Method est un **cas particulier** de Template Method.

## ⚠️ Limites

* Héritage rigide : une seule classe parente possible, lien permanent.
* Beaucoup de sous-classes s'il y a beaucoup de variantes.

## 📌 Résumé

| Rôle | Exemple |
|---|---|
| **AbstractClass** | `Beverage` |
| **Template method** | `prepare()` |
| **Étapes communes** | `boilWater()`, `pourInCup()` |
| **Étapes abstraites** | `brew()`, `addCondiments()` |
| **Hook** | `customerWantsCondiments()` |
| **ConcreteClass** | `Tea`, `Coffee`, `BlackCoffee` |

> **Template Method = le parent écrit le squelette de l'algorithme et fixe l'ordre. Les enfants remplissent seulement les étapes qui diffèrent.**

**Catégorie** : Comportement (behavioral)
