@trasferAFP
Feature: Cambio de fondos de pensiones AFP
  Como usuario de un fondo de pensión AFP
  Quiero realizar el cambio de fondo de pensión a AFP Integra
  Para poder obtener mejores beneficios
#escenario ejecucion exitosa
  @transferAFP_esc01 @happy
  Scenario Outline: "<Caso de Prueba>" El usuario valida que el botón "<Posición>" redireccione a la Solicitud de Traspaso a AFP Integra
    Given que el usuario está en la página principal
    And   el usuario acepta el cookis
    When  el usuario hace clic en el botón de Hazte cliente
    And  el usuario hace clic en el botón Cámbiate Ya
    And  el usuario hace clic en el botón Cámbiarme aquí "<Posición>"
    Then el usuario valida que ingreso al formulario de solicitud de traspaso

    Examples:
      | Caso de Prueba | Posición       |
      | CP01           | De la Cabecera |
    #  | CP02           | Del Banner            |
     # | CP03           | Del Carrusel vertical |
    #  | CP04           | Del Contenedor Azul   |
    #  | CP05           | Del Pie de página     |

##separar por escenarios para el lunes
  @transferAFP_esc02 @happy
  Scenario Outline: <Caso de Prueba> El usuario valida el mensaje "<mensaje>" al realizar un traspaso AFP Integra
    Given que el usuario está en la página principal
    And  el usuario acepta el cookis
    When el usuario hace clic en el botón de Hazte cliente
    And  el usuario hace clic en el botón Cámbiate Ya
    And  el usuario hace clic en el botón Cámbiarme aquí "De la Cabecera"
    And  el usuario ingresa "<DNI>" en DNI
    And  el usuario ingresa "<correo>" en Correo Electrónico
    And  el usuario ingresa "<correo>" en Confirmar Correo Electrónico
    And  el usuario ingresa "<celular>" en Celular
    And  el usuario "marca" el check de mejores oportunidades de ahorro e inversión
    And  el usuario sigue el proceso haciendo clic en el botón Continuar
    Then el usuario valida el mensaje "<mensaje>" al realizar un traspaso AFP Integra

    Examples:
      | Caso de Prueba | DNI      | correo                      | celular   | mensaje                                 |
     # | CP06           | 45335136 | irvin.mendoza20mr@gmail.com | 929214484 | Tú ya eres parte de AFP Integra         |
     # | CP07           | 99999999 | irvin.mendoza20mr@gmail.com | 929214484 | Actualmente no te encuentras en una AFP |
     # | CP08           | 06936146 | irvin.mendoza20mr@gmail.com | 929214484 | Actualmente no te encuentras en una AFP |
     # | CP09           | 75953952 | irvin.mendoza20mr@gmail.com | 929214484 | Actualmente no te encuentras en una AFP |
      | CP10           | 44545454 | proveedorirvin.mendoza@sura.pe | 929214450 | Cuéntanos, ¿actualmente vives en la dirección que aparece en tu DNI? |


    #DNI ya esta registrado en AFP integra
  #DNI que no esta registrado en reniec
  #usar DNI nuevo ,no esta en AFP, ONP y te deja afiliar
  #usar DNI,esta ONP y te deja afiliar

#usar DNI,esta en AFP diferente a integra y mensaje



  @transferAFP_esc03 @happy
  Scenario Outline: "<Caso de Prueba>" El usuario ya se encuentra registrado o usuario no se encuentra en una AFP
    Given que el usuario está en la página principal
    And   el usuario acepta el cookis
    When  el usuario hace clic en el botón de Hazte cliente
    And  el usuario hace clic en el botón Cámbiate Ya
    And  el usuario hace clic en el botón Cámbiarme aquí "De la Cabecera"
    And  el usuario ingresa Número de DNI "<DNI>"
    And  el usuario ingresa Correo Electrónico "<correo>"
    And  el usuario confirma Correo Electrónico "<correo>"
    And  el usuario ingresa número de Celular "<celular>"
    ##no marca y marca
    And  el usuario "marca" el check de mejores oportunidades de ahorro e inversión
    And   el usuario hace clic en botón Continuar
    Then  el usuario valida el mensaje "<mensajeTraspaso>" de informativo

    Examples:
      | Caso de Prueba | DNI      | celular   | mensajeTraspaso       |
      | CP01           | 45335136 | 929214484 | usuario ya registrado |
      | CP01           | 99999999 | 929214484 | usuario no tiene AFP  |


  @tranferAFP_esc04 @happy
  Scenario: "<Caso de Prueba>" El usuario realiza una solicitud de traspaso a AFP Integra
    Given que el usuario está en la página principal
    When  el usuario hace clic en el botón de Hazte cliente
    And  el usuario hace clic en el botón Cámbiate Ya
    And  el usuario hace clic en el botón Cámbiarme aquí
    And  el usuario ingresa Número de DNI "<DNI>"
    And  el usuario ingresa Correo Electrónico "<correo>"
    And  el usuario ingresa número de Celular "<celular>"
    And  el usuario marca el check de mejores oportunidades de ahorro e inversión
    And   el usuario hace clic en botón Continuar
    And   el usuario ingresa el nombre de usuario "<usuario>"
    Then  el usuario valida el mensaje de bienvenida