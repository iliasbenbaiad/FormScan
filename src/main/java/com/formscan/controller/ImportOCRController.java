package com.formscan.controller;

import com.formscan.model.InscriptionResult;
import com.formscan.service.OCRService;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;

/**
 * Contrôleur JavaFX associé à la vue d’import OCR.
 *
 * Cette classe permet à l’utilisateur de charger une image, d’en extraire les informations
 * grâce au service {@link OCRService}, puis de transférer les données reconnues vers
 * le formulaire d’inscription.
 *
 * Responsabilités :
 * - Ouvrir une boîte de dialogue pour sélectionner une image.
 * - Exécuter l’OCR sur l’image sélectionnée et afficher le résultat brut.
 * - Transmettre les données extraites au formulaire {@link FormulaireInscritController}.
 *
 * Contraintes :
 * - La reconnaissance OCR est déléguée au service {@link OCRService}.
 * - Le contrôleur ne gère que la navigation et l’affichage.
 *
 * Auteur : 58429
 * @since 1.0
 */
public class ImportOCRController {

    /** Zone de texte affichant le résultat brut de l’OCR (lecture seule pour l’utilisateur). */
    @FXML
    private TextArea zoneTexte;

    /** Service de reconnaissance optique des caractères (OCR). */
    private final OCRService ocrService = new OCRService();

    /** Résultat OCR actuellement en mémoire, prêt à être transmis au formulaire. */
    private InscriptionResult result;

    /**
     * Action déclenchée par le bouton "Charger une image".
     *
     * Cette méthode ouvre une boîte de dialogue pour choisir un fichier image,
     * lance le service OCR pour extraire les informations, et affiche les
     * données reconnues (nom, prénom, email, téléphone, date de naissance)
     * dans la zone de texte.
     */
    @FXML
    void onChargerImage() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Choisir une image");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Images", "*.png", "*.jpg", "*.jpeg")
        );

        File file = fileChooser.showOpenDialog(null);
        if (file != null) {
            result = ocrService.extraireChamps(file.getAbsolutePath());

            zoneTexte.setText(
                    "Nom : " + result.getNom() + "\n" +
                            "Prénom : " + result.getPrenom() + "\n" +
                            "Email : " + result.getEmail() + "\n" +
                            "Téléphone : " + result.getTelephone() + "\n" +
                            "Date de naissance : " + result.getDateNaissance()
            );
        }
    }

    /**
     * Action déclenchée par le bouton "Continuer".
     *
     * Cette méthode :
     * - charge la vue du formulaire d’inscription,
     * - transmet le résultat OCR au contrôleur {@link FormulaireInscritController},
     * - ouvre une nouvelle fenêtre pour l’édition ou l’ajout de l’inscrit,
     * - ferme la fenêtre d’import OCR.
     */
    @FXML
    void onContinuer() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/FormulaireInscrit.fxml"));
            Parent root = loader.load();

            FormulaireInscritController controller = loader.getController();
            controller.initialiserAvec(result, false); // false = mode ajout

            Stage stage = new Stage();
            stage.setTitle("Formulaire d’inscription");
            stage.setScene(new Scene(root));
            stage.show();

            Stage currentStage = (Stage) zoneTexte.getScene().getWindow();
            currentStage.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
