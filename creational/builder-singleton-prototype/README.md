# 🏗️ Patterns de création : Prototype, Builder, Singleton

![Catégorie](https://img.shields.io/badge/Cat%C3%A9gorie-Cr%C3%A9ation-2da44e?style=flat-square) ![GoF](https://img.shields.io/badge/Gang%20of%20Four-informational?style=flat-square)

⬅️ Retour aux [notes Design Patterns](README.md)

---

## 🧬 Prototype

**Définition** : créer un nouvel objet en **clonant** un objet existant, au lieu de le construire from scratch.

**Pourquoi ?** Quand la création est coûteuse ou complexe, copier est plus simple.

**⚠️ Objets composés** : si l'objet contient d'autres objets, ceux-ci doivent aussi être **clonables** (copie profonde / *deep copy*). Sinon le clone partage les mêmes références que l'original → modifier l'un modifie l'autre.

```mermaid
classDiagram
    class IPrototype {
        <<interface>>
        +cloner() IPrototype
    }
    class Voiture {
        -moteur: Moteur
        +cloner() Voiture
    }
    class Moteur {
        +cloner() Moteur
    }
    IPrototype <|.. Voiture
    IPrototype <|.. Moteur
    Voiture --> Moteur : moteur
```

`Voiture.cloner()` appelle aussi `moteur.cloner()` → copie complète.

---

## 🔨 Builder

**Définition** : construire un objet complexe **étape par étape**, en séparant la construction de la représentation finale.

**Pourquoi ?**
* Évite les constructeurs avec 10 paramètres (dont beaucoup optionnels).
* Code plus lisible : `new Pizza.Builder().taille(30).fromage().build()`
* Le même processus peut produire des objets différents.

```mermaid
classDiagram
    class Client
    class Builder {
        +setA()
        +setB()
        +build() Produit
    }
    class Produit {
        -a
        -b
    }
    Client --> Builder
    Builder ..> Produit : crée
```

---

## 🔒 Singleton

**Définition** : garantir qu'une classe n'a **qu'une seule instance**, accessible globalement.

**Use cases** : connexion à la base de données, logger, configuration de l'application, cache.

**Comment ?**
* Constructeur **privé**
* Attribut statique `instance`
* Méthode statique `getInstance()` qui crée l'instance au 1er appel, puis la renvoie toujours

```mermaid
classDiagram
    class Singleton {
        -instance: Singleton$
        -Singleton()
        +getInstance() Singleton$
    }
```

---

## 📌 Résumé

| Pattern | Idée clé |
|---|---|
| **Prototype** | Cloner (deep copy pour les objets composés) |
| **Builder** | Construire étape par étape |
| **Singleton** | Une seule instance |

**Catégorie** : Création (creational)
