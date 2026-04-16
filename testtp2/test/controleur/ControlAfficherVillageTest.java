package controleur;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import personnages.Chef;
import personnages.Gaulois;
import villagegaulois.Village;

class ControlAfficherVillageTest {
	private Chef chef;
	private Village village;
	private ControlAfficherVillage control;
	
	@BeforeEach
	void testInit() {
		village = new Village("village de gens", 5, 3);
		chef = new Chef("le chef", 8, village);
		village.setChef(chef);
		control = new ControlAfficherVillage(village);
	}

	@Test
	void testControlAfficherVillage() {
		assertNotNull(control);
	}

	@Test
	void testDonnerNomsVillageois_vide() {
		assertArrayEquals(new String[0], control.donnerNomsVillageois());
	}
	
	@Test
	void testDonnerNomsVillageois() {
		village.ajouterHabitant(new Gaulois("gaulois", 5));
		String[] expected = {"gaulois"};
		System.out.println(control.donnerNomsVillageois());
		assertArrayEquals(expected, control.donnerNomsVillageois());
	}
	
	@Test
	void testDonnerNomVillage() {
		fail("Not yet implemented");
	}

	@Test
	void testDonnerNbEtals() {
		fail("Not yet implemented");
	}

}
