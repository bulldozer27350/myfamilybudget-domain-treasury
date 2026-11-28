# Release Notes — Silo Trésorerie (domain-treasury)

Toutes les versions publiées de ce dépôt respectent la spécification [SemVer 2.0.0](https://semver.org/lang/fr/).

---

## [0.0.2-SNAPSHOT] - 2026-11-28

### Type de release
**MINEUR** (Support des mois d'échéance `dueMonths` pour les charges périodiques - PROV-01)

### Résumé
Ajout du support des échéances réelles périodiques (`dueMonths`) sur le modèle `ChargeModel`, avec calcul dérivé du montant par échéance et persistance en base dans `CashflowChargeEntity` via Liquibase.

### Changements par composant
- **`treasury-api`** : `ChargeModel` étendu avec `dueMonths` (liste des mois 1 à 12, vide par défaut pour les charges mensuelles) et méthode dérivée `getAmountPerDueOccurrence()`. Rétro-compatibilité assurée par constructeur surchargé.
- **`treasury-core`** : Colonne `due_months` ajoutée à `CashflowChargeEntity` et migration Liquibase `prov-01-cashflow-charge-due-months` ; mapping dans `CashflowEntityMapper`.

### Rétro-compatibilité & Compatibilité binaire
Rétro-compatible : compatibilité ascendante préservée (validée par japicmp).

---

## [0.0.1] - 2026-11-07

### Type de release
**Version initiale** (mise en place et validation de la structure autonome multi-dépôts)

### Résumé
Première version stable du silo Trésorerie (`domain-treasury`), regroupant `treasury-api` et `treasury-core` avec import du BOM centralisé, cycle de build autonome et configuration de déploiement GitHub Packages.

### Changements par composant
- **`treasury-api`** : contrats, ports, interfaces de service (calcul de trésorerie) (aucun changement métier).
- **`treasury-core`** : moteur de calcul pur, et persistance JPA des revenus, charges, ponctuels, virements et variables.

### Rétro-compatibilité & Compatibilité binaire
Non applicable : version initiale, aucune version antérieure publiée.
