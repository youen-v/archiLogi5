package com.tp.biblio3.donnees;

import java.sql.*;

public class ConnexionBD {
    private final Connection connexion;

    public ConnexionBD(String nomBD) {
        try {
            this.connexion = DriverManager.getConnection("jdbc:sqlite:" + nomBD);
            initialiser();
        } catch (SQLException e) {
            throw new RuntimeException("Impossible d'ouvrir la base SQLite", e);
        }
    }

    private void initialiser() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS livres (" +
                "isbn TEXT PRIMARY KEY," +
                "titre TEXT NOT NULL," +
                "auteur TEXT NOT NULL," +
                "annee INTEGER," +
                "disponible INTEGER DEFAULT 1" +
                ")";
        try (Statement st = connexion.createStatement()) {
            st.execute(sql);
        }
    }

    public Connection getConnexion() { return connexion; }
}
