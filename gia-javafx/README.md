# GIA — Gestion des Incidents Aéroportuaires (JavaFX + Hibernate + MySQL)

## Prérequis
- Java 17, Maven, MySQL 8 démarré.
- Dans `src/main/resources/META-INF/persistence.xml`, remplacez `VOTRE_MOT_DE_PASSE_ROOT`
  par le mot de passe de votre utilisateur MySQL `root`. La base `gia` est créée automatiquement.

## Lancement
Depuis le dossier contenant `pom.xml` :
```
mvn clean javafx:run
```

## Comptes prédéfinis (recréés automatiquement s'ils manquent — mot de passe 1234)
- Superviseur : super@gia.ma / 1234
- Personnel   : perso@gia.ma / 1234
- Équipe Piste: equipe@gia.ma / 1234

## Nouveautés de cette version
- Déclaration avec un champ **Titre** distinct de la **Description**.
- Côté Personnel, l'avancement s'affiche **en toutes lettres** (ex. « Étape 3/5 — Intervention en cours »),
  à la place de la barre de progression.
- Correction de la connexion : les comptes prédéfinis (dont le superviseur) sont (re)créés
  au démarrage s'ils n'existent pas, même sur une base déjà présente.
