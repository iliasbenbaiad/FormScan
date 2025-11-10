package com.formscan.service;

import com.formscan.dao.InscritDAO;
import com.formscan.model.InscriptionResult;

import java.util.List;

/**
 * Service métier chargé de la gestion de la liste des inscrits.
 *
 * Cette classe fait partie de la couche "Service" dans l’architecture MVC.
 * Elle se situe entre les contrôleurs JavaFX et la couche DAO/Repository.
 * Son rôle est de fournir des opérations de haut niveau sur les inscrits,
 * en déléguant l’accès aux données à un {@link InscritDAO}.
 *
 * Responsabilités :
 * - Récupérer la liste complète des inscrits.
 * - Supprimer un inscrit par son identifiant.
 *
 * Contraintes :
 * - Ce service ne contient aucune logique SQL : il délègue au {@link InscritDAO}.
 * - Il peut être utilisé aussi bien par une interface graphique (JavaFX)
 *   que par des tests unitaires ou d’autres couches de l’application.
 *
 * Auteur : 58429
 * @since 1.0
 */
public class ListeInscritsService {

    /** DAO utilisé pour l’accès aux données (injection par le constructeur). */
    private final InscritDAO repository;

    /**
     * Crée une instance du service en recevant une implémentation de {@link InscritDAO}.
     *
     * @param repository DAO à utiliser (ex : {@code InscritRepository}).
     */
    public ListeInscritsService(InscritDAO repository) {
        this.repository = repository;
    }

    /**
     * Retourne la liste complète des inscrits présents en base.
     *
     * @return liste d’objets {@link InscriptionResult}, éventuellement vide si aucun inscrit n’existe.
     */
    public List<InscriptionResult> listerTous() {
        return repository.findAll();
    }

    /**
     * Supprime un inscrit par son identifiant.
     *
     * @param id identifiant unique de l’inscrit à supprimer.
     * @return true si la suppression a réussi, false sinon.
     */
    public boolean supprimer(int id) {
        return repository.deleteById(id);
    }
}
