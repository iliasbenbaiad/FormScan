package com.formscan.service;

import com.formscan.model.InscriptionResult;
import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;

import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Service de reconnaissance optique de caractères (OCR) basé sur la bibliothèque Tess4J.
 *
 * Cette classe permet d’extraire les informations d’un formulaire scanné
 * (nom, prénom, email, téléphone, date de naissance) et de les transformer
 * en un objet {@link InscriptionResult}.
 *
 * Responsabilités :
 * - Configurer et utiliser le moteur OCR Tesseract.
 * - Extraire et analyser le texte d’une image contenant un formulaire.
 * - Nettoyer et normaliser les données extraites (email, date, etc.).
 *
 * Contraintes :
 * - Le chemin vers les fichiers de données Tesseract ({@code tessdata}) doit être défini.
 * - Le langage OCR est par défaut configuré en anglais ("eng"), mais peut être changé
 *   (exemple : "fra" pour le français).
 *
 * Auteur : 58429
 * @since 1.0
 */
public class OCRService {

    /** Instance de Tesseract utilisée pour exécuter l’OCR. */
    private final Tesseract tesseract;

    /**
     * Initialise le service OCR avec les paramètres de base :
     * - chemin vers {@code tessdata} (doit être ajusté selon l’environnement),
     * - langue par défaut ("eng").
     */
    public OCRService() {
        tesseract = new Tesseract();
        tesseract.setDatapath("C:\\tessdata"); // chemin vers tessdata (à adapter si besoin)
        tesseract.setLanguage("eng"); // peut être changé en "fra" pour le français
    }

    /**
     * Extrait les informations d’inscription à partir d’une image.
     *
     * Cette méthode :
     * - lance l’OCR sur l’image,
     * - parcourt le texte reconnu ligne par ligne,
     * - recherche les mots-clés (nom, prénom, email, téléphone, date de naissance),
     * - remplit un objet {@link InscriptionResult} avec les valeurs extraites.
     *
     * @param cheminImage chemin absolu ou relatif vers l’image à analyser.
     * @return un {@link InscriptionResult} contenant les champs reconnus
     *         (les champs non trouvés restent null).
     */
    public InscriptionResult extraireChamps(String cheminImage) {
        InscriptionResult result = new InscriptionResult();

        try {
            String texte = tesseract.doOCR(new File(cheminImage));
            System.out.println("Texte OCR brut : \n" + texte);

            String[] lignes = texte.split("\n");

            for (String ligne : lignes) {
                String original = ligne.trim();
                String lower = original.toLowerCase();

                if (lower.contains("prenom")) {
                    result.setPrenom(extraireValeurFlexible(original));
                } else if (lower.contains("nom")) {
                    result.setNom(extraireValeurFlexible(original));
                } else if (lower.contains("email")) {
                    String email = extraireValeurFlexible(original);
                    // Correction automatique des erreurs OCR fréquentes
                    email = email.replace("gaail", "gmail").replace("gmaii", "gmail");
                    result.setEmail(email);
                } else if (lower.contains("téléphone") || lower.contains("telephone")) {
                    result.setTelephone(extraireValeurFlexible(original));
                } else if (lower.contains("date de naissance")) {
                    String dateStr = extraireValeurFlexible(original);
                    result.setDateNaissance(normaliserDate(dateStr));
                } else if (original.matches(".*\\d{2}/\\d{2}/\\d{4}.*")) {
                    // fallback si la date apparaît seule
                    result.setDateNaissance(normaliserDate(original));
                }
            }

        } catch (TesseractException e) {
            e.printStackTrace();
        }

        return result;
    }

    /**
     * Extrait la valeur située après le caractère ":" si présent,
     * sinon renvoie la chaîne telle quelle.
     *
     * @param ligne ligne brute issue du texte OCR.
     * @return valeur extraite (sans l’étiquette).
     */
    private String extraireValeurFlexible(String ligne) {
        if (ligne.contains(":")) {
            String[] parts = ligne.split(":", 2);
            return parts[1].trim();
        }
        return ligne.trim();
    }

    /**
     * Normalise une date vers le format standard ISO {@code yyyy-MM-dd}.
     *
     * Plusieurs formats sont acceptés en entrée :
     * - dd/MM/yyyy
     * - dd-MM-yyyy
     * - yyyy-MM-dd
     *
     * @param texte date brute issue de l’OCR.
     * @return date normalisée au format {@code yyyy-MM-dd}, ou {@code null} si la conversion échoue.
     */
    private String normaliserDate(String texte) {
        texte = texte.trim();
        DateTimeFormatter[] formats = {
                DateTimeFormatter.ofPattern("dd/MM/yyyy"),
                DateTimeFormatter.ofPattern("dd-MM-yyyy"),
                DateTimeFormatter.ofPattern("yyyy-MM-dd")
        };

        for (DateTimeFormatter fmt : formats) {
            try {
                LocalDate date = LocalDate.parse(texte, fmt);
                return date.toString(); // format ISO
            } catch (DateTimeParseException ignored) {}
        }

        System.out.println("⚠ Impossible de parser la date : " + texte);
        return null;
    }
}
