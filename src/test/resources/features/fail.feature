#language: en
  Feature: Login sin datos fallido
    Scenario: Suscripcion fallida por falta de cuenta
      Given que estoy en la pagina principal de https://www.youtube.com/
      When quiero suscribirme a un canal
      Then me pide logearme con una cuenta de google
