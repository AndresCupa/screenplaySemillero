#language: en
Feature: Crear lista de reproduccion en Youtube

  Background:
    Given que estoy en la pagina principal de https://www.youtube.com/

  Scenario: Crear lista de reproduccion y agregar cancion
    When voy a crear una lista de reproduccion
      | user                    | contra        | busqueda            |
      | pruebasqa2030@gmail.com | semillero2030 | electronic playlist |
    Then agrego algunas canciones a ella
