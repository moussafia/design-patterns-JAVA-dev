# ♟️ Pattern Strategy

![Catégorie](https://img.shields.io/badge/Catégorie-Comportement-d29922?style=flat-square)
![GoF](https://img.shields.io/badge/Gang%20of%20Four-informational?style=flat-square)

> ⬅️ Retour aux [notes Design Patterns](README.md)

## 📖 Définition

> Définir une **famille d'algorithmes**, encapsuler chacun d'eux et les rendre **interchangeables**, tout en garantissant que chaque algorithme puisse évoluer *indépendamment* des clients qui l'utilisent.

---

## 🧠 Vocabulaire

- **Famille d'algorithmes** : ensemble des algorithmes qui réalisent le *même objectif*.
  > *Exemple :* `tri fusion`, `tri à bulle`, `tri rapide`.
- **Encapsuler** : placer chaque algorithme (méthode) dans une *classe séparée*.

---

## 🗺️ Diagramme de classe (exemple : le tri)

```mermaid
classDiagram
    class Client {
        -tri: ITri
    }
    class ITri {
        <<interface>>
        +trier()
    }
    class TriFusion {
        +trier()
    }
    class TriBulle {
        +trier()
    }
    class TriRapide {
        +trier()
    }
    Client --> ITri : tri
    ITri <|.. TriFusion
    ITri <|.. TriBulle
    ITri <|.. TriRapide
```

---

## 💡 Explication

- Le `Client` possède une propriété `tri` de type **`ITri`** → il dépend de l'**interface**, pas d'une implémentation précise.
- L'interface `ITri` déclare la méthode **`trier()`**.
- Les classes `TriFusion`, `TriBulle` et `TriRapide` **implémentent** `ITri` : elles forment la **famille d'algorithmes**, toutes **interchangeables**.
- On peut **ajouter un nouvel algorithme** de tri sans modifier le `Client` → respect du principe **ouvert/fermé (OCP)**.

---

**Catégorie :** Comportement (*behavioral*)
