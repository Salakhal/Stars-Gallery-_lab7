# 🌟 Stars Gallery Maroc - Android Lab 7

## 📖 À propos du projet
**Stars Gallery** est une application Android interactive qui permet de gérer une collection de célébrités. Pour ce laboratoire, l'application a été personnalisée pour présenter les **Lions de l'Atlas**, l'équipe nationale du Maroc.

L'objectif principal est de démontrer la maîtrise de l'architecture logicielle sous Android, notamment la gestion des données en mémoire et l'interface utilisateur dynamique.

---

## 🛠️ Spécifications Techniques

### 🏗️ Architecture (Design Patterns)
L'application repose sur deux concepts fondamentaux de la programmation orientée objet :
* **Pattern Singleton :** Garantit qu'une seule instance de `StarService` existe pour gérer les données de manière cohérente dans toute l'application.
* **Pattern DAO (Data Access Object) :** Utilisation d'une interface `IDao` pour isoler la logique de stockage (CRUD) de la logique d'affichage.

### 🚀 Fonctionnalités implémentées
* **Affichage :** Liste personnalisée avec `RatingBar` et images circulaires.
* **Recherche :** Filtrage en temps réel des joueurs par nom.
* **CRUD Complet :**
    * **Create :** Ajout de nouveaux joueurs.
    * **Read :** Consultation détaillée de la galerie.
    * **Update :** Modification des informations (Nom, Note, Image).
    * **Delete :** Suppression d'une star de la liste.

---


## 📂 Organisation du Code
* **`beans/`** : Contient la classe `Star` (Modèle de données).
* **`dao/`** : Contient l'interface `IDao<T>`.
* **`service/`** : Contient `StarService`, le moteur de l'application gérant la liste des étoiles.

---

<img width="374" height="782" alt="image" src="https://github.com/user-attachments/assets/56bc13a0-0bda-4b78-a22c-bd5c1b53b474" />




https://github.com/user-attachments/assets/1c091331-a784-405f-8530-194e9d444be4



---
