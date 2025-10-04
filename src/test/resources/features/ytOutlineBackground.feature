#language: en
Feature: Dar like a un video

  Background:
    Given que estoy en la pagina principal de https://www.youtube.com/

  Scenario Outline:<Escenario>
    When doy click a un video
      | login         | password      |
      | pruebasqa2030 | semillero2030 |
    Then quiero darle like

    Examples:
      | Escenario                    | url                      |
      | Entrar a un video y dar like | https://www.youtube.com/ |
