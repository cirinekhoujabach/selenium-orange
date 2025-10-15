@login
 Feature: Authentification 
 ETQ utilisateur je souhaite me connecter sur le site OrangeHRM
 
  
  Background:
    Given Je me connecte sur le site orangehrm
    When Je saisis l'adresse mail
    And Je saisis le mot de passe
    And Je clique sur le bouton se connecter


  @login_validCredential
  Scenario: Je souhaite me connecter avec des identifiants valides
    Then Je me redirige vers la page Home "Dashboard"    
    
  