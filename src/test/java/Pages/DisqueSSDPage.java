package Pages;

import java.time.Duration;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Helper.Config;



public class DisqueSSDPage {
	
	@FindBy(xpath="/html/body/main/section/div/div/div[2]/section/section/div[3]/div/div/div/div/article/div/div[2]/h2/a")
	
	List<WebElement> produit;
	
	@FindBy(xpath="/html/body/main/section/div/div/div/section/div[1]/div[3]/div[3]/span")
	
	WebElement statut;
	
	@FindBy(xpath="/html/body/main/section/div/div/div/section/div[1]/div[3]/div[4]/form/div[2]/div/div[2]/button")
	
	WebElement ajout;
	
	@FindBy(xpath="/html/body/div[7]/div/div/div/div[2]/div/div/a")
	
	WebElement btn;
	
	@FindBy(xpath="/html/body/main/section/div/div/div/section/div/div/div[1]/div[2]/ul/li[2]/div/div[2]/div[1]/a")
	
	WebElement verif;
	
	public DisqueSSDPage() {
		
		PageFactory.initElements(Config.driver, this);
	}
	
	public void clickProduit(String prouctName) {
		try {
		for(WebElement list:produit) {
			
			if(list.getText().contains(prouctName)) {
				
				list.click();
				
				Config.attente(10);
			}
		}}catch(Exception e) {}
	}
	
	public void commanderProduit(String statutName  ) {
		
		if(statut.getText().contains(statutName)) {
			
			ajout.click();
			
			WebDriverWait wait = new WebDriverWait(Config.driver,Duration.ofSeconds(10));
			
			wait.until(ExpectedConditions.elementToBeClickable(btn));
			
			btn.click();
			
			
			
			
	}
	}
	
	public void verifPage(String ExpecteText ) {
		
		Assert.assertTrue(verif.getText().contains(ExpecteText));
		
		
		
		
	}
	
		
		
	
}


