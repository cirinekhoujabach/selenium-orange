@Add_User
Feature: Ajouter un user 
 Background:
    Given Je me connecte sur le site orangehrm
    When Je saisis l'adresse mail
    And Je saisis le mot de passe
    And Je clique sur le bouton se connecter
    


Scenario:  ETQ utilisateur je souhaite créer un user
  When  Je clique sur le bouton Admin 
   And  Je clique sur le bouton Add
   And Je selectionne le User Role "<user role>"
   And Je saisis Employee Name 
   And Je selectionne le status "<status>"
   And Je saisis le username
   And Je saisis le password
   And Je saisis le confirm password
   Then Je clique sur le buton save
   And  Un message "utilisateur crée avec succée" s'affiche
   
   
   Examples:
   
      | user role          | status         |
      | Admin              | Enabled        |
      | ESS                | Disabled       |
        
    