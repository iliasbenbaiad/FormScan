package com.formscan.repository;

import com.formscan.database.DatabaseInitializer;
import com.formscan.model.InscriptionResult;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class InscritRepositoryTest {

    private static InscritRepository repository;

    @BeforeAll
    static void setup() {
        // Initialise la base avant les tests
        DatabaseInitializer.initDatabase();
        repository = new InscritRepository();
    }

    @Test
    void testInsertAndFindAll() {
        // Création
        InscriptionResult result = new InscriptionResult();
        result.setNom("Dupont");
        result.setPrenom("Jean");
        result.setEmail("jean.dupont@example.com");
        result.setTelephone("0601020304");
        result.setDateNaissance("1990-01-01");

        // Insertion
        boolean success = repository.insert(result);
        assertTrue(success, "L'insertion doit réussir");

        // Vérifie que l’inscrit est présent
        List<InscriptionResult> all = repository.findAll();
        assertTrue(all.stream().anyMatch(r -> "jean.dupont@example.com".equals(r.getEmail())),
                "L'inscrit inséré doit être retrouvé dans la base");
    }

    @Test
    void testUpdate() {
        // Récupère un inscrit existant
        List<InscriptionResult> all = repository.findAll();
        assertFalse(all.isEmpty(), "La base doit contenir au moins un inscrit pour tester update");

        InscriptionResult toUpdate = all.get(0);
        String oldNom = toUpdate.getNom();

        // Modifie son nom
        toUpdate.setNom("NomModifié");
        boolean updated = repository.update(toUpdate);

        assertTrue(updated, "La mise à jour doit réussir");

        // Recharge la liste et vérifie
        List<InscriptionResult> updatedList = repository.findAll();
        InscriptionResult updatedResult = updatedList.stream()
                .filter(r -> r.getId() == toUpdate.getId())
                .findFirst()
                .orElseThrow();

        assertEquals("NomModifié", updatedResult.getNom(), "Le nom doit être mis à jour");
        assertNotEquals(oldNom, updatedResult.getNom(), "Le nom doit être différent de l'ancien");
    }

    @Test
    void testDelete() {
        // Récupère un inscrit existant
        List<InscriptionResult> all = repository.findAll();
        assertFalse(all.isEmpty(), "La base doit contenir au moins un inscrit pour tester delete");

        InscriptionResult toDelete = all.get(0);
        int id = toDelete.getId();

        // Supprime
        boolean deleted = repository.deleteById(id);
        assertTrue(deleted, "La suppression doit réussir");

        // Vérifie que l’inscrit n’existe plus
        List<InscriptionResult> updatedList = repository.findAll();
        assertTrue(updatedList.stream().noneMatch(r -> r.getId() == id),
                "L'inscrit supprimé ne doit plus être dans la base");
    }
}
