# Analyse — 2-tiers vs 3-tiers

## 1) Où se trouve la validation ?
- **2-tiers** : dans l'interface console (saisie + règles).
- **3-tiers** : dans `ServiceBibliotheque` → réutilisable et testable.

## 2) Si on ajoute une UI web ?
- **2-tiers** : duplication de validations.
- **3-tiers** : on réutilise le `Service`.

## 3) Test de la logique
- **2-tiers** : difficile.
- **3-tiers** : tests unitaires faciles (ex: validation).

## 4) Couplages
- **2-tiers** : UI ↔ BD.
- **3-tiers** : UI ↔ Service ↔ DAO.

## 5) Avantages 3-tiers
- Séparation nette, testabilité, réutilisation, évolutivité.
