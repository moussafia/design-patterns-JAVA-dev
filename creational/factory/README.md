# 🏭 Pattern Factory Method

![Catégorie](https://img.shields.io/badge/Cat%C3%A9gorie-Cr%C3%A9ation-2da44e?style=flat-square) ![GoF](https://img.shields.io/badge/Gang%20of%20Four-informational?style=flat-square)

⬅️ Retour aux [notes Design Patterns](README.md)

## 📖 Définition

Définir une **méthode abstraite de création** dans une classe parente, et laisser les **sous-classes décider** quelle classe concrète instancier.

**Use cases** : notifications (email, SMS, push), parseurs de documents, connexions selon le type de base de données.

## 🍕 Analogie : la chaîne de pizzerias

Le processus (préparer, cuire, emballer) est le même dans toutes les succursales. Chaque succursale décide seulement **quelle pizza créer**. Pour ouvrir une nouvelle succursale, on ne modifie pas le processus.

## 🧠 Vocabulaire

* **Product** : interface des objets créés (`Notification`).
* **ConcreteProduct** : implémentations (`EmailNotification`, `SmsNotification`).
* **Creator** : classe abstraite qui contient le **factory method** et le workflow.
* **ConcreteCreator** : sous-classe qui redéfinit le factory method.

## 🗺️ Diagramme de classe

```mermaid
classDiagram
    class Creator {
        <<abstract>>
        #factoryMethod()* Product
        +operation()
    }
    class ConcreteCreatorA {
        #factoryMethod() Product
    }
    class ConcreteCreatorB {
        #factoryMethod() Product
    }
    class Product {
        <<interface>>
        +action()
    }
    class ConcreteProductA
    class ConcreteProductB
    Creator <|-- ConcreteCreatorA
    Creator <|-- ConcreteCreatorB
    Product <|.. ConcreteProductA
    Product <|.. ConcreteProductB
    ConcreteCreatorA ..> ConcreteProductA : crée
    ConcreteCreatorB ..> ConcreteProductB : crée
    Creator --> Product
```

## 💡 Explication

* `Creator.operation()` contient le workflow : il appelle `factoryMethod()` sans savoir quel produit sera créé.
* Chaque `ConcreteCreator` redéfinit `factoryMethod()` et retourne **son** produit (polymorphisme).
* Pour ajouter un type : créer **un nouveau produit + un nouveau creator**, sans modifier l'existant → OCP.

## 🔄 Déroulement

```mermaid
sequenceDiagram
    participant C as Client
    participant S as EmailService
    participant N as EmailNotification
    C->>S: notifyUser("msg")
    S->>S: createNotification()
    S->>N: new EmailNotification()
    S->>N: send("msg")
```

## 💻 Exemple Java

```java
interface Notification { void send(String message); }

class EmailNotification implements Notification {
    public void send(String m) { System.out.println("📧 Email: " + m); }
}
class SmsNotification implements Notification {
    public void send(String m) { System.out.println("📱 SMS: " + m); }
}

abstract class NotificationService {
    protected abstract Notification createNotification();   // 🏭 factory method

    public void notifyUser(String message) {
        createNotification().send(message);
    }
}

class EmailService extends NotificationService {
    protected Notification createNotification() { return new EmailNotification(); }
}
class SmsService extends NotificationService {
    protected Notification createNotification() { return new SmsNotification(); }
}

public class Main {
    public static void main(String[] args) {
        new EmailService().notifyUser("Your order is ready");   // 📧
        new SmsService().notifyUser("Your order is ready");     // 📱
    }
}
```

## 📌 Résumé

| Rôle | Exemple |
|---|---|
| **Product** | `Notification` |
| **ConcreteProduct** | `EmailNotification`, `SmsNotification` |
| **Creator** | `NotificationService` |
| **ConcreteCreator** | `EmailService`, `SmsService` |

⚠️ **Limite** : une sous-classe de creator par produit.

> **Factory Method = le parent définit le workflow, l'enfant choisit quelle classe créer.**

# 🏢 Pattern Abstract Factory

![Catégorie](https://img.shields.io/badge/Cat%C3%A9gorie-Cr%C3%A9ation-2da44e?style=flat-square) ![GoF](https://img.shields.io/badge/Gang%20of%20Four-informational?style=flat-square)

⬅️ Retour aux [notes Design Patterns](README.md)

## 📖 Définition

Fournir une **interface pour créer des familles d'objets liés** (qui vont ensemble), sans préciser leurs classes concrètes.

**Use cases** : thèmes d'interface (Windows / Mac, clair / sombre), accès aux bases de données (MySQL / Postgres), jeux (médiéval / futuriste).

## 🛋️ Analogie : le magasin de meubles

On choisit un **style** (Moderne ou Classique) et le magasin fournit un ensemble assorti : chaise + table + canapé. On ne mélange jamais les styles.

## 🧠 Vocabulaire

* **AbstractFactory** : interface avec une méthode de création par produit (`GuiFactory`).
* **ConcreteFactory** : crée **une famille** complète (`WindowsFactory`, `MacFactory`).
* **AbstractProduct** : interface d'un type de produit (`Button`, `Checkbox`).
* **ConcreteProduct** : produit d'une famille (`MacButton`, `WindowsCheckbox`).
* **Client** : utilise uniquement les interfaces.

## 🗺️ Diagramme de classe

```mermaid
classDiagram
    class Client
    class AbstractFactory {
        <<interface>>
        +createProductA() ProductA
        +createProductB() ProductB
    }
    class Factory1
    class Factory2
    class ProductA {
        <<interface>>
    }
    class ProductB {
        <<interface>>
    }
    class ProductA1
    class ProductA2
    class ProductB1
    class ProductB2
    Client --> AbstractFactory
    Client --> ProductA
    Client --> ProductB
    AbstractFactory <|.. Factory1
    AbstractFactory <|.. Factory2
    ProductA <|.. ProductA1
    ProductA <|.. ProductA2
    ProductB <|.. ProductB1
    ProductB <|.. ProductB2
    Factory1 ..> ProductA1 : crée
    Factory1 ..> ProductB1 : crée
    Factory2 ..> ProductA2 : crée
    Factory2 ..> ProductB2 : crée
```

## 💡 Explication

* Chaque `ConcreteFactory` crée **toute une famille** : `Factory1` → `A1` + `B1`.
* Le client reçoit une `AbstractFactory` : il ne peut **pas mélanger** les familles.
* Changer de famille = changer **une seule ligne** (la factory passée au client).
* Ajouter une famille (ex. Linux) : nouvelle factory + nouveaux produits, rien de modifié → OCP.
* ⚠️ Ajouter un **nouveau type de produit** (ex. `TextField`) oblige à modifier l'interface et **toutes** les factories.

## 🔄 Déroulement

```mermaid
sequenceDiagram
    participant M as Main
    participant A as Application
    participant F as MacFactory
    M->>A: new Application(new MacFactory())
    A->>F: createButton()
    F-->>A: MacButton
    A->>F: createCheckbox()
    F-->>A: MacCheckbox
```

## 💻 Exemple Java

```java
interface Button   { void draw(); }
interface Checkbox { void draw(); }

class WindowsButton   implements Button   { public void draw() { System.out.println("🪟 Windows button"); } }
class WindowsCheckbox implements Checkbox { public void draw() { System.out.println("🪟 Windows checkbox"); } }
class MacButton       implements Button   { public void draw() { System.out.println("🍎 Mac button"); } }
class MacCheckbox     implements Checkbox { public void draw() { System.out.println("🍎 Mac checkbox"); } }

interface GuiFactory {
    Button createButton();
    Checkbox createCheckbox();
}

class WindowsFactory implements GuiFactory {
    public Button createButton()     { return new WindowsButton(); }
    public Checkbox createCheckbox() { return new WindowsCheckbox(); }
}
class MacFactory implements GuiFactory {
    public Button createButton()     { return new MacButton(); }
    public Checkbox createCheckbox() { return new MacCheckbox(); }
}

class Application {
    private final Button button;
    private final Checkbox checkbox;

    Application(GuiFactory factory) {
        this.button = factory.createButton();
        this.checkbox = factory.createCheckbox();
    }
    void render() { button.draw(); checkbox.draw(); }
}

public class Main {
    public static void main(String[] args) {
        new Application(new MacFactory()).render();
        // 🍎 Mac button
        // 🍎 Mac checkbox
    }
}
```

## ⚖️ Factory Method vs Abstract Factory

| | Factory Method | Abstract Factory |
|---|---|---|
| Crée | **1** produit | Une **famille** de produits |
| Mécanisme | **Héritage** | **Composition** |
| Méthodes de création | 1 | Plusieurs |

## 📌 Résumé

| Rôle | Exemple |
|---|---|
| **AbstractFactory** | `GuiFactory` |
| **ConcreteFactory** | `WindowsFactory`, `MacFactory` |
| **AbstractProduct** | `Button`, `Checkbox` |
| **ConcreteProduct** | `MacButton`, `WindowsCheckbox`... |
| **Client** | `Application` |

> **Abstract Factory = on choisit une famille une fois, et la factory fournit tous les objets assortis.**

**Catégorie** : Création (creational)

**Catégorie** : Création (creational)
