# 🎮 Pattern Command

![Catégorie](https://img.shields.io/badge/Cat%C3%A9gorie-Comportement-d29922?style=flat-square) ![GoF](https://img.shields.io/badge/Gang%20of%20Four-informational?style=flat-square)

⬅️ Retour aux [notes Design Patterns](README.md)

## 📖 Définition

**Transformer une requête (une action) en objet.** Au lieu d'appeler directement une méthode, on encapsule l'appel (quoi faire, sur quel objet, avec quels paramètres) dans un objet `Command`.

## 🎯 Objectifs

* **Découpler** celui qui demande l'action (`Invoker`) de celui qui l'exécute (`Receiver`).
* **Stocker, passer, mettre en file d'attente** des actions comme n'importe quel objet.
* **Annuler / refaire** (undo / redo) grâce à un historique de commandes.
* **Ajouter de nouvelles commandes** sans modifier l'`Invoker` → respect du principe ouvert/fermé (OCP).

**Use cases** : boutons d'interface graphique, télécommande, undo/redo d'un éditeur, file de tâches, macros.

## 🍽️ Analogie : le restaurant

| Restaurant | Pattern Command |
|---|---|
| Client (toi) | `Client` : décide ce qu'il veut |
| Ticket de commande | `Command` : la demande transformée en objet |
| Serveur | `Invoker` : transmet le ticket sans savoir cuisiner |
| Cuisinier | `Receiver` : fait le vrai travail |

* **Sans Command** : tu cries ta demande au cuisinier → pas de trace, pas d'annulation, tu dépends de lui.
* **Avec Command** : tu passes un **ticket** (objet) au serveur → on peut le stocker, le mettre en file, l'annuler.

## 🧠 Vocabulaire

* **Command** : interface qui déclare `execute()` (et `annuler()` pour l'undo).
* **ConcreteCommand** : commande concrète. Elle garde une référence vers le `Receiver` et appelle sa méthode.
* **Receiver** : l'objet qui sait réellement faire le travail.
* **Invoker** : déclenche la commande sans connaître le `Receiver`. Peut garder un historique.
* **Client** : crée la commande concrète, lui associe son `Receiver` et la donne à l'`Invoker`.

## 🗺️ Diagramme de classe

```mermaid
classDiagram
    class Client
    class Invoker {
        -historique: Command[]
        +executer(c: Command)
        +annulerDerniere()
    }
    class Command {
        <<interface>>
        +execute()
        +annuler()
    }
    class ConcreteCommandA {
        -receiver: Receiver
        +execute()
        +annuler()
    }
    class ConcreteCommandB {
        -receiver: Receiver
        +execute()
        +annuler()
    }
    class Receiver {
        +actionA()
        +actionB()
    }
    Client ..> ConcreteCommandA : crée
    Client ..> ConcreteCommandB : crée
    Client ..> Receiver : crée
    Client --> Invoker
    Invoker --> Command : historique
    Command <|.. ConcreteCommandA
    Command <|.. ConcreteCommandB
    ConcreteCommandA --> Receiver : receiver
    ConcreteCommandB --> Receiver : receiver
```

## 💡 Explication

* L'`Invoker` dépend uniquement de l'interface `Command` : il ne connaît ni le `Receiver` ni les commandes concrètes.
* Chaque `ConcreteCommand` encapsule **un récepteur + une action** et sait aussi l'annuler.
* Le `Client` assemble le tout : `new ConcreteCommand(receiver)` puis `invoker.executer(commande)`.
* L'`Invoker` empile chaque commande exécutée dans `historique` → `annulerDerniere()` dépile et appelle `annuler()`.
* Pour ajouter une action : créer une nouvelle `ConcreteCommand`, **sans modifier l'`Invoker`**.

## 🔄 Déroulement (exécution)

```mermaid
sequenceDiagram
    participant Client
    participant Invoker
    participant Cmd as ConcreteCommand
    participant R as Receiver
    Client->>Cmd: new ConcreteCommand(receiver)
    Client->>Invoker: executer(cmd)
    Invoker->>Cmd: execute()
    Cmd->>R: actionA()
    R-->>Cmd: résultat
    Invoker->>Invoker: historique.push(cmd)
```

## ↩️ Déroulement (annulation / undo)

```mermaid
sequenceDiagram
    participant Client
    participant Invoker
    participant Cmd as ConcreteCommand
    participant R as Receiver
    Client->>Invoker: annulerDerniere()
    Invoker->>Invoker: cmd = historique.pop()
    Invoker->>Cmd: annuler()
    Cmd->>R: actionInverse()
```

## 💻 Exemple Java : télécommande et lampe

```java
import java.util.*;

// Command
interface ICommande {
    void execute();
    void annuler();
}

// Receiver
class Lampe {
    void allumer()  { System.out.println("💡 Lampe allumée"); }
    void eteindre() { System.out.println("🌑 Lampe éteinte"); }
}

// ConcreteCommands
class AllumerCommande implements ICommande {
    private final Lampe lampe;
    AllumerCommande(Lampe lampe) { this.lampe = lampe; }
    public void execute() { lampe.allumer(); }
    public void annuler() { lampe.eteindre(); }
}

class EteindreCommande implements ICommande {
    private final Lampe lampe;
    EteindreCommande(Lampe lampe) { this.lampe = lampe; }
    public void execute() { lampe.eteindre(); }
    public void annuler() { lampe.allumer(); }
}

// Invoker
class Telecommande {
    private final Deque<ICommande> historique = new ArrayDeque<>();

    void appuyer(ICommande commande) {
        commande.execute();
        historique.push(commande);
    }

    void annulerDerniere() {
        if (!historique.isEmpty()) {
            historique.pop().annuler();
        }
    }
}

// Client
public class Main {
    public static void main(String[] args) {
        Lampe lampe = new Lampe();
        Telecommande telecommande = new Telecommande();

        telecommande.appuyer(new AllumerCommande(lampe));   // 💡 Lampe allumée
        telecommande.appuyer(new EteindreCommande(lampe));  // 🌑 Lampe éteinte
        telecommande.annulerDerniere();                     // 💡 Lampe allumée (undo)
    }
}
```

## 📌 Résumé

| Rôle | Dans l'exemple |
|---|---|
| **Command** | `ICommande` |
| **ConcreteCommand** | `AllumerCommande`, `EteindreCommande` |
| **Receiver** | `Lampe` |
| **Invoker** | `Telecommande` |
| **Client** | `Main` |

> **Command = au lieu de *faire* l'action tout de suite, on l'écrit sur un « ticket » (objet), et on laisse quelqu'un d'autre l'exécuter : maintenant, plus tard, ou en sens inverse.**

**Catégorie** : Comportement (behavioral)
