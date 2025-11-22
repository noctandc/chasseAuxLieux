# Chasse aux Lieux

**Chasse aux Lieux** est une application Android ludique et interactive de quiz géographique. Le but est de découvrir des lieux célèbres (ou non) cachés (pas forcément) et d'identifier le continent auquel ils appartiennent.

## Fonctionnalités

* **Mécanique de "Grattage" :** Utilisez l'accéléromètre de votre téléphone ! Secouez votre appareil pour "gratter" l'écran et révéler progressivement l'image cachée (gestion via `GestionnaireCapteur`).
* **Quiz Géographique :** Une fois l'image révélée, devinez le continent parmi 6 choix : Europe, Afrique, Asie, Océanie, Amérique du Nord, Amérique du Sud.
* **Ambiance Immersive :**
    * Introduction vidéo et menu animé.
    * Bande son continue ("Tinkerbell") qui persiste entre l'intro, le menu et le jeu, avec une gestion fluide des transitions et des pauses.
* **Système de Progression :**
    * Sauvegarde automatique des scores et des images trouvées (`SharedPreferences`).
    * Galerie des succès : consultez les lieux que vous avez découverts avec vos statistiques de bonnes/mauvaises réponses.

## Technologies utilisées

* **Langage :** Kotlin
* **Android SDK :**
    * `SensorManager` : Pour la détection des mouvements (secouer pour révéler).
    * `MediaPlayer` & `TextureView` : Pour la lecture vidéo et la gestion audio avancée en arrière-plan.
    * `SharedPreferences` : Pour la persistance des données (sauvegarde locale).
    * `ConstraintLayout` : Pour la gestion de l'interface utilisateur.

## Comment jouer ?

1.  Lancez l'application et profitez de l'introduction.
2.  Appuyez sur **JOUER** dans le menu principal.
3.  Une image masquée par des couches grises apparaît.
4.  **Secouez votre téléphone** pour retirer les couches et voir la photo.
5.  Cliquez sur le bouton correspondant au bon continent.
6.  Consultez votre collection dans la section **Sauvegarde** du menu.

## Structure du projet

* `MainActivity.kt` : Le cœur du jeu (logique du quiz, interaction UI).
* `GestionnaireCapteur.kt` : Gère l'accéléromètre pour la mécanique de grattage.
* `VideoActivity.kt` & `MenuActivity.kt` : Gèrent l'intro, le menu et la continuité de la musique via un `Companion Object`.
* `SauvegardeActivity.kt` : Affiche les scores et les images débloquées.
* `Question.kt` : Modèle de données pour les questions du quiz.

## Installation

1.  Cloner le projet :
    ```bash
    git clone [https://github.com/noctandc/ChasseAuxLieux.git](https://github.com/noctandc/ChasseAuxLieux.git)
    ```
2.  Ouvrir le projet avec **Android Studio**.
3.  Laisser Gradle se synchroniser.
4.  Lancer l'application sur un émulateur ou un appareil physique (l'appareil physique est recommandé pour tester l'accéléromètre).

##  Auteur

Projet développé par noctandc dans le cadre d'un projet de cours.

