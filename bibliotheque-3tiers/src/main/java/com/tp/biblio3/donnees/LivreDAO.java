package com.tp.biblio3.donnees;

import com.tp.biblio3.model.Livre;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LivreDAO {
    private final ConnexionBD connexionBD;

    public LivreDAO() {
        this.connexionBD = new ConnexionBD("bibliotheque.db");
    }

    public boolean creer(Livre livre) {
        String sql = "INSERT INTO livres(isbn, titre, auteur, annee, disponible) VALUES(?,?,?,?,?)";
        try (PreparedStatement ps = connexionBD.getConnexion().prepareStatement(sql)) {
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

    public List<Livre> trouverTous() {
        List<Livre> livres = new ArrayList<>();
        String sql = "SELECT * FROM livres";
        try (PreparedStatement ps = connexionBD.getConnexion().prepareStatement(sql);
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

    public Livre trouverParISBN(String isbn) {
        String sql = "SELECT * FROM livres WHERE isbn = ?";
        try (PreparedStatement ps = connexionBD.getConnexion().prepareStatement(sql)) {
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

    public boolean mettreAJourDisponibilite(String isbn, boolean disponible) {
        String sql = "UPDATE livres SET disponible = ? WHERE isbn = ?";
        try (PreparedStatement ps = connexionBD.getConnexion().prepareStatement(sql)) {
            ps.setInt(1, disponible ? 1 : 0);
            ps.setString(2, isbn);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    public boolean supprimer(String isbn) {
        String sql = "DELETE FROM livres WHERE isbn = ?";
        try (PreparedStatement ps = connexionBD.getConnexion().prepareStatement(sql)) {
            ps.setString(1, isbn);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }
}
