package com.formscan.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

/**
 * Classe utilitaire responsable de l’initialisation de la base de données SQLite.
 *
 * Cette classe vérifie l’existence de la table des inscrits et la crée si nécessaire.
 * Elle est conçue pour être appelée une fois au démarrage de l’application afin
 * de garantir que la structure minimale de la base est en place.
 *
 * Responsabilités :
 * - Créer la table {@code inscrits} si elle n’existe pas encore.
 * - Centraliser la logique d’initialisation de la base de données.
 *
 * Contraintes :
 * - Le chemin de la base est fixe : {@code db/formscan.db}.
 * - Cette classe utilise une connexion temporaire pour exécuter la commande SQL,
 *   qui est fermée automatiquement grâce au bloc try-with-resources.
 *
 * Auteur : 58429
 * @since 1.0
 */
public class DatabaseInitializer {

    /** Chemin relatif vers le fichier de la base SQLite. */
    private static final String DB_PATH = "db/formscan.db";

    /**
     * Initialise la base de données en créant la table {@code inscrits} si elle n’existe pas.
     *
     * La table comporte les colonnes suivantes :
     * <ul>
     *   <li><b>id</b> : identifiant unique (clé primaire, auto-incrémentée)</li>
     *   <li><b>nom</b> : nom de l’inscrit</li>
     *   <li><b>prenom</b> : prénom de l’inscrit</li>
     *   <li><b>email</b> : adresse e-mail</li>
     *   <li><b>telephone</b> : numéro de téléphone</li>
     *   <li><b>date_naissance</b> : date de naissance au format texte</li>
     * </ul>
     *
     * Exemple d’utilisation :
     * <pre>
     * public static void main(String[] args) {
     *     DatabaseInitializer.initDatabase();
     * }
     * </pre>
     */
    public static void initDatabase() {
        try (Connection conn = DriverManager.getConnection("jdbc:sqlite:" + DB_PATH);
             Statement stmt = conn.createStatement()) {

            String sql = "CREATE TABLE IF NOT EXISTS inscrits (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "nom TEXT," +
                    "prenom TEXT," +
                    "email TEXT," +
                    "telephone TEXT," +
                    "date_naissance TEXT" +
                    ");";

            stmt.execute(sql);
            System.out.println("Base de données initialisée (fichier : " + DB_PATH + ")");

        } catch (Exception e) {
            System.err.println("Erreur lors de l'initialisation de la base de données :");
            e.printStackTrace();
        }
    }
}
