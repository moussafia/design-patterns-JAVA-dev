# 🛡️ Pattern Proxy

![Catégorie](https://img.shields.io/badge/Cat%C3%A9gorie-Structure-1f6feb?style=flat-square) ![GoF](https://img.shields.io/badge/Gang%20of%20Four-informational?style=flat-square)

⬅️ Retour aux [notes Design Patterns](README.md)

## 📖 Définition

Fournir un **substitut** (intermédiaire) d'un objet pour **contrôler l'accès** à celui-ci. Le proxy a la **même interface** que l'objet réel : le client ne voit pas la différence.

**Use cases** : sécurité, cache, logging, chargement paresseux (*lazy loading*), accès distant.

## 🗺️ Diagramme de classe (proxy simple)

```mermaid
classDiagram
    class Client {
        -service: IService
    }
    class IService {
        <<interface>>
        +operation()
    }
    class ServiceImpl {
        +operation()
    }
    class Proxy {
        -service: IService
        +operation()
    }
    Client --> IService : service
    IService <|.. ServiceImpl
    IService <|.. Proxy
    Proxy --> IService : service
```

## 💡 Explication

* `Proxy` et `ServiceImpl` implémentent la même interface `IService`.
* `Proxy` garde une référence vers l'objet réel et lui **délègue** l'appel, en ajoutant un comportement avant/après (vérification, cache, log…).
* Le `Client` ne connaît que `IService`.

## 🔀 Proxy simple vs Proxy composé

### Proxy simple

Un seul proxy devant le service :

```java
context.setService(new SecurityProxy(new ServiceImpl()));
```

```mermaid
flowchart LR
    C[Client] --> P[SecurityProxy] --> S[ServiceImpl]
```

### Proxy composé (chaîne de proxies)

Plusieurs proxies **empilés**, chacun avec une seule responsabilité :

```java
context.setService(
    new SecurityProxy(
        new LoggingProxy(
            new CacheProxy(
                new ServiceImpl()))));
```

```mermaid
flowchart LR
    C[Client] --> A[SecurityProxy] --> B[LoggingProxy] --> D[CacheProxy] --> S[ServiceImpl]
```

* Chaque proxy reçoit un `IService` dans son constructeur (le suivant dans la chaîne).
* L'appel traverse la chaîne : **Security → Logging → Cache → Service**.
* Le retour remonte dans l'ordre inverse.
* **L'ordre compte** : ici on vérifie la sécurité d'abord, on logue ensuite, et le cache évite d'appeler le service réel.

## 📌 Résumé

| | Proxy simple | Proxy composé |
|---|---|---|
| Nombre de proxies | 1 | Plusieurs, empilés |
| Responsabilités | Une seule | Une par proxy (SRP) |
| Flexibilité | Limitée | Combinaisons à volonté, sans modifier `ServiceImpl` |

**Catégorie** : Structure (structural)
