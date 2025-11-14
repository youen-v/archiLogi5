# TP — Architecture en Couches (2-tiers et 3-tiers)

Ce dépôt contient **deux applications console** de gestion de bibliothèque :
- `bibliotheque-2tiers` : implémentation **2-tiers** (présentation + logique + validation dans l'UI) + accès BD.
- `bibliotheque-3tiers` : refactorisation **3-tiers** (Présentation / Service métier / DAO).

## Prérequis
- Java 17+
- Maven 3.9+

## Lancer l'appli 2-tiers
```bash
cd bibliotheque-2tiers
mvn -q -Dexec.mainClass="com.tp.biblio2.ui.Main" exec:java
```

## Lancer l'appli 3-tiers
```bash
cd bibliotheque-3tiers
mvn -q -Dexec.mainClass="com.tp.biblio3.presentation.Main" exec:java
```

> La base SQLite est créée automatiquement dans le répertoire courant (`bibliotheque.db`).

## Différences clés (résumé)
- **2-tiers** : la validation et la logique métier sont **dans l'interface console** → couplage fort, difficile à tester/réutiliser.
- **3-tiers** : la logique métier est **dans `ServiceBibliotheque`**, l'UI est "bête", et le **DAO** fait la persistance → testable, réutilisable, évolutive.

## Tests
- Un test d'exemple est inclus côté 3-tiers pour montrer la testabilité de la couche service.
