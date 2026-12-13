# 🏛️ Pattern Facade

![Catégorie](https://img.shields.io/badge/Cat%C3%A9gorie-Structure-1f6feb?style=flat-square) ![GoF](https://img.shields.io/badge/Gang%20of%20Four-informational?style=flat-square)

⬅️ Retour aux [notes Design Patterns](README.md)

## 📖 Définition

Fournir une **interface unique et simplifiée** devant un ensemble complexe de classes (sous-systèmes). Le client appelle la façade, qui connaît les sous-systèmes et l'ordre des appels.

**Use cases** : home cinéma, service de commande (stock + paiement + livraison + email), convertisseur vidéo, `JdbcTemplate` de Spring.

## 🚗 Analogie : le bouton de démarrage

Pour démarrer une voiture, on appuie sur **un bouton**. La voiture vérifie la batterie, active la pompe, le démarreur, l'allumage, le moteur. Le bouton est la **façade**. De même, le réceptionniste d'un hôtel réserve le taxi, le restaurant et le réveil à votre place.

## 🧠 Vocabulaire

* **Facade** : classe qui offre des méthodes simples et orchestre les sous-systèmes.
* **Sous-systèmes** : classes existantes, complexes, **non modifiées**.
* **Client** : appelle uniquement la façade.

## 🗺️ Diagramme de classe

```mermaid
classDiagram
    class Client
    class Facade {
        +operationSimple1()
        +operationSimple2()
    }
    class SousSystemeA
    class SousSystemeB
    class SousSystemeC
    Client --> Facade
    Facade --> SousSystemeA
    Facade --> SousSystemeB
    Facade --> SousSystemeC
```

## 💡 Explication

* Le client n'a une flèche que vers la `Facade` : il ne connaît ni les sous-systèmes ni l'ordre des appels.
* La façade **délègue** aux sous-systèmes dans le bon ordre.
* Si l'ordre change, on modifie **uniquement la façade**.
* Les sous-systèmes restent accessibles directement pour un usage avancé.

## 🔄 Déroulement

```mermaid
sequenceDiagram
    participant C as Client
    participant F as HomeCinemaFacade
    participant L as Lights
    participant S as Screen
    participant P as Projector
    participant PL as Player
    C->>F: watchMovie("Inception")
    F->>L: dim(10)
    F->>S: down()
    F->>P: on()
    F->>PL: play("Inception")
```

## 💻 Exemple Java

```java
class Lights {
    void dim(int level) { System.out.println("💡 Lights dimmed to " + level + "%"); }
    void on()           { System.out.println("💡 Lights on"); }
}
class Screen {
    void down() { System.out.println("🎞️ Screen down"); }
    void up()   { System.out.println("🎞️ Screen up"); }
}
class Projector {
    void on()                 { System.out.println("📽️ Projector on"); }
    void setInput(String src) { System.out.println("📽️ Projector input: " + src); }
    void off()                { System.out.println("📽️ Projector off"); }
}
class SoundSystem {
    void on()             { System.out.println("🔊 Sound system on"); }
    void setVolume(int v) { System.out.println("🔊 Volume: " + v); }
    void off()            { System.out.println("🔊 Sound system off"); }
}
class Player {
    void on()               { System.out.println("▶️ Player on"); }
    void play(String movie) { System.out.println("▶️ Playing: " + movie); }
    void stop()             { System.out.println("⏹️ Player stopped"); }
    void off()              { System.out.println("⏹️ Player off"); }
}

// 🏛️ Facade
class HomeCinemaFacade {
    private final Lights lights;
    private final Screen screen;
    private final Projector projector;
    private final SoundSystem sound;
    private final Player player;

    HomeCinemaFacade(Lights l, Screen s, Projector p, SoundSystem so, Player pl) {
        this.lights = l; this.screen = s; this.projector = p;
        this.sound = so; this.player = pl;
    }

    public void watchMovie(String movie) {
        lights.dim(10);
        screen.down();
        projector.on();
        projector.setInput("player");
        sound.on();
        sound.setVolume(20);
        player.on();
        player.play(movie);
    }

    public void endMovie() {
        player.stop();
        player.off();
        sound.off();
        projector.off();
        screen.up();
        lights.on();
    }
}

public class Main {
    public static void main(String[] args) {
        HomeCinemaFacade cinema = new HomeCinemaFacade(
            new Lights(), new Screen(), new Projector(),
            new SoundSystem(), new Player());

        cinema.watchMovie("Inception");   // 1 ligne au lieu de 8
        cinema.endMovie();                // 1 ligne au lieu de 6
    }
}
```

## ⚖️ Facade vs Adapter vs Proxy

| | Facade | Adapter | Proxy |
|---|---|---|---|
| But | **Simplifier** | **Rendre compatible** | **Contrôler l'accès** |
| Enveloppe | **Plusieurs** classes | **Une** classe | **Un** objet |
| Interface | **Nouvelle**, plus simple | Celle attendue par le client | **Identique** à l'objet réel |
| Analogie | Bouton de démarrage | Prise de voyage | Garde de sécurité |

## ⚠️ Limites

* **God Object** : une façade qui fait trop devient une énorme classe qui centralise tout (viole le SRP). Solution : plusieurs petites façades.
* Couche supplémentaire inutile si le sous-système est déjà simple.

## 📌 Résumé

| Rôle | Exemple |
|---|---|
| **Facade** | `HomeCinemaFacade` |
| **Sous-systèmes** | `Lights`, `Screen`, `Projector`, `SoundSystem`, `Player` |
| **Client** | `Main` |

> **Facade = une classe simple devant un système complexe. Le client dit ce qu'il veut, la façade sait comment le faire.**

**Catégorie** : Structure (structural)
