package com.formscan.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Classe utilitaire centralisant l’accès à la base de données SQLite.
 *
 * Cette classe fournit une URL unique vers la base locale ainsi qu’une
 * méthode pour obtenir une connexion JDBC prête à l’emploi.
 * Elle permet ainsi de centraliser la configuration de la base de données
 * et d’éviter la duplication de code dans les DAO ou services.
 *
 * Responsabilités :
 * - Définir l’URL JDBC pointant vers la base SQLite embarquée dans le projet.
 * - Fournir une méthode statique pour ouvrir une connexion SQL.
 * - Exposer l’URL utilisée (utile pour debug ou affichage).
 *
 * Contraintes :
 * - Le chemin de la base est fixe : {@code db/formscan.db}.
 * - Chaque appel à {@link #getConnection()} crée une nouvelle connexion.
 *   Il est de la responsabilité de l’appelant de fermer cette connexion
 *   une fois utilisée.
 *
 * Auteur : 58429
 * @since 1.0
 */
public class Database {

    /** Chemin absolu vers le fichier SQLite (centralisé). */
    private static final String DB_PATH = new java.io.File("db/formscan.db").getAbsolutePath();

    /** URL JDBC utilisée pour établir la connexion SQLite. */
    private static final String URL = "jdbc:sqlite:" + DB_PATH;

    /**
     * Retourne une nouvelle connexion à la base SQLite.
     *
     * @return une instance {@link Connection} connectée à la base.
     * @throws SQLException si la connexion échoue (fichier manquant, verrouillage, etc.).
     *
     * Exemple d’utilisation :
     * <pre>
     * try (Connection conn = Database.getConnection()) {
     *     // utilisation de la connexion
     * }
     * </pre>
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    /**
     * Retourne l’URL JDBC complète utilisée pour se connecter à la base.
     *
     * @return l’URL JDBC (exemple : {@code jdbc:sqlite:/chemin/vers/db/formscan.db})
     */
    public static String getJdbcUrl() {
        return URL;
    }
}
