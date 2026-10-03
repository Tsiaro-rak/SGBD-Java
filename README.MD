Un moteur de base de données relationnelle simplifié, implémenté en Java pur sans dépendances externes. Ce projet modélise les concepts fondamentaux du modèle relationnel : domaines, attributs, relations, individus (tuples) et opérations de l'algèbre relationnelle (projection, suppression des doublons).

---

## Fonctionnalités

- **Gestion des Domaines (`Domaine`)** :
  - Support des types de base : `Integer`, `Double`, `Boolean`, `Date` et `Varchar` (avec gestion de la taille maximale).
  - Gestion des domaines par énumération de valeurs prédéfinies.
- **Gestion des Attributs (`Attribut`)** :
  - Association d'un nom d'attribut à un ou plusieurs domaines de contrôle.
- **Contrôle de Type et Compatibilité (`estCompatible`)** :
  - Vérification automatique de la validité d'un enregistrement avant son insertion dans une relation.
- **Opérations Relationnelles (`Relation`)** :
  - Ajout dynamique d'attributs et d'enregistrements.
  - **Projection (`projection`)** : Sélection d'un sous-ensemble d'attributs.
  - **Suppression des doublons (`delete_doublon`)** : Élimination des enregistrements identiques après une opération relationnelle.
  - Compacité mémoire (`empiler`) : Réorganisation des tableaux après suppression d'éléments `null`.

---

## 🛠️ Structure du Projet

| Classe | Description |
| :--- | :--- |
| `Domaine` | Définit le type de données ou l'ensemble des valeurs autorisées pour un attribut. |
| `Attribut` | Représente une colonne d'une table avec son nom et son/ses domaine(s). |
| `Individu` | Représente une ligne (tuple/enregistrement) contenant des valeurs. |
| `Relation` | Représente une table de données contenant des attributs et des individus, avec les méthodes d'algèbre relationnelle. |
| `Main` | Classe d'exécution contenant un exemple de démonstration. |

---