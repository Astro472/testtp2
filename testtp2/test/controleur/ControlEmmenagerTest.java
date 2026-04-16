package controleur;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import personnages.Chef;
import personnages.Druide;
import personnages.Gaulois;
import villagegaulois.Village;

class ControlEmmenagerTest {
	private Chef chef;
	private Village village;
	
	@BeforeEach
	void testInit() {
		village = new Village("village de gens", 5, 3);
		chef = new Chef("le chef", 8, village);
		village.setChef(chef);
	}

	@Test
	void testControlEmmenager() {
		ControlEmmenager control = new ControlEmmenager(village);
		assertNotNull(control);
	}

	@Test
	void testIsHabitant_gaulois() {
		ControlEmmenager control = new ControlEmmenager(village);
		Gaulois gaulois = new Gaulois("gaulois", 3);
		village.ajouterHabitant(gaulois);
		assertTrue(control.isHabitant(gaulois.getNom()));
	}
	
	@Test
	void testIsHabitant_pasHabitant() {
		ControlEmmenager control = new ControlEmmenager(village);
		Gaulois pasla = new Gaulois("pasla", 3);
		assertFalse(control.isHabitant(pasla.getNom()));
	}
	
	@Test
	void testIsHabitant_druide() {
		ControlEmmenager control = new ControlEmmenager(village);
		Druide druide = new Druide("druide", 3, 2, 5);
		village.ajouterHabitant(druide);
		assertTrue(control.isHabitant(druide.getNom()));
	}

	@Test
	void testAjouterDruide() {
		ControlEmmenager control = new ControlEmmenager(village);
		control.ajouterDruide("druide", 3, 2, 5);
		assertTrue(control.isHabitant("druide"));
	}

	@Test
	void testAjouterGaulois() {
		ControlEmmenager control = new ControlEmmenager(village);
		control.ajouterGaulois("gaulois", 3);
		assertTrue(control.isHabitant("gaulois"));
	}

}
