package com.tp.biblio3.metier;

import com.tp.biblio3.donnees.LivreDAO;
import com.tp.biblio3.model.Livre;

import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ServiceBibliotheque {

    private final LivreDAO livreDAO;

    public ServiceBibliotheque() {
        this.livreDAO = new LivreDAO();
    }

    // Règles métier + validation ici
    public Resultat ajouterLivre(String isbn, String titre, String auteur, int annee) {
        if (isbn == null || isbn.isBlank() || isbn.length() < 10) {
            return Resultat.echec("ISBN invalide (minimum 10 caractères)");
        }
        if (titre == null || titre.isBlank() || auteur == null || auteur.isBlank()) {
            return Resultat.echec("Titre et auteur sont obligatoires");
        }
        int anneeCourante = Year.now().getValue();
        if (annee < 1000 || annee > anneeCourante) {
            return Resultat.echec("Année invalide (entre 1000 et " + anneeCourante + ")");
        }
        if (livreDAO.trouverParISBN(isbn) != null) {
            return Resultat.echec("Ce livre existe déjà");
        }
        Livre l = new Livre(isbn, titre, auteur, annee);
        boolean ok = livreDAO.creer(l);
        return ok ? Resultat.succes("Livre ajouté avec succès") : Resultat.echec("Erreur lors de l'ajout");
    }

    public List<Livre> obtenirTousLesLivres() {
        return livreDAO.trouverTous();
    }

    public List<Livre> obtenirLivresDisponibles() {
        List<Livre> res = new ArrayList<>();
        for (Livre l : livreDAO.trouverTous()) {
            if (l.isDisponible()) res.add(l);
        }
        return res;
    }

    public Resultat rechercherLivre(String isbn) {
        Livre l = livreDAO.trouverParISBN(isbn);
        return l != null ? Resultat.succesObjet(l) : Resultat.echec("Livre non trouvé");
    }

    public Resultat emprunterLivre(String isbn) {
        Livre l = livreDAO.trouverParISBN(isbn);
        if (l == null) return Resultat.echec("Livre inexistant");
        if (!l.isDisponible()) return Resultat.echec("Livre déjà emprunté");
        boolean ok = livreDAO.mettreAJourDisponibilite(isbn, false);
        return ok ? Resultat.succes("Livre emprunté avec succès") : Resultat.echec("Erreur lors de l'emprunt");
    }

    public Resultat retournerLivre(String isbn) {
        Livre l = livreDAO.trouverParISBN(isbn);
        if (l == null) return Resultat.echec("Livre inexistant");
        if (l.isDisponible()) return Resultat.echec("Ce livre n'est pas emprunté");
        boolean ok = livreDAO.mettreAJourDisponibilite(isbn, true);
        return ok ? Resultat.succes("Livre retourné avec succès") : Resultat.echec("Erreur lors du retour");
    }

    public Statistiques obtenirStatistiques() {
        List<Livre> livres = livreDAO.trouverTous();
        int total = livres.size();
        int disponibles = 0;
        for (Livre l : livres) if (l.isDisponible()) disponibles++;
        int empruntes = total - disponibles;
        double taux = total > 0 ? (empruntes * 100.0 / total) : 0.0;
        return new Statistiques(total, disponibles, empruntes, taux);
    }

    public List<Livre> rechercherParAuteur(String auteur) {
        if (auteur == null) auteur = "";
        String q = auteur.toLowerCase(Locale.ROOT);
        List<Livre> res = new ArrayList<>();
        for (Livre l : livreDAO.trouverTous()) {
            if (l.getAuteur().toLowerCase(Locale.ROOT).contains(q)) res.add(l);
        }
        return res;
    }

    // Petits types utilitaires pour retourner messages/objets
    public static class Resultat {
        public final boolean ok;
        public final String message;
        public final Object objet;

        private Resultat(boolean ok, String message, Object objet) {
            this.ok = ok; this.message = message; this.objet = objet;
        }
        public static Resultat succes(String msg) { return new Resultat(true, msg, null); }
        public static Resultat succesObjet(Object o) { return new Resultat(true, null, o); }
        public static Resultat echec(String msg) { return new Resultat(false, msg, null); }
    }

    public record Statistiques(int total, int disponibles, int empruntes, double tauxEmprunt) {}
}
