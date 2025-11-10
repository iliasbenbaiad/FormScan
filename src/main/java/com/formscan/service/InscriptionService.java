package com.formscan.service;

import com.formscan.model.InscriptionResult;
import com.formscan.repository.InscritRepository;

import java.util.List;

public class InscriptionService {

    private final InscritRepository repository;

    // Injection par constructeur
    public InscriptionService() {
        this.repository = new InscritRepository();
    }

    /** Enregistrer un nouvel inscrit */
    public boolean enregistrerInscription(InscriptionResult result) {
        return repository.insert(result);
    }

    /** Mettre à jour un inscrit existant */
    public boolean mettreAJourInscription(InscriptionResult result) {
        return repository.update(result);
    }

    /** Supprimer un inscrit par ID */
    public boolean supprimerInscription(int id) {
        return repository.deleteById(id);
    }

    /** Récupérer tous les inscrits */
    public List<InscriptionResult> obtenirToutesInscriptions() {
        return repository.findAll();
    }
}
