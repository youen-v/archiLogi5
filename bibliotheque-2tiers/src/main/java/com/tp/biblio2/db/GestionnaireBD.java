package com.tp.biblio2.db;

import com.tp.biblio2.model.Livre;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GestionnaireBD {

    private final Connection connexion;

    public GestionnaireBD() {
        try {
            connexion = DriverManager.getConnection("jdbc:sqlite:bibliotheque.db");
            initialiserTables();
        } catch (SQLException e) {
            throw new RuntimeException("Impossible d'ouvrir la base SQLite", e);
        }
    }

    private void initialiserTables() throws SQLException {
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

    public boolean ajouterLivre(Livre livre) {
        String sql = "INSERT INTO livres(isbn, titre, auteur, annee, disponible) VALUES(?,?,?,?,?)";
        try (PreparedStatement ps = connexion.prepareStatement(sql)) {
            ps.setString(1, livre.getIsbn());
            ps.setString(2, livre.getTitre());
            ps.setString(3, livre.getAuteur());
            ps.setInt(4, livre.getAnnee());
            ps.setInt(5, livre.isDisponible() ? 1 : 0);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            return false;
        }
    }

    public List<Livre> obtenirTousLesLivres() {
        List<Livre> livres = new ArrayList<>();
        String sql = "SELECT * FROM livres";
        try (PreparedStatement ps = connexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Livre l = new Livre(
                        rs.getString("isbn"),
                        rs.getString("titre"),
                        rs.getString("auteur"),
                        rs.getInt("annee")
                );
                l.setDisponible(rs.getInt("disponible") == 1);
                livres.add(l);
            }
        } catch (SQLException e) {
            // ignore
        }
        return livres;
    }

    public Livre rechercherLivre(String isbn) {
        String sql = "SELECT * FROM livres WHERE isbn = ?";
        try (PreparedStatement ps = connexion.prepareStatement(sql)) {
            ps.setString(1, isbn);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Livre l = new Livre(
                            rs.getString("isbn"),
                            rs.getString("titre"),
                            rs.getString("auteur"),
                            rs.getInt("annee")
                    );
                    l.setDisponible(rs.getInt("disponible") == 1);
                    return l;
                }
            }
        } catch (SQLException e) {
            // ignore
        }
        return null;
    }

    public boolean emprunterLivre(String isbn) {
        String sql = "UPDATE livres SET disponible = 0 WHERE isbn = ? AND disponible = 1";
        try (PreparedStatement ps = connexion.prepareStatement(sql)) {
            ps.setString(1, isbn);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    public boolean retournerLivre(String isbn) {
        String sql = "UPDATE livres SET disponible = 1 WHERE isbn = ?";
        try (PreparedStatement ps = connexion.prepareStatement(sql)) {
            ps.setString(1, isbn);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }
}
