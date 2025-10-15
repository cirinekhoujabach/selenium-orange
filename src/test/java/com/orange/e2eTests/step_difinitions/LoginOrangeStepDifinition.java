package com.orange.e2eTests.step_difinitions;

import com.orange.e2eTests.page_objects.LoginOrangePage;
import com.orange.e2eTests.utils.ConfigFileReader;
import com.orange.e2eTests.utils.SeleniumUtils;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginOrangeStepDifinition {
	public com.orange.e2eTests.utils.SeleniumUtils seleniumUtils;
	public ConfigFileReader configFileReader;
	public LoginOrangePage loginOrangePage;
	
	public LoginOrangeStepDifinition () {
		seleniumUtils = new SeleniumUtils();
		configFileReader = new ConfigFileReader();
		loginOrangePage = new LoginOrangePage();
		
	}
	
	@Given("Je me connecte sur le site orangehrm")
	public void jeMeConnecteSurLeSiteOrangehrm() {
		seleniumUtils.get(configFileReader.getProperties("home.url"));
		
	 }
	@When("Je saisis l'adresse mail")
	public void jeSaisisLAdresseMail() throws InterruptedException {
		Thread.sleep(3000);
		seleniumUtils.writeText(LoginOrangePage.getUsername(), configFileReader.getProperties("home.username"));
	 
	}
	@When("Je saisis le mot de passe")
	public void jeSaisisLeMotDePasse() {
		seleniumUtils.writeText(LoginOrangePage.getPassword(), configFileReader.getProperties("home.password"));
	  
	}
	@When("Je clique sur le bouton se connecter")
	public void jeCliqueSurLeBoutonSeConnecter() {
		seleniumUtils.click(LoginOrangePage.getBtnLogin());
	}
	@Then("Je me redirige vers la page Home {string}")
	public void jeMeRedirigeVersLaPageHome(String string) {
	
	}



}
