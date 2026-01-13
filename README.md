# Gribouille (JavaFX)

Petit atelier de dessin JavaFX : canvas central, palette de couleurs, choix d'outil (crayon ou etoile) et epaisseur, sauvegarde/chargement de traces.

## Fonctionnalites principales
- Dessin libre au crayon ou etoile (segments tires depuis le premier point) directement sur le canvas.
- Palette rapide (8 rectangles) et ColorPicker bidirectionnel pour la couleur du trait.
- Reglage d'epaisseur 1-9 via menu ou raccourcis clavier.
- Sauvegarde/chargement d'un dessin au format texte (une figure par ligne) et effacement du canvas.
- Barre de statut : coordonnees de la souris, epaisseur courante, outil actif.
- Confirmation de fermeture, avec option de sauvegarde si le dessin est modifie.

## Demarrage rapide
1) Prerequis : JDK 11+, Maven, JavaFX 21 tire via les dependances Maven.
2) Depuis `Gribouille/` :
   - Lancer : `mvn clean javafx:run -Djavafx.mainClass=iut.gon.gribouille.App`
   - Construction du jar : `mvn clean package`
3) Si vous modifiez le `mainClass` du plugin JavaFX, utilisez `iut.gon.gribouille.App` (le POM a une casse differente par defaut).

## Raccourcis clavier
- Changer d'outil : `C` crayon, `E` etoile.
- Epaisseur : touches `1` a `9`.
- Couleurs rapides : `B` noir, `Y` jaune, `P` rose, `W` blanc, `R` rouge, `G` vert.

## Utilisation
- Cliquez-glissez sur le canvas pour dessiner avec l'outil courant.
- Choisissez une couleur via la palette ou le ColorPicker (le trait se met a jour).
- Menu Dessin : `Charger`, `Sauvegarder`, `Effacer le dessin`, `Quitter` (avec confirmation si non sauvegarde).
- Menu Outils : selectionnez epaisseur et outil (radio boutons).

## Format de fichier
Chaque ligne de sauvegarde encode une figure :
- Trace : `T <epaisseur> <couleur> <nbPoints> x1 y1 x2 y2 ...`
- Etoile : `E <epaisseur> <couleur> <nbPoints> ... <xc> <yc>` (centre a la fin)
Le champ couleur est la representation textuelle JavaFX (`Color#toString`).

## Structure du code
- `iut.gon.gribouille.App` : lanceur JavaFX, charge `CadreGribouille.fxml` et injecte le modele `Dessin`.
- Controleurs partiels : `Controller` (orchestration), `DessinController` (canvas), `CouleursController`, `MenusController`, `StatutController`.
- Modele : `Dessin`, `Figure` abstraite et sous-classes `Trace`, `Etoile`, `Point`.
- Outils : `OutilCrayon`, `OutilEtoile` deleguent les evenements souris aux figures.
- FXML : `CadreGribouille.fxml` compose `menus.fxml`, `dessin.fxml`, `couleurs.fxml`, `statut.fxml`.

## Notes
- La barre de titre affiche `*` devant le nom de fichier quand le dessin est modifie.
- Les dialogues de fermeture proposent de sauvegarder; un cancel annule la fermeture.
- Le projet cible Java 11; adaptez `maven.compiler.*` si vous passez a une version plus recente.
