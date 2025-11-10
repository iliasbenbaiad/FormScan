package com.formscan.controller;

import com.formscan.database.Database;
import com.formscan.model.InscriptionResult;
import com.formscan.repository.InscritRepository;
import com.formscan.service.InscriptionService;
import com.formscan.service.ListeInscritsService;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

/**
 * Contrôleur JavaFX associé à la vue affichant la liste des inscrits.
 *
 * Cette classe gère l’affichage des inscriptions dans un tableau {@link TableView},
 * ainsi que les actions de modification et de suppression.
 * Elle utilise le service {@link ListeInscritsService} pour récupérer et supprimer
 * les données, et délègue l’édition au formulaire {@link FormulaireInscritController}.
 *
 * Responsabilités :
 * - Initialiser et configurer les colonnes du tableau.
 * - Afficher les données des inscrits en provenance du service.
 * - Permettre la modification d’un inscrit en ouvrant le formulaire en mode édition.
 * - Gérer la suppression avec confirmation.
 * - Rafraîchir le tableau après toute opération.
 *
 * Contraintes :
 * - Ce contrôleur n’implémente aucune logique métier : il délègue à
 *   {@link ListeInscritsService} et {@link InscriptionService}.
 * - Les actions sont liées aux boutons dans le tableau via des colonnes personnalisées.
 *
 * Auteur : 58429
 * @since 1.0
 */
public class ListeInscritsController {

    /** Tableau affichant les inscrits. */
    @FXML private TableView<InscriptionResult> tableInscrits;

    /** Colonne affichant le nom de l’inscrit. */
    @FXML private TableColumn<InscriptionResult, String> colNom;

    /** Colonne affichant le prénom de l’inscrit. */
    @FXML private TableColumn<InscriptionResult, String> colPrenom;

    /** Colonne affichant l’email de l’inscrit. */
    @FXML private TableColumn<InscriptionResult, String> colEmail;

    /** Colonne affichant le numéro de téléphone de l’inscrit. */
    @FXML private TableColumn<InscriptionResult, String> colTelephone;

    /** Colonne affichant la date de naissance de l’inscrit. */
    @FXML private TableColumn<InscriptionResult, String> colDateNaissance;

    /** Colonne contenant le bouton "Modifier". */
    @FXML private TableColumn<InscriptionResult, Void> colModifier;

    /** Colonne contenant le bouton "Supprimer". */
    @FXML private TableColumn<InscriptionResult, Void> colSupprimer;

    /** Service permettant de lister et de supprimer les inscrits. */
    private final ListeInscritsService listService = new ListeInscritsService(new InscritRepository());

    /** Service d’édition d’inscription (mise à jour). */
    private final InscriptionService editService = new InscriptionService();

