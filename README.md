# TP 11 — Explorer les comptes exposés par Spring Data REST

Sélectionner Java 17 dans IntelliJ et lancer `MsBanqueApplication` depuis le projet Maven. Utiliser `http://localhost:8082/api` pour les requêtes du TP.

## Du démarrage aux données enregistrées

La console **Run** montre que le serveur écoute sur 8082 et s’est connecté à H2.

![Démarrage de l’application et de la base en mémoire](captures/00-intellij-demarrage.png)

La console H2 permet de contrôler le jeu d’essai avant les requêtes REST. L’exemple contient trois comptes rattachés à Amal et Ali.

![Trois comptes dans la console H2](captures/00-console-h2.png)

## Lire la collection et choisir les champs

La requête paginée affiche deux comptes, du solde le plus élevé au plus faible, avec leurs identifiants. Le dépôt permet aussi d’ajouter, de modifier et de supprimer un compte.

![Première page ordonnée par solde décroissant](captures/01-pagination-tri.png)

En demandant la projection `mobile`, on conserve le type et le solde dans la représentation. La projection `solde` ne sélectionne que le montant.

![Représentation d’un compte avec la projection mobile](captures/02-projection-mobile.png)

## Suivre une relation et filtrer les comptes

Le lien `client` du compte 1 mène à Amal. Avec `clientDetails`, la réponse présente son nom et son adresse de démonstration.

![Détails du client obtenus depuis la relation du compte](captures/03-client-du-compte.png)

Le filtre `byType` reçoit `t=EPARGNE` et ramène les deux comptes du type demandé.

![Comptes correspondant au filtre Épargne](captures/04-recherche-type.png)
