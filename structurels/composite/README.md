# 🌳 Pattern Composite

![Catégorie](https://img.shields.io/badge/Cat%C3%A9gorie-Structure-1f6feb?style=flat-square) ![GoF](https://img.shields.io/badge/Gang%20of%20Four-informational?style=flat-square)

⬅️ Retour aux [notes Design Patterns](README.md)

## 📖 Définition

Organiser des objets en **structure d'arbre** (hiérarchie « partie / tout ») et permettre au client de traiter de la même façon un **objet simple** (feuille) et un **objet composé** (composite).

**Use cases** : système de fichiers (dossiers / fichiers), menus imbriqués, interface graphique (panneaux contenant des boutons), organigramme.

## 🧠 Vocabulaire

* **Component** : classe abstraite (ou interface) commune à tous les éléments de l'arbre.
* **Leaf (Feuille)** : élément simple, sans enfants.
* **Composite** : élément qui contient une liste de `Component` (feuilles ou autres composites).
* **Client** : manipule tout l'arbre via `Component`, sans distinguer feuille et composite.

## 🗺️ Diagramme de classe

```mermaid
classDiagram
    class Client
    class Component {
        <<abstract>>
        #name: String
        #level: int
        +print()*
    }
    class Leaf {
        +print()
    }
    class Composite {
        -children: Component[]
        +print()
        +addChild(c: Component)
    }
    Client --> Component
    Component <|-- Leaf
    Component <|-- Composite
    Composite o-- Component : children
```

## 💡 Explication

* `Leaf` et `Composite` héritent de `Component` : le client les utilise de la même façon (`print()`).
* `Composite` contient une liste de `Component` : un composite peut donc contenir des feuilles **et d'autres composites** → arbre à profondeur illimitée.
* Quand on appelle `print()` sur un composite, il **s'affiche puis délègue** l'appel à chacun de ses enfants (récursivité).
* Sur une feuille, `print()` affiche simplement l'élément.
* On peut ajouter de nouveaux types d'éléments sans modifier le client → respect du principe ouvert/fermé (OCP).

## 📁 Correspondance avec l'exemple (système de fichiers)

| Rôle | Classe |
|---|---|
| **Component** | `Component` |
| **Leaf** | `File` |
| **Composite** | `Folder` |
| **Client** | `Main` |

## 💻 Exemple Java

```java
// Component
public abstract class Component {
    protected String name;
    protected int level;

    public Component(String name) { this.name = name; }

    protected abstract void print();

    public String tab() {
        String tab = "";
        for (int i = 0; i < level; i++) tab += "\t";
        return tab;
    }
}

// Leaf
public class File extends Component {
    public File(String name) { super(name); }

    @Override
    protected void print() {
        System.out.println(tab() + "File name: " + name);
    }
}

// Composite
public class Folder extends Component {
    List<Component> children = new ArrayList<>();

    public Folder(String name) { super(name); }

    @Override
    protected void print() {
        System.out.println(tab() + "Folder: " + name);
        for (Component child : children) child.print();
    }

    public Component addChild(Component child) {
        child.level = level + 1;
        children.add(child);
        return child;
    }
}

// Client
public class Main {
    public static void main(String[] args) {
        Folder root = new Folder("/");
        root.addChild(new File("Main.java"));
        Folder entities = (Folder) root.addChild(new Folder("entities"));
        entities.addChild(new File("User.java"));
        Folder dao = (Folder) root.addChild(new Folder("dao"));
        dao.addChild(new File("UserDao.java"));
        root.print();
    }
}
```

**Résultat :**

```
Folder: /
	File name: Main.java
	Folder: entities
		File name: User.java
	Folder: dao
		File name: UserDao.java
```

## 🌲 Structure de l'arbre obtenu

```mermaid
flowchart TD
    R["📁 / (Folder)"] --> M["📄 Main.java (File)"]
    R --> E["📁 entities (Folder)"]
    R --> D["📁 dao (Folder)"]
    E --> U["📄 User.java (File)"]
    D --> UD["📄 UserDao.java (File)"]
```

## 📌 Résumé

* **Composite = arbre d'objets** où feuille et composite partagent la même interface.
* Le client appelle `print()` sur la racine : l'appel **descend récursivement** dans tout l'arbre.
* `Folder` = composite (contient des enfants) ; `File` = feuille (ne contient rien).

> **Composite = traiter un seul objet et un groupe d'objets de la même manière.**

**Catégorie** : Structure (structural)
