package com.formscan.model;

/**
 * Modèle représentant une inscription dans l’application.
 *
 * Cette classe est un simple POJO (Plain Old Java Object) qui contient
 * les informations relatives à un inscrit.
 * Elle est utilisée comme structure de données dans toutes les couches :
 * - DAO/Repository pour la persistance en base,
 * - Services pour la logique métier,
 * - Contrôleurs JavaFX pour l’affichage et la manipulation dans l’UI.
 *
 * Attributs stockés :
 * - Identifiant unique (id)
 * - Nom et prénom
 * - Adresse e-mail
 * - Numéro de téléphone
 * - Date de naissance (chaîne au format ISO ou texte brut OCR)
 *
 * Auteur : 58429
 * @since 1.0
 */
public class InscriptionResult {

    /** Identifiant unique de l’inscrit (clé primaire en base). */
    private int id;

    /** Nom de l’inscrit. */
    private String nom;

    /** Prénom de l’inscrit. */
    private String prenom;

    /** Adresse e-mail de l’inscrit. */
    private String email;

    /** Numéro de téléphone de l’inscrit. */
    private String telephone;

    /** Date de naissance de l’inscrit (chaîne de caractères). */
    private String dateNaissance;

    /**
     * Retourne l’identifiant unique de l’inscrit.
     * @return l’id
     */
    public int getId() {
        return id;
    }

    /**
     * Définit l’identifiant unique de l’inscrit.
     * @param id identifiant à affecter
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Retourne le nom de l’inscrit.
     * @return nom
     */
    public String getNom() {
        return nom;
    }

    /**
     * Définit le nom de l’inscrit.
     * @param nom nom à affecter
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Retourne le prénom de l’inscrit.
     * @return prénom
     */
    public String getPrenom() {
        return prenom;
    }

    /**
     * Définit le prénom de l’inscrit.
     * @param prenom prénom à affecter
     */
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    /**
     * Retourne l’adresse e-mail de l’inscrit.
     * @return email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Définit l’adresse e-mail de l’inscrit.
     * @param email email à affecter
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Retourne le numéro de téléphone de l’inscrit.
     * @return téléphone
     */
    public String getTelephone() {
        return telephone;
    }

    /**
     * Définit le numéro de téléphone de l’inscrit.
     * @param telephone téléphone à affecter
     */
    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    /**
     * Retourne la date de naissance de l’inscrit (format texte).
     * @return date de naissance
     */
    public String getDateNaissance() {
        return dateNaissance;
    }

    /**
     * Définit la date de naissance de l’inscrit.
     * @param dateNaissance date de naissance à affecter
     */
    public void setDateNaissance(String dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    /**
     * Retourne une représentation textuelle de l’inscription,
     * utilisée notamment pour le debug et l’affichage.
     *
     * @return chaîne descriptive de l’inscrit
     */
    @Override
    public String toString() {
        return "Prenom : " + prenom + "\n"
                + "Nom : " + nom + "\n"
                + "Email : " + email + "\n"
                + "Téléphone : " + telephone + "\n"
                + "Date de naissance : " + dateNaissance;
    }
}
