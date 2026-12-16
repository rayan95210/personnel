package testsUnitaires;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import personnel.DatesIncoherentes;
import personnel.Employe;
import personnel.GestionPersonnel;
import personnel.Ligue;
import personnel.SauvegardeImpossible;

public class testEmployeDates
{
	GestionPersonnel gestionPersonnel = GestionPersonnel.getGestionPersonnel();

	@Test
	void testGettersEtSettersEmploye() throws SauvegardeImpossible
	{
		Ligue ligue = gestionPersonnel.addLigue("Ligue Sport");
		Employe employe = ligue.addEmploye("Dupont", "Jean", "jean.dupont@gmail.com", "pass123");
		
		
		assertEquals("Dupont", employe.getNom());
		assertEquals("Jean", employe.getPrenom());
		assertEquals("jean.dupont@gmail.com", employe.getMail());
		assertEquals(ligue, employe.getLigue());
		
		
		employe.setNom("Martin");
		employe.setPrenom("Sophie");
		employe.setMail("sophie.martin@gmail.com");
		employe.setPassword("newpass");
		
		assertEquals("Martin", employe.getNom());
		assertEquals("Sophie", employe.getPrenom());
		assertEquals("sophie.martin@gmail.com", employe.getMail());
	}

	@Test
	void testSupprimerEmploye() throws SauvegardeImpossible
	{
		Ligue ligue = gestionPersonnel.addLigue("Ligue Test Suppression");
		Employe employe = ligue.addEmploye("Durand", "Paul", "paul.durand@gmail.com", "azerty");
		
	
		assertTrue(ligue.getEmployes().contains(employe));
		
		
		employe.remove();
		
		
		assertFalse(ligue.getEmployes().contains(employe));
	}
	
	@Test
	void testDatesEmploye() throws SauvegardeImpossible, DatesIncoherentes
	{
		Ligue ligue = gestionPersonnel.addLigue("Ligue Dates");
		Employe employe = ligue.addEmploye("Martin", "Luc", "luc.martin@gmail.com", "pass123");

		LocalDate arrivee = LocalDate.of(2026, 1, 10);
		LocalDate depart = LocalDate.of(2026, 6, 30);

		employe.setDateArrivee(arrivee);
		employe.setDateDepart(depart);

		assertEquals(arrivee, employe.getDateArrivee());
		assertEquals(depart, employe.getDateDepart());
	}

	@Test
	void testDatesIncoherentes() throws SauvegardeImpossible, DatesIncoherentes
	{
		Ligue ligue = gestionPersonnel.addLigue("Ligue Exception Dates");
		Employe employe = ligue.addEmploye("Bernard", "Alice", "alice.bernard@gmail.com", "pass123");

		employe.setDateArrivee(LocalDate.of(2026, 5, 15));

		assertThrows(DatesIncoherentes.class, () -> {
			employe.setDateDepart(LocalDate.of(2026, 5, 10));
		});
	}
}