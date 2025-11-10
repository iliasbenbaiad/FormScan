package com.formscan.repository;

import com.formscan.dao.InscritDAO;
import com.formscan.database.Database;
import com.formscan.model.InscriptionResult;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implémentation SQLite de l’interface {@link InscritDAO}.
 *
 * Cette classe joue le rôle de Repository : elle encapsule toutes les opérations CRUD
 * (Create, Read, Update, Delete) sur la table {@code inscrits}.
 * Elle délègue la gestion de la connexion à la classe {@link Database}.
 *
 * Responsabilités :
 * - Insérer un nouvel inscrit.
 * - Mettre à jour les informations d’un inscrit existant.
 * - Supprimer un inscrit par son identifiant.
 * - Récupérer tous les inscrits ou un inscrit spécifique par ID.
 *
 * Contraintes :
 * - Chaque méthode ouvre sa propre connexion via {@link Database#getConnection()}.
 *   L’appelant n’a pas à gérer la fermeture de ressources.
 * - Les erreurs SQL sont capturées et affichées dans la sortie d’erreur standard.
 *
 * Auteur : 58429
 * @since 1.0
 */
public class InscritRepository implements InscritDAO {

    /**
     * Insère un nouvel inscrit dans la base.
     *
     * @param result instance {@link InscriptionResult} contenant les données à enregistrer.
     * @return true si l’insertion a réussi, false sinon.
     */
    @Override
    public boolean insert(InscriptionResult result) {
        String sql = "INSERT INTO inscrits (nom, prenom, email, telephone, date_naissance) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, result.getNom());
            pstmt.setString(2, result.getPrenom());
            pstmt.setString(3, result.getEmail());
            pstmt.setString(4, result.getTelephone());
            pstmt.setString(5, result.getDateNaissance());

            pstmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.err.println("Erreur lors de l'insertion : " + e.getMessage());
            return false;
        }
    }

    /**
     * Met à jour les informations d’un inscrit existant.
     *
     * @param result instance {@link InscriptionResult} contenant les nouvelles données.
     *               L’ID doit être renseigné pour identifier l’inscrit à modifier.
     * @return true si au moins une ligne a été mise à jour, false sinon.
     */
    @Override
    public boolean update(InscriptionResult result) {
        String sql = "UPDATE inscrits SET nom=?, prenom=?, email=?, telephone=?, date_naissance=? WHERE id=?";

        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, result.getNom());
            pstmt.setString(2, result.getPrenom());
            pstmt.setString(3, result.getEmail());
            pstmt.setString(4, result.getTelephone());
            pstmt.setString(5, result.getDateNaissance());
            pstmt.setInt(6, result.getId());

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Erreur lors de la mise à jour : " + e.getMessage());
            return false;
        }
    }

    /**
     * Supprime un inscrit par son identifiant.
     *
     * @param id identifiant de l’inscrit à supprimer.
     * @return true si la suppression a réussi, false sinon.
     */
    @Override
    public boolean deleteById(int id) {
        String sql = "DELETE FROM inscrits WHERE id=?";

        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Erreur lors de la suppression : " + e.getMessage());
            return false;
        }
    }

    /**
     * Récupère la liste complète des inscrits.
     *
     * @return une liste de {@link InscriptionResult}.
     *         Peut être vide si aucun inscrit n’est présent.
     */
    @Override
    public List<InscriptionResult> findAll() {
        List<InscriptionResult> results = new ArrayList<>();
        String sql = "SELECT * FROM inscrits";

        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                InscriptionResult result = new InscriptionResult();
                result.setId(rs.getInt("id"));
                result.setNom(rs.getString("nom"));
                result.setPrenom(rs.getString("prenom"));
                result.setEmail(rs.getString("email"));
                result.setTelephone(rs.getString("telephone"));
                result.setDateNaissance(rs.getString("date_naissance"));
                results.add(result);
            }

        } catch (SQLException e) {
            System.err.println("Erreur lors de la récupération : " + e.getMessage());
        }

        return results;
    }

    /**
     * Recherche un inscrit par identifiant.
     *
     * @param id identifiant de l’inscrit à rechercher.
     * @return l’inscrit correspondant ou {@code null} si non trouvé.
     */
    @Override
    public InscriptionResult findById(int id) {
        String sql = "SELECT * FROM inscrits WHERE id=?";

        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    InscriptionResult result = new InscriptionResult();
                    result.setId(rs.getInt("id"));
                    result.setNom(rs.getString("nom"));
                    result.setPrenom(rs.getString("prenom"));
                    result.setEmail(rs.getString("email"));
                    result.setTelephone(rs.getString("telephone"));
                    result.setDateNaissance(rs.getString("date_naissance"));
                    return result;
                }
            }

        } catch (SQLException e) {
            System.err.println("Erreur lors de la récupération par ID : " + e.getMessage());
        }

        return null;
    }
}
