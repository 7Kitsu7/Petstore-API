@PetstoreAll
Feature: Gestión de Mascotas en PetStore
  Como usuario de PetStore
  Quiero gestionar el ciclo de vida de las mascotas en PetStore
  Para poder verificar los detalles de los registros

  Background:
    Given el actor establece el endpoint de PetStore

  @CP01_Pet @Petstore @HappyPath
  Scenario: Obtener una mascota por ID exitosamente
    Given que el actor ha registrado una mascota con el "677777" "Bruno" "https://fotos.com/bruno.jpg" "available"
    When el actor realiza una solicitud GET para la mascota creada
    Then el codigo de respuesta debe ser 200

  @CP02_Pet @Petstore @HappyPath
  Scenario Outline: Crear una mascota exitosamente
    When el actor crea una mascota nueva con el "<id>" "<nombre>" "<photoUrl>" "<estado>"
    Then el codigo de respuesta debe ser 200

    Examples:
      | id       | nombre   | photoUrl                      | estado    |
      | 33333332 | Alex | https://fotos.com/alex.jpg | available |

  @CP03_Pet @Petstore @HappyPath
  Scenario Outline: Actualizar datos de una mascota exitosamente
    Given que el actor ha registrado una mascota con el "122222" "Lucas" "https://fotos.com/lucas.jpg" "available"
    When el actor actualiza la mascota con los datos "<nombre>" "<photoUrl>" "<estado>"
    Then el codigo de respuesta debe ser 200

    Examples:
      | nombre | photoUrl                    | estado |
      | Luis | https://fotos.com/luis.jpg | sold   |

  @CP04_Pet @Petstore @HappyPath
  Scenario: Eliminar una mascota exitosamente
    Given que el actor ha registrado una mascota con el "188888" "Rocky" "https://fotos.com/rocky.jpg" "available"
    When el actor elimina la mascota creada anteriormente
    Then el codigo de respuesta debe ser 200

  @CP05_Pet @Petstore @EscenarioNegativo
  Scenario: Intentar consultar una mascota inexistente
    When el actor consulta una mascota con ID "000000000" que no existe
    Then el codigo de respuesta debe ser 404