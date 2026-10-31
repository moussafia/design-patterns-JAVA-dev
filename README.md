# 🧩 Design Patterns

> Notes de cours — Programmation Orientée Objet (POO) & Patrons de conception

![OOP](https://img.shields.io/badge/OOP-58a6ff?style=flat-square)
![Gang of Four](https://img.shields.io/badge/Gang%20of%20Four-d29922?style=flat-square)
![UML](https://img.shields.io/badge/UML-3fb950?style=flat-square)

## 📑 Sommaire

- [1. Concepts fondamentaux OOP](#1-concepts-fondamentaux-oop)
- [2. Pourquoi l'orienté objet ?](#2-pourquoi-lorienté-objet-)
- [3. Réutilisation des classes](#3-réutilisation-des-classes)
- [4. Catégories de Design Patterns](#4-catégories-de-design-patterns)
- [5. Héritage](#5-héritage)
- [6. Composition](#6-composition)
- [7. Interface vs Héritage](#7-interface-vs-héritage)
- 👉 [**Pattern Strategy** (fichier séparé)](STRATEGY.md)

---

## 1. Concepts fondamentaux OOP

`Classe` · `Objet` · `Encapsulation` · `Héritage` · `Polymorphisme`

---

## 2. Pourquoi l'orienté objet ?

### 1 · Faciliter la réutilisation du code
- Instancier les classes existantes (**composition**)
- **Héritage** (classes dérivées)
- Utiliser les membres **statiques** d'une classe
- Réutilisation des **frameworks**

### 2 · Créer des applications faciles à maintenir
> **Principe Ouvert/Fermé (OCP)** : une application doit être *fermée à la modification* et *ouverte à l'extension*.

### 3 · Créer des applications sécurisées
### 4 · Créer des applications distribuées

### 5 · Séparer les différents aspects d'une application
| Aspect | Rôle |
|--------|------|
| **Métier** | Logique et règles de gestion |
| **Présentation** | Web, mobile, desktop… |
| **Technique** | ORM, Sécurité, Persistance… |

---

## 3. Réutilisation des classes

| Portée | Mécanisme |
|--------|-----------|
| Portée **classe** | Héritage |
| Portée **objet / instance** | Instanciation (composition) |

---

## 4. Catégories de Design Patterns

Les patrons du **Gang of Four (GoF)** se répartissent en **3 catégories** :

| Catégorie | Objet | Diagramme associé |
|-----------|-------|-------------------|
| **Création** | Instanciation des objets | — |
| **Structure** | Organisation des classes | Diagramme de classe |
| **Comportement** | Interactions & états | Diagramme de transition |

**Deux niveaux de patterns :**
- Patterns **GoF** → patterns *techniques*
- `IoC` · `MVC` · `CQRS` · `Event Sourcing` → patterns *d'architecture*

---

## 5. Héritage

L'héritage répond aux questions :
- « **est un…** »
- « **est une sorte de…** »

> *Exemple :* un `CompteEpargne` **est un** `Compte`.

```mermaid
classDiagram
    class Compte {
        #solde
        #numero
        +verser()
    }
    class CompteEpargne {
        #tauxInteret
        #plafond
        +calculerInteret()
    }
    Compte <|-- CompteEpargne
```

> ⚠️ L'héritage crée un **couplage fort** entre la classe mère et la classe fille.

---

## 6. Composition

La composition répond aux questions :
- « **a un…** »
- « **a plusieurs…** »

> *Exemple :* un `Etudiant` est inscrit à **plusieurs** `Modules`.

```mermaid
classDiagram
    class Etudiant
    class Module
    Etudiant "1" *-- "*" Module : inscrit
```

---

## 7. Interface vs Héritage

> ✅ Une **interface** est souvent préférable à `extends` : on peut **implémenter plusieurs interfaces**, alors qu'on ne peut **pas hériter de plusieurs classes** (pas d'héritage multiple).

| | Héritage (`extends`) | Interface (`implements`) |
|--|----------------------|--------------------------|
| **Multiplicité** | Une seule classe mère | Plusieurs interfaces |
| **Couplage** | Fort | Faible |
| **Relation** | « est un » | « se comporte comme » |

---

➡️ Voir aussi : [**Pattern Strategy**](STRATEGY.md)
