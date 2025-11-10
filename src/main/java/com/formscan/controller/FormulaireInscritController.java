package com.formscan.controller;

import com.formscan.model.InscriptionResult;
import com.formscan.service.InscriptionService;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Contrôleur JavaFX associé au formulaire d’inscription.
 *
 * Cette classe gère l’affichage et la saisie des informations relatives à un inscrit.
 * Elle permet à l’utilisateur d’ajouter un nouvel inscrit ou de modifier un inscrit
 * existant, en interagissant avec le service métier {@link InscriptionService}.
 *
 * Responsabilités :
 * - Initialiser le formulaire avec les données d’un inscrit (mode édition) ou vide (mode ajout).
 * - Gérer les actions des boutons "Valider" et "Annuler".
 * - Contrôler et nettoyer les données saisies par l’utilisateur (ex. date OCR).
 * - Transmettre les données au service métier pour enregistrement ou mise à jour.
 *
 * Contraintes :
 * - Ce contrôleur ne contient aucune logique métier propre : il délègue
 *   au service {@link InscriptionService}.
 * - Les champs sont injectés automatiquement via JavaFX au chargement du FXML.
 *
 * @author 58429
 * @since 1.0
 */
public class FormulaireInscritController {

    /** Champ de saisie du nom de l’inscrit. */
    @FXML private TextField champNom;

    /** Champ de saisie du prénom de l’inscrit. */
    @FXML private TextField champPrenom;

    /** Champ de saisie de l’adresse email de l’inscrit. */
    @FXML private TextField champEmail;

    /** Champ de saisie du numéro de téléphone de l’inscrit. */
    @FXML private TextField champTelephone;

    /** Sélecteur de date pour la date de naissance de l’inscrit. */
    @FXML private DatePicker champNaissance;

    /** Service métier utilisé pour enregistrer ou mettre à jour les inscriptions. */
    private final InscriptionService service = new InscriptionService();

    /** Référence à l’inscrit actuellement en cours d’édition (null si ajout). */
    private InscriptionResult inscritEnCours;

    /** Indique si le formulaire est en mode édition (true) ou en mode ajout (false). */
    private boolean modeEdition = false;

    /**
     * Initialise le formulaire avec un inscrit existant (édition) ou le laisse vide (ajout).
     *
     * @param inscrit l’inscrit à afficher dans le formulaire (peut être null).
     * @param modeEdition true si le formulaire est utilisé pour modifier un inscrit existant,
     *                    false pour un nouvel ajout.
     */
    public void initialiserAvec(InscriptionResult inscrit, boolean modeEdition) {
        this.inscritEnCours = inscrit;
        this.modeEdition = modeEdition;

        if (inscrit != null) {
            champNom.setText(inscrit.getNom());
            champPrenom.setText(inscrit.getPrenom());
            champEmail.setText(inscrit.getEmail());
            champTelephone.setText(inscrit.getTelephone());

            if (inscrit.getDateNaissance() != null && !inscrit.getDateNaissance().isEmpty()) {
                String nettoyee = nettoyerDate(inscrit.getDateNaissance());
                if (nettoyee != null) {
                    try {
                        champNaissance.setValue(LocalDate.parse(nettoyee));
                    } catch (DateTimeParseException e) {
                        System.err.println("⚠️ Date invalide dans la base : " + inscrit.getDateNaissance());
                    }
                }
            }
        }
    }

    /**
     * Action déclenchée lors du clic sur le bouton "Valider".
     *
     * Cette méthode :
     * - récupère les données du formulaire,
     * - met à jour ou crée un {@link InscriptionResult},
     * - délègue au service {@link InscriptionService} pour enregistrer en base,
     * - affiche un message de succès ou d’erreur,
     * - puis ferme la fenêtre.
     */
    @FXML
    void onValider() {
        InscriptionResult result = (inscritEnCours != null) ? inscritEnCours : new InscriptionResult();

        result.setNom(champNom.getText());
        result.setPrenom(champPrenom.getText());
        result.setEmail(champEmail.getText());
        result.setTelephone(champTelephone.getText());

        if (champNaissance.getValue() != null) {
            result.setDateNaissance(champNaissance.getValue().toString());
        } else if (inscritEnCours != null && inscritEnCours.getDateNaissance() != null) {
            String dateNettoyee = nettoyerDate(inscritEnCours.getDateNaissance());
            result.setDateNaissance(dateNettoyee != null ? dateNettoyee : "");
        }

        boolean success;
        if (modeEdition) {
            success = service.mettreAJourInscription(result);
        } else {
            success = service.enregistrerInscription(result);
        }

        if (success) {
            showInfo("Succès", "Inscription enregistrée avec succès !");
        } else {
            showError("Erreur", "L'inscription n'a pas pu être enregistrée.");
        }

        fermerFenetre();
    }

    /**
     * Action déclenchée lors du clic sur le bouton "Annuler".
     * Ferme simplement la fenêtre sans sauvegarder les modifications.
     */
    @FXML
    void onAnnuler() {
        fermerFenetre();
    }

    /**
     * Ferme la fenêtre courante du formulaire.
     */
    private void fermerFenetre() {
        Stage stage = (Stage) champNom.getScene().getWindow();
        stage.close();
    }

    /**
     * Nettoie une chaîne issue d’un OCR et tente d’extraire une date valide.
     *
     * La méthode recherche un motif JJ/MM/AAAA et renvoie une date
     * au format ISO {@code aaaa-MM-jj}.
     *
     * @param texteOCR texte brut provenant d’un OCR.
     * @return la date formatée ISO si valide, ou null si aucune date correcte n’a été trouvée.
     */
    private String nettoyerDate(String texteOCR) {
        if (texteOCR == null) return null;

        String regex = "(\\d{2}/\\d{2}/\\d{4})";
        Matcher matcher = Pattern.compile(regex).matcher(texteOCR);

        if (matcher.find()) {
            String dateTrouvee = matcher.group(1);
            try {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                LocalDate parsed = LocalDate.parse(dateTrouvee, formatter);
                return parsed.toString();
            } catch (Exception e) {
                System.err.println("⚠ Erreur conversion date : " + e.getMessage());
            }
        }

        System.err.println("⚠ Impossible d'extraire une date valide depuis : " + texteOCR);
        return null;
    }

    /**
     * Affiche une boîte de dialogue d’erreur.
     *
     * @param titre   titre de la fenêtre.
     * @param message contenu du message d’erreur.
     */
    private void showError(String titre, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    /**
     * Affiche une boîte de dialogue d’information.
     *
     * @param titre   titre de la fenêtre.
     * @param message contenu du message d’information.
     */
    private void showInfo(String titre, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
