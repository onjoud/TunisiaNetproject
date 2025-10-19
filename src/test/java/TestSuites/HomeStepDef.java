package TestSuites;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Helper.Utils;
import Pages.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HomeStepDef {
	
	@Given("utilisateur est dans la page d'acceuile")
	public void utilisateur_est_dans_la_page_d_acceuile() throws Exception {
		
		Config.driver = new ChromeDriver();
		
		Config.maximaze();
		
		Config.driver.get(Utils.getproprety("Web_Home_Link"));
		
		
		
	    
	}

	@When("utilisateur survole la souris sur le menu {string} et cliquer sur le sousmenu {string}")
	public void utilisateur_survole_la_souris_sur_le_menu_et_cliquer_sur_le_sousmenu(String MenuName, String SubmenuName) throws InterruptedException {
		
		HomePage page = new HomePage();
		
		page.mouseHoverOn(MenuName);
		
		page.clickOnSubmenu(SubmenuName);
	    
	}

	@Then("utlisateur se derige vers la page de sousmenu qui contient {string}")
	public void utlisateur_se_derige_vers_la_page_de_sousmenu_qui_contient(String ExpectedText) {
	    
		HomePage page = new HomePage();
		
		page.verifPage(ExpectedText);
	}
	
	
	@When("utilisateur cherche le produit {string}")
	public void utilisateur_cherche_le_produit(String NameProduct) {
		
		HomePage page = new HomePage();
		
		page.rechercheProduit(NameProduct);
		
	    
	}
    
	@Then("utilisateur se deriger à la page de produit qui contient {string}")
	public void utilisateur_se_deriger_à_la_page_de_produit_qui_contient(String ExpectedText) {
	    
		HomePage page = new HomePage();
		
		page.verifLaRecherche(ExpectedText);
		
	}



}
