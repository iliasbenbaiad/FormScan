package com.formscan.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Contrôleur de la vue d’accueil (MVC — couche « Controller »).
 *
 * Cette classe fait le pont entre la vue FXML d’accueil et la logique de navigation de l’interface.
 * Elle ne contient aucune logique métier : elle se limite à charger et afficher d’autres vues
 * (fenêtres/stages) lorsque l’utilisateur clique sur les boutons prévus.
 *
 * Responsabilités :
 * - Réagir aux actions utilisateur (clics) sur les contrôles de la vue d’accueil.
 * - Charger les ressources FXML cibles et ouvrir des fenêtres dédiées.
 * - Veiller à exécuter ces opérations sur le thread JavaFX.
 *
 * Contraintes :
 * - Les méthodes annotées {@link FXML} sont appelées automatiquement par JavaFX.
 * - Les erreurs d’E/S liées au chargement FXML sont capturées et affichées avec
 *   {@code printStackTrace()}. Dans une version de production, il est recommandé
 *   d’utiliser un système de journalisation.
 *
 * @author 58429
 * @since 1.0
 */
public class AccueilController {

    /**
     * Bouton de la vue d’accueil permettant d’accéder à l’écran d’import OCR.
     * Référence injectée automatiquement par JavaFX via l’ID défini dans le FXML.
     */
    @FXML
    private Button boutonListe;

    /**
     * Ouvre une nouvelle fenêtre permettant d’ajouter des inscriptions à la liste
     * à partir d’un import OCR.
     *
     * Cette méthode charge la ressource {@code /fxml/ImportOCR.fxml}, crée un nouveau
     * {@link Stage}, lui assigne une {@link Scene} et l’affiche.
     * Les erreurs de chargement sont capturées et affichées.
     *
     * @param event l’événement d’action émis par JavaFX (par exemple un clic sur un bouton).
     *
     * @implNote Cette méthode utilise un nouveau {@link Stage}. Selon les besoins, il est possible
     *           de réutiliser le stage existant plutôt que d’en ouvrir un nouveau.
     */
    @FXML
    void allerVersListe(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/ImportOCR.fxml"));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setTitle("Ajouter à la liste");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Ouvre une nouvelle fenêtre affichant la liste des inscrits.
     *
     * Cette méthode charge la ressource {@code /fxml/ListeInscrits.fxml}, instancie
     * un {@link Stage}, y associe une {@link Scene} et l’affiche.
     * Les erreurs de chargement FXML sont capturées et affichées.
     *
     * @implNote Comme pour {@link #allerVersListe(ActionEvent)}, la fenêtre est ouverte
     *           dans un nouveau {@link Stage}. Selon le flux utilisateur, on pourrait
     *           aussi remplacer la scène du stage existant.
     */
    @FXML
    void ouvrirListeInscrits() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/ListeInscrits.fxml"));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setTitle("Liste des inscrits");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
