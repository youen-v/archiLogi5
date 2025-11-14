package com.tp.biblio3.presentation;

import com.tp.biblio3.metier.ServiceBibliotheque;
import com.tp.biblio3.model.Livre;

import java.util.List;
import java.util.Scanner;

public class InterfaceConsole {

    private final ServiceBibliotheque service = new ServiceBibliotheque();
    private final Scanner scanner = new Scanner(System.in);

    public void executer() {
        while (true) {
            String choix = afficherMenu();
            switch (choix) {
                case "1" -> ajouterLivre();
                case "2" -> afficherTous();
                case "3" -> afficherDisponibles();
                case "4" -> rechercher();
                case "5" -> emprunter();
                case "6" -> retourner();
                case "7" -> statistiques();
                case "8" -> rechercherParAuteur();
                case "9" -> { System.out.println("Au revoir !"); return; }
                default -> System.out.println("Choix invalide");
            }
        }
    }

    private String afficherMenu() {
        System.out.println("========================================");
        System.out.println("  BIBLIOTHÈQUE (3-TIERS)");
        System.out.println("========================================");
        System.out.println("1. Ajouter un livre");
        System.out.println("2. Afficher tous les livres");
        System.out.println("3. Afficher livres disponibles");
        System.out.println("4. Rechercher un livre (ISBN)");
        System.out.println("5. Emprunter un livre");
        System.out.println("6. Retourner un livre");
        System.out.println("7. Statistiques");
        System.out.println("8. Rechercher par auteur");
        System.out.println("9. Quitter");
        System.out.print("> ");
        return scanner.nextLine().trim();
    }

    private void ajouterLivre() {
        System.out.println("--- AJOUTER UN LIVRE ---");
        System.out.print("ISBN : ");
        String isbn = scanner.nextLine().trim();
        System.out.print("Titre : ");
        String titre = scanner.nextLine().trim();
        System.out.print("Auteur : ");
        String auteur = scanner.nextLine().trim();
        System.out.print("Année de publication : ");
        String anneeStr = scanner.nextLine().trim();
        int annee;
        try { annee = Integer.parseInt(anneeStr); }
        catch (NumberFormatException e) { System.out.println("❌ L'année doit être un nombre"); return; }

        var res = service.ajouterLivre(isbn, titre, auteur, annee);
        if (res.ok) System.out.println("✓ " + res.message);
        else System.out.println("❌ " + res.message);
    }

    private void afficherTous() {
        System.out.println("--- TOUS LES LIVRES ---");
        List<Livre> livres = service.obtenirTousLesLivres();
        if (livres.isEmpty()) System.out.println("La bibliothèque est vide.");
        int i = 1;
        for (Livre l : livres) System.out.println((i++) + ". " + l.afficherInfo());
    }

    private void afficherDisponibles() {
        System.out.println("--- LIVRES DISPONIBLES ---");
        List<Livre> livres = service.obtenirLivresDisponibles();
        if (livres.isEmpty()) System.out.println("Aucun livre disponible.");
        int i = 1;
        for (Livre l : livres) System.out.println((i++) + ". " + l.afficherInfo());
    }

    private void rechercher() {
        System.out.print("ISBN : ");
        String isbn = scanner.nextLine().trim();
        var res = service.rechercherLivre(isbn);
        if (res.ok) System.out.println("✓ " + ((Livre)res.objet).afficherInfo());
        else System.out.println("❌ " + res.message);
    }

    private void emprunter() {
        System.out.print("ISBN : ");
        String isbn = scanner.nextLine().trim();
        var res = service.emprunterLivre(isbn);
        System.out.println(res.ok ? "✓ " + res.message : "❌ " + res.message);
    }

    private void retourner() {
        System.out.print("ISBN : ");
        String isbn = scanner.nextLine().trim();
        var res = service.retournerLivre(isbn);
        System.out.println(res.ok ? "✓ " + res.message : "❌ " + res.message);
    }

    private void statistiques() {
        var s = service.obtenirStatistiques();
        System.out.printf("Total: %d | Disponibles: %d | Empruntés: %d | Taux emprunt: %.2f%%%n",
                s.total(), s.disponibles(), s.empruntes(), s.tauxEmprunt());
    }

    private void rechercherParAuteur() {
        System.out.print("Auteur (partiel accepté) : ");
        String auteur = scanner.nextLine().trim();
        List<Livre> livres = service.rechercherParAuteur(auteur);
        if (livres.isEmpty()) System.out.println("Aucun résultat.");
        int i = 1;
        for (Livre l : livres) System.out.println((i++) + ". " + l.afficherInfo());
    }
}
