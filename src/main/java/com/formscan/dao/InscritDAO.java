package com.formscan.dao;

import com.formscan.model.InscriptionResult;
import java.util.List;

/**
 * Interface DAO définissant les opérations CRUD pour InscriptionResult.
 */
public interface InscritDAO {

    /**
     * Insérer un nouvel inscrit.
     * @param result inscrit à ajouter
     * @return true si l'insertion a réussi, false sinon
     */
    boolean insert(InscriptionResult result);

    /**
     * Mettre à jour un inscrit existant.
     * @param result inscrit à mettre à jour
     * @return true si la mise à jour a réussi, false sinon
     */
    boolean update(InscriptionResult result);

    /**
     * Supprimer un inscrit par son identifiant.
     * @param id identifiant de l'inscrit
     * @return true si la suppression a réussi, false sinon
     */
    boolean deleteById(int id);

    /**
     * Récupérer tous les inscrits.
     * @return liste de tous les inscrits
     */
    List<InscriptionResult> findAll();

    /**
     * Récupérer un inscrit par son identifiant.
     * @param id identifiant de l'inscrit
     * @return l'inscrit trouvé ou null si non trouvé
     */
    InscriptionResult findById(int id);
}
