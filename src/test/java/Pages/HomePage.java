package Pages;

import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Helper.Config;

public class HomePage {
	
	
	@FindBy(xpath="/html/body/main/header/div[3]/div/div/div/div/div/div/ul/li/div[1]/span")
	
	List<WebElement> menus;
	
	@FindBy(xpath="/html/body/main/header/div[3]/div/div/div/div/div/div/ul/li[3]/div[2]/div/div[1]/ul/li/a")
	
	List<WebElement> submenus;
	
	@FindBy(xpath="/html/body/main/section/div/div/nav/ol/li[4]/a/span")
	
	WebElement verif;
	
	@FindBy(xpath="/html/body/main/header/div[2]/div/div/div[2]/div[1]/div[1]/form/input[4]")
	
	WebElement produit;
	
	@FindBy(xpath="/html/body/main/section/div/div/div[2]/section/p")
	
	WebElement verification;
	
	public HomePage() {
		
		PageFactory.initElements(Config.driver, this);
	}
	
	public void mouseHoverOn(String MenuName) throws InterruptedException {
		
		try {
		for(WebElement menu:menus) {
			
			if(menu.getText().contains(MenuName)) {
				
				Actions action = new Actions(Config.driver);
				
				action.moveToElement(menu).perform();
				
				Thread.sleep(3000);
			}
		}}catch (Exception e) {}
	}
	
	public void clickOnSubmenu(String SubmenuName)  {
		
		try {
		for(WebElement submenues:submenus) {
			
			if(submenues.getText().contains(SubmenuName)) {
				
				submenues.click();
				
				
			}
		}}catch (Exception e) {}
	}
	
	public void verifPage(String ExpectedText) {
		
		Assert.assertEquals(verif.getText(), ExpectedText);
		
		
	}
	
	public void rechercheProduit(String NameProduct) {
		
		produit.sendKeys(NameProduct+Keys.ENTER);
		
		
		
		
	}
	
	public void verifLaRecherche(String ExpectedText) {
		
		Assert.assertTrue(verification.getText().contains(ExpectedText));
	}
	
	

}
