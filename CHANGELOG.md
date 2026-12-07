# Changelog — Trésorerie

Toutes les évolutions notables de ce dépôt sont documentées dans ce fichier,
régénéré automatiquement par [git-cliff](https://git-cliff.org/) à partir des
messages de commit ([Conventional Commits](https://www.conventionalcommits.org/fr/),
voir `CONTRIBUTING.md`). Pour le résumé rédigé à la main par version
(type de release, rétro-compatibilité), voir `release-note.md`.

## [0.1.0] - 2026-12-07

### Ajouté

- Support dueMonths for periodic charge lines (PROV-01) (972325a)

- Add DUE_MONTHS field to TresorerieLineField and JpaTreasuryStore (PROV-01) (7c426d4)

- Ajouter le champ certain sur les charges periodiques (8dbfe39)


### Autres

- Factoriser le numéro de version du dépôt (1860570)

- Release 0.1.0 (b7c5612)


### Build

- Ajoute la configuration git-cliff (REL-040) (bffad6f)

- Ajoute le script de suggestion de version (REL-050) (f16c679)

- Active le rapport XML japicmp necessaire a la suggestion (REL-050) (91a94b4)


### Corrigé

- Set updatePomFile=true for proper CI-friendly POM installation in m2 (ac3eb02)

- Committer CHANGELOG.md et version-suggestion.json des leur premiere generation (efffa07)

- Accorder les droits d'ecriture au job build pour le push sur main (3049c96)


### Divers

- Met a jour version-suggestion.json (REL-050) [skip ci] (cb79e57)

- Met a jour version-suggestion.json (REL-050) [skip ci] (5e5ee46)


### Documentation

- Documente la convention Conventional Commits (REL-020) (6c283f8)

- Consolider les sections en une seule 0.1.0 (867b6af)


### Intégration continue

- Valide les messages de commit sur les pull requests (REL-020) (fdb2c84)

- Active japicmp (comparaison API binaire a la derniere version publiee, REL-030) (eeeb334)

- Genere et publie CHANGELOG.md a chaque release (REL-040) (730b5c0)

- Calcule et publie la suggestion de version a chaque merge sur main (REL-050) (ac8426c)


## [0.0.1] - 2026-11-07

### Autres

- Apply patch: 0005-silos-7-domaines-restants.patch via AutoPatcher (785afcc)

- Apply patch: myfamilybudget-domain-treasury-0001-ci-release-workflow.patch via AutoPatcher (a3ec7bd)

- Ajout d'une section sur le processus de release dans le readme (3df1373)

- Release 0.0.1 (4a7fcd7)


<!-- genere automatiquement par git-cliff, ne pas editer a la main -->
