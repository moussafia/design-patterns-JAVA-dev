# 👁️ Pattern Observer (Observateur)

[![Catégorie](https://img.shields.io/badge/Cat%C3%A9gorie-Comportement-d29922?style=flat-square)](#) [![GoF](https://img.shields.io/badge/Gang%20of%20Four-informational?style=flat-square)](#)

⬅️ Retour aux [notes Design Patterns](https://claude.ai/chat/README.md)

## 📖 Définition

Définir une relation un-à-plusieurs entre objets, de sorte que lorsqu'un objet (le **Sujet**) change d'état, tous les objets qui en dépendent (les **Observateurs**) soient notifiés et mis à jour automatiquement.

## 🧠 Vocabulaire

* **Sujet (Subject / Observable)** : l'objet observé. Il gère la liste des abonnés et les prévient quand il change.
* **Observateur (Observer)** : l'objet qui veut être prévenu. Il réagit via une méthode `update()`.
* **S'abonner (subscribe)** : ajouter un observateur à la liste. Action silencieuse → l'observateur est juste enregistré.
* **Notifier (notify)** : parcourir la liste et appeler `update()` sur chaque observateur. C'est le vrai déclencheur.

## 🗺️ Diagramme de classe (exemple : la station météo)

```mermaid
classDiagram
    class Sujet {
        -observateurs: List~IObservateur~
        +subscribe(o)
        +unsubscribe(o)
        +notifier()
    }
    class IObservateur {
        <<interface>>
        +update(donnee)
    }
    class Ecran {
        +update(donnee)
    }
    class AlerteEmail {
        +update(donnee)
    }
    Sujet --> IObservateur : notifie
    IObservateur <|.. Ecran
    IObservateur <|.. AlerteEmail
```

## 💡 Explication

* Le `Sujet` garde une liste d'`IObservateur` → il dépend de l'interface, pas des classes concrètes.
* L'interface `IObservateur` déclare la méthode `update()`.
* `Ecran` et `AlerteEmail` implémentent `IObservateur` : ce sont les abonnés, chacun réagit à sa façon (afficher, envoyer un mail…).
* On peut ajouter un nouvel observateur **sans modifier le Sujet** → respect du principe ouvert/fermé (OCP) et couplage faible.

## 🔄 Push vs Pull

La différence = **qui transporte la donnée ?**

| Technique | Fonctionnement | Avantage / Inconvénient |
|-----------|----------------|-------------------------|
| **Push** | Le Sujet pousse la donnée : `update(temperature)` | ✅ Simple ❌ Le Sujet envoie à tous la même chose, parfois trop ou trop peu |
| **Pull** | Le Sujet dit juste « j'ai changé » : `update(sujet)`, puis l'observateur va chercher ce qu'il veut : `sujet.getTemperature()` | ✅ Chacun prend ce dont il a besoin ❌ Un peu plus de code |

### 📊 Diagramme de séquence

**Technique Push**

```mermaid
sequenceDiagram
    participant S as Sujet
    participant O as Observateur
    S->>O: update(25°C)
    Note right of O: affiche 25°C
```

**Technique Pull**

```mermaid
sequenceDiagram
    participant S as Sujet
    participant O as Observateur
    S->>O: update(this)
    O->>S: getTemperature()
    S-->>O: 25°C
    Note right of O: affiche 25°C
```

## 🧪 Exemple simple (Java — Push)

```java
interface IObservateur {
    void update(float temperature);
}

class Station {
    private List<IObservateur> observateurs = new ArrayList<>();
    private float temperature;

    public void subscribe(IObservateur o)   { observateurs.add(o); }
    public void unsubscribe(IObservateur o) { observateurs.remove(o); }

    public void setTemperature(float t) {
        this.temperature = t;
        notifier();                      // le vrai événement
    }

    private void notifier() {
        for (IObservateur o : observateurs)
            o.update(temperature);       // PUSH
    }
}

class Ecran implements IObservateur {
    public void update(float temperature) {
        System.out.println("Écran : il fait " + temperature + "°C");
    }
}

// Utilisation
Station station = new Station();
station.subscribe(new Ecran());
station.setTemperature(25);   // → Écran : il fait 25.0°C
```

**Catégorie : Comportement (behavioral)**
