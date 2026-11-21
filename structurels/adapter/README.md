# 🔌 Pattern Adapter

![Catégorie](https://img.shields.io/badge/Cat%C3%A9gorie-Structure-1f6feb?style=flat-square) ![GoF](https://img.shields.io/badge/Gang%20of%20Four-informational?style=flat-square)

⬅️ Retour aux [notes Design Patterns](README.md)

## 📖 Définition

Permettre à deux classes de fonctionner ensemble, ce qui n'aurait pas été possible à cause de leurs interfaces incompatibles.

Un objet (l'adaptateur) fait le lien entre deux objets qui implémentent des interfaces incompatibles.

## 🧠 Vocabulaire

* **Client** : la classe qui utilise l'interface attendue (`ICible`).
* **Cible (Target)** : l'interface que le client sait utiliser.
* **Adapté (Adaptee)** : la classe existante, utile, mais dont l'interface est incompatible avec celle du client.
* **Adaptateur (Adapter)** : la classe qui implémente la cible et traduit les appels vers l'adapté.

Exemple : une prise européenne (`Client`) et un chargeur américain (`Adapté`) → l'adaptateur de voyage (`Adaptateur`) rend les deux compatibles.

## 🗺️ Diagramme de classe

```mermaid
classDiagram
    class Client {
        -cible: ICible
    }
    class ICible {
        <<interface>>
        +requete()
    }
    class Adaptateur {
        -adapte: Adapte
        +requete()
    }
    class Adapte {
        +requeteSpecifique()
    }
    Client --> ICible : cible
    ICible <|.. Adaptateur
    Adaptateur --> Adapte : adapte
```

## 💡 Explication

* Le `Client` dépend uniquement de l'interface `ICible` : il ne connaît ni l'adapté ni l'adaptateur.
* La classe `Adapte` possède une méthode utile, `requeteSpecifique()`, mais son interface est incompatible avec `ICible`.
* L'`Adaptateur` implémente `ICible` et contient une référence vers un objet `Adapte`.
* Quand le client appelle `requete()`, l'adaptateur **traduit** l'appel en `adapte.requeteSpecifique()`.
* On peut réutiliser une classe existante (ou une bibliothèque externe) **sans modifier son code** ni celui du client → respect du principe ouvert/fermé (OCP).

## 🔄 Déroulement

```mermaid
sequenceDiagram
    participant Client
    participant Adaptateur
    participant Adapte
    Client->>Adaptateur: requete()
    Adaptateur->>Adapte: requeteSpecifique()
    Adapte-->>Adaptateur: résultat
    Adaptateur-->>Client: résultat adapté
```

**Catégorie** : Structure (structural)
