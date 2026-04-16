package controleur;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import personnages.Chef;
import personnages.Gaulois;
import villagegaulois.Village;

class ControlPrendreEtalTest {
	private Village village;
	private Chef chef;
	
	@BeforeEach
	void testInit() {
		village = new Village("village de gens", 5, 1);
		chef = new Chef("le chef", 8, village);
		village.setChef(chef);
	}

	@Test
	void testControlPrendreEtal() {
		ControlPrendreEtal control = new ControlPrendreEtal(new ControlVerifierIdentite(village), village);
		assertNotNull(control);
	}

	@Test
	void testResteEtals_libre() {
		ControlPrendreEtal control = new ControlPrendreEtal(new ControlVerifierIdentite(village), village);
		assertTrue(control.resteEtals());
	}
	
	@Test
	void testResteEtals_occupe() {
		ControlPrendreEtal control = new ControlPrendreEtal(new ControlVerifierIdentite(village), village);
		Gaulois gaulois = new Gaulois("gaulois", 5);
		village.ajouterHabitant(gaulois);
		village.installerVendeur(gaulois, "produit", 3);
		assertFalse(control.resteEtals());
	}

	@Test
	void testPrendreEtal() {
		ControlPrendreEtal control = new ControlPrendreEtal(new ControlVerifierIdentite(village), village);
		control.prendreEtal("gaulois", "produit", 3);
		Gaulois gaulois = new Gaulois("gaulois", 5);
		assertNotEquals(-1, village.rechercherEtal(gaulois));
	}

	@Test
	void testVerifierIdentite() {
		ControlPrendreEtal control = new ControlPrendreEtal(new ControlVerifierIdentite(village), village);
		Gaulois gaulois = new Gaulois("gaulois", 5);
		village.ajouterHabitant(gaulois);
		assertNotNull(control.verifierIdentite("gaulois"));
	}

}
