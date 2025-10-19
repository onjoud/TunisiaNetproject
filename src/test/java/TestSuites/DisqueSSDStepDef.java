package TestSuites;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Helper.Utils;
import Pages.DisqueSSDPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class DisqueSSDStepDef {
	
	
	@Given("utilisateur est sur la page de disque SSD")
	public void utilisateur_est_sur_la_page_de_disque_ssd() throws Exception {
	    
		Config.driver= new ChromeDriver();
		
		Config.maximaze();
		
		Config.driver.get(Utils.getproprety("Web_DisueSSD_Link"));
		
		
	}

	@When("utilisateur clique à un produit {string}")
	public void utilisateur_clique_à_un_produit(String prouctName) {
	    
		DisqueSSDPage page= new DisqueSSDPage();
		
		page.clickProduit(prouctName);
	}

	
	
	@When("verife que le statut est {string} puis clique sur le boutton ajouter au panier and cliquer sur Commander")
	public void verife_que_le_statut_est_puis_clique_sur_le_boutton_ajouter_au_panier_and_cliquer_sur_commander(String statutName) {
	    
        DisqueSSDPage page= new DisqueSSDPage();
		
		page.commanderProduit(statutName);
	}


	@Then("utilisateur se derige vers la page qui contient {string}")
	public void utilisateur_se_derige_vers_la_page_qui_contient(String ExpectedText) {
		
		DisqueSSDPage page= new DisqueSSDPage();
		
		page.verifPage(ExpectedText);
	    
	}


}
