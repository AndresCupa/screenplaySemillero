#language: en
Feature: Agregar canción a la lista de reproducción y escucharla
  Yo como usuario de youtube, quiero buscar mi cancion favorita
  para escucharla.

  Scenario Outline: <Escenario><cancion>
    Given que estoy en la pagina principal de <url>
    When quiero escuchar una <cancion>
    Then tomo la cancion <cancion> y la escucho

    Examples:
      | Escenario                         | cancion              | url                      |
      | Agregar a la playlist una cancion | susos show           | https://www.youtube.com/ |
      | Agregar a la playlist una cancion | league of legends    | https://www.youtube.com/ |
      | Agregar a la playlist una cancion | guia de alimentacion | https://www.youtube.com/ |