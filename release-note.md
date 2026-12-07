# Release Notes — Silo Trésorerie (domain-treasury)

Toutes les versions publiées de ce dépôt respectent la spécification [SemVer 2.0.0](https://semver.org/lang/fr/).

---

## [0.1.0-SNAPSHOT] - En cours

### Type de release
Nouvelle fonctionnalité

### Résumé
Les charges périodiques (assurance, impôts...) peuvent désormais avoir leurs propres mois
d'échéance, au lieu d'être réparties sur 12 mois, et être marquées comme « certaines » pour
pouvoir être importées automatiquement dans les opérations en cours.

### Compatibilité
Disponible dans MyFamilyBudget à partir de la version 0.2.0.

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
