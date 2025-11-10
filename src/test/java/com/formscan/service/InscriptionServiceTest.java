package com.formscan.service;

import com.formscan.model.InscriptionResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.*;

import static org.junit.jupiter.api.Assertions.*;

public class InscriptionServiceTest {

    private InscriptionService service;

//    @BeforeEach
//    void setUp() {
//        service = new InscriptionService();
//    }

    @Test
    void testAjouterInscription() throws SQLException {
        // Créer un inscrit test
        InscriptionResult inscrit = new InscriptionResult();
        inscrit.setNom("ServiceNom");
        inscrit.setPrenom("ServicePrenom");
        inscrit.setEmail("service@example.com");
        inscrit.setTelephone("0555555555");
        inscrit.setDateNaissance("20/02/2002");

        // Appel du service
        service.enregistrerInscription(inscrit);

        // Vérification en base
        try (Connection conn = DriverManager.getConnection("jdbc:sqlite:db/formscan.db");
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM inscrits WHERE email = ?")) {

            stmt.setString(1, "service@example.com");
            ResultSet rs = stmt.executeQuery();

            assertTrue(rs.next(), "L'inscription doit exister en base");
            assertEquals("ServiceNom", rs.getString("nom"));
            assertEquals("ServicePrenom", rs.getString("prenom"));
        }
    }
}
