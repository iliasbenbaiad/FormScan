package com.formscan.service;

import com.formscan.model.InscriptionResult;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class OCRServiceTest {

    @Test
    void testExtraireChamps() {
        OCRService ocrService = new OCRService();

        // Chemin relatif vers l’image de test
        String cheminImage = "src/test/resources/ocr-test.png";

        InscriptionResult result = ocrService.extraireChamps(cheminImage);

        assertNotNull(result);
        System.out.println("Résultat OCR : " + result);

        // Exemple de test minimal — adapte selon l’image de test
        assertNotNull(result.getNom(), "Le nom ne doit pas être nul");
    }
}
