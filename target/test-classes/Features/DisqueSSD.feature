#Author: Onjoud
Feature: Disque SSD

  Scenario: Commander un produit
    Given utilisateur est sur la page de disque SSD
    When utilisateur clique à un produit "Disque Dur Interne Patriot SSD P220 SATA III 2.5 / 256 Go"
    And verife que le statut est "En stock" puis clique sur le boutton ajouter au panier and cliquer sur Commander
    Then utilisateur se derige vers la page qui contient "SSD P220 SATA III 2.5 / 256 Go"