    /**
     * Initialise la table des inscrits au chargement de la vue.
     * <ul>
     *   <li>Configure le binding des colonnes pour afficher les données.</li>
     *   <li>Ajoute les boutons "Modifier" et "Supprimer".</li>
     *   <li>Charge les données en provenance de la base.</li>
     * </ul>
     */
    @FXML
    public void initialize() {
        colNom.setCellValueFactory(d -> new SimpleStringProperty(nullToEmpty(d.getValue().getNom())));
        colPrenom.setCellValueFactory(d -> new SimpleStringProperty(nullToEmpty(d.getValue().getPrenom())));
        colEmail.setCellValueFactory(d -> new SimpleStringProperty(nullToEmpty(d.getValue().getEmail())));
        colTelephone.setCellValueFactory(d -> new SimpleStringProperty(nullToEmpty(d.getValue().getTelephone())));
        colDateNaissance.setCellValueFactory(d -> new SimpleStringProperty(nullToEmpty(d.getValue().getDateNaissance())));

        // Colonne "Modifier"
        colModifier.setCellFactory(col -> new TableCell<>() {
            private final Button btn = new Button("Modifier");
            {
                btn.setOnAction(e -> {
                    InscriptionResult item = getTableView().getItems().get(getIndex());
                    ouvrirFormulaireEdition(item);
                });
            }
            @Override protected void updateItem(Void v, boolean empty) {
                super.updateItem(v, empty);
                setGraphic(empty ? null : btn);
            }
        });

        // Colonne "Supprimer"
        colSupprimer.setCellFactory(col -> new TableCell<>() {
            private final Button btn = new Button("Supprimer");
            {
                btn.setOnAction(e -> {
                    InscriptionResult item = getTableView().getItems().get(getIndex());
                    if (item == null) return;
                    Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                            "Supprimer “" + item.getNom() + " " + item.getPrenom() + "” ?",
                            ButtonType.OK, ButtonType.CANCEL);
                    confirm.setHeaderText(null);
                    confirm.setTitle("Confirmer la suppression");
                    confirm.showAndWait().ifPresent(bt -> {
                        if (bt == ButtonType.OK) {
                            boolean ok = listService.supprimer(item.getId());
                            if (ok) {
                                show(Alert.AlertType.INFORMATION, "Supprimé", "L’inscrit a été supprimé.");
                                rafraichirTable(false);
                            } else {
                                show(Alert.AlertType.ERROR, "Erreur", "La suppression a échoué.");
                            }
                        }
                    });
                });
            }
            @Override protected void updateItem(Void v, boolean empty) {
                super.updateItem(v, empty);
                setGraphic(empty ? null : btn);
            }
        });

        rafraichirTable(true);
    }

    /**
     * Ouvre le formulaire d’édition pour modifier un inscrit existant.
     *
     * @param item l’inscrit sélectionné dans le tableau.
     */
    private void ouvrirFormulaireEdition(InscriptionResult item) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/FormulaireInscrit.fxml"));
            Parent root = loader.load();
            FormulaireInscritController ctrl = loader.getController();
            ctrl.initialiserAvec(item, true);

            Stage stage = new Stage();
            stage.setTitle("Modifier l’inscription");
            stage.setScene(new Scene(root));
            stage.show();

            // Rafraîchir la table après fermeture de la fenêtre d’édition
            stage.setOnHidden(ev -> rafraichirTable(false));
        } catch (IOException ex) {
            ex.printStackTrace();
            show(Alert.AlertType.ERROR, "Erreur", "Impossible d’ouvrir le formulaire d’édition.");
        }
    }

    /**
     * Recharge les données de la table des inscrits.
     *
     * @param verbose true pour afficher des informations supplémentaires en console
     *                et afficher une alerte si la liste est vide.
     */
    private void rafraichirTable(boolean verbose) {
        List<InscriptionResult> data = listService.listerTous();
        tableInscrits.setItems(FXCollections.observableArrayList(data));
        if (verbose) {
            System.out.println("📁 DB utilisée: " + Database.getJdbcUrl());
            System.out.println("📊 inscrits lus: " + data.size());
            if (data.isEmpty()) {
                show(Alert.AlertType.INFORMATION, "Liste vide",
                        "Aucun inscrit trouvé.\nDB: " + Database.getJdbcUrl());
            }
        }
    }

    /**
     * Action du bouton "Retour".
     * Ferme simplement la fenêtre courante.
     */
    @FXML
    private void onRetour() {
        Stage stage = (Stage) tableInscrits.getScene().getWindow();
        stage.close();
    }

    /**
     * Affiche une boîte de dialogue.
     *
     * @param type  type d’alerte (erreur, information, confirmation…)
     * @param title titre de la fenêtre
     * @param msg   message affiché
     */
    private void show(Alert.AlertType type, String title, String msg) {
        Alert a = new Alert(type);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }

    /**
     * Convertit une chaîne nulle en chaîne vide.
     *
     * @param s la chaîne à tester
     * @return la chaîne d’origine si non nulle, sinon ""
     */
    private String nullToEmpty(String s) {
        return s == null ? "" : s;
    }
}
