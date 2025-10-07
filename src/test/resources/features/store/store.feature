Feature: Validación del servicio
   Scenario: Se crea una orden y se verifica ello
    Given que envío una solicitud POST al endpoint /store/order con los siguientes datos:
      | id | petId | quantity | status   |
      | 25 | 11    | 2        | approved |
    When realizo una consulta GET al endpoint /store/order con el ID 25
    Then el código de respuesta debe ser 200
    And el campo "status" en la respuesta debe tener el valor "approved"
