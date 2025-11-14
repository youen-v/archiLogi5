package com.tp.biblio3.metier;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ServiceBibliothequeTest {

    @Test
    void validationISBN() {
        ServiceBibliotheque s = new ServiceBibliotheque();
        var res = s.ajouterLivre("123", "Titre", "Auteur", 2020);
        assertFalse(res.ok);
        assertTrue(res.message.contains("ISBN"));
    }

    @Test
    void validationAnnee() {
        ServiceBibliotheque s = new ServiceBibliotheque();
        var res = s.ajouterLivre("1234567890", "Titre", "Auteur", 3020);
        assertFalse(res.ok);
    }
}
