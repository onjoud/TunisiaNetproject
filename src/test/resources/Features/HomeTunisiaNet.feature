#Author : Onjoud
Feature: HomeTunisiaNet

  Background: 
    Given utilisateur est dans la page d'acceuile

  Scenario: Survoler la souris sous un menu et cliquer sur un sousmenu
    When utilisateur survole la souris sur le menu "Stockage" et cliquer sur le sousmenu "Disque SSD"
    Then utlisateur se derige vers la page de sousmenu qui contient "Disque SSD"

  Scenario: Chercher un produit
    When utilisateur cherche le produit "Samsung"
    Then utilisateur se deriger à la page de produit qui contient "SAMSUNG"
