package com.tp.biblio2.ui;

import com.tp.biblio2.db.GestionnaireBD;
import com.tp.biblio2.model.Livre;

import java.util.List;
import java.util.Scanner;

public class InterfaceBibliotheque {

    private final GestionnaireBD gestionnaireBD = new GestionnaireBD();
    private final Scanner scanner = new Scanner(System.in);

    public void executer() {
        while (true) {
            String choix = afficherMenu();
            switch (choix) {
                case "1" -> ajouterLivreInterface();
                case "2" -> afficherTousLesLivres();
                case "3" -> rechercherLivreInterface();
                case "4" -> emprunterLivreInterface();
                case "5" -> retournerLivreInterface();
                case "6" -> {
                    System.out.println("Au revoir !");
                    return;
                }
                default -> System.out.println("Choix invalide");
            }
        }
    }

    private String afficherMenu() {
        System.out.println("=== BIBLIOTHÈQUE (2-TIERS) ===");
        System.out.println("1. Ajouter un livre");
        System.out.println("2. Afficher tous les livres");
        System.out.println("3. Rechercher un livre");
        System.out.println("4. Emprunter un livre");
        System.out.println("5. Retourner un livre");
        System.out.println("6. Quitter");
        System.out.print("> ");
        return scanner.nextLine().trim();
    }

    private void ajouterLivreInterface() {
        System.out.println("--- Ajouter un livre ---");
        System.out.print("ISBN : ");
        String isbn = scanner.nextLine().trim();
        System.out.print("Titre : ");
        String titre = scanner.nextLine().trim();
        System.out.print("Auteur : ");
        String auteur = scanner.nextLine().trim();
        System.out.print("Année : ");
        String anneeStr = scanner.nextLine().trim();

        // VALIDATION DANS L'UI (exprès pour montrer les limites 2-tiers)
        if (isbn.length() < 10) {
            System.out.println("❌ ISBN invalide (minimum 10 caractères)");
            return;
        }
        if (titre.isEmpty() || auteur.isEmpty()) {
            System.out.println("❌ Titre et auteur obligatoires");
            return;
        }
        int annee;
        try {
            annee = Integer.parseInt(anneeStr);
        } catch (NumberFormatException e) {
            System.out.println("❌ L'année doit être un nombre");
            return;
        }
        if (annee < 1000 || annee > 9999) {
            System.out.println("❌ Année invalide");
            return;
        }

        com.tp.biblio2.model.Livre livre = new com.tp.biblio2.model.Livre(isbn, titre, auteur, annee);
        boolean ok = gestionnaireBD.ajouterLivre(livre);
        System.out.println(ok ? "✓ Livre ajouté" : "❌ Erreur (ISBN dupliqué ?)");
    }

    private void afficherTousLesLivres() {
        System.out.println("--- Tous les livres ---");
        List<Livre> livres = gestionnaireBD.obtenirTousLesLivres();
        if (livres.isEmpty()) {
            System.out.println("Aucun livre.");
        } else {
            int i = 1;
            for (Livre l : livres) {
                System.out.println((i++) + ". " + l.afficherInfo());
            }
        }
    }

    private void rechercherLivreInterface() {
        System.out.print("ISBN à rechercher : ");
        String isbn = scanner.nextLine().trim();
        Livre l = gestionnaireBD.rechercherLivre(isbn);
        if (l != null) {
            System.out.println("✓ " + l.afficherInfo());
        } else {
            System.out.println("❌ Livre non trouvé");
        }
    }

    private void emprunterLivreInterface() {
        System.out.print("ISBN à emprunter : ");
        String isbn = scanner.nextLine().trim();
        boolean ok = gestionnaireBD.emprunterLivre(isbn);
        System.out.println(ok ? "✓ Emprunt ok" : "❌ Indisponible ou inexistant");
    }

    private void retournerLivreInterface() {
        System.out.print("ISBN à retourner : ");
        String isbn = scanner.nextLine().trim();
        boolean ok = gestionnaireBD.retournerLivre(isbn);
        System.out.println(ok ? "✓ Retour ok" : "❌ Erreur de retour");
    }
}
