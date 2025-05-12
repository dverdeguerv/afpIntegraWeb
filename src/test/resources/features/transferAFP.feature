@TraspasoIntegra @all
Feature: Traspaso a AFP Integra
  Como usuario de un fondo de pensión
  Quiero realizar el traspaso a AFP Integra
  Para poder obtener mejores beneficios

  #Ejecución exitosa en Azure - Irvin
  @Escenario1 @CambiarmeAqui @Happy
  Scenario Outline: "<Caso de Prueba>" El usuario valida que el botón "<Posición>" redireccione a la Solicitud de Traspaso a AFP Integra
    Given que el usuario está en la página principal
    And   el usuario acepta el cookis
    When  el usuario hace clic en el botón de Hazte cliente
    And  el usuario hace clic en el botón Cámbiate Ya
    And  el usuario hace clic en el botón Cámbiarme aquí "<Posición>"
    Then el usuario valida que ingreso al formulario de solicitud de traspaso

    Examples:
      | Caso de Prueba | Posición              |
      | CP01           | De la Cabecera        |
      | CP02           | Del Banner            |
      | CP03           | Del Carrusel vertical |
      | CP04           | Del Contenedor Azul   |
      | CP05           | Del Pie de página     |

#escenario ejecucion exitosa en producción
  @Escenario2 @MensajeEstado @Happy
  Scenario Outline: "<Caso de Prueba>" El usuario con DNI "<caracteristicaDNI>" valida el mensaje "<mensaje>"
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
      | Caso de Prueba | DNI      | correo                         | celular   | mensaje                                                              | caracteristicaDNI                          |
      | CP06           | 45335136 | irvin.mendoza20mr@gmail.com    | 929214484 | Tú ya eres parte de AFP Integra                                      | que se encuentra afiliado a AFP Integra    |
      | CP07           | 99999999 | irvin.mendoza20mr@gmail.com    | 929214484 | Actualmente no te encuentras en una AFP                              | que no esta registrado en la reniec        |
      | CP08           | 06936146 | irvin.mendoza20mr@gmail.com    | 929214484 | Actualmente no te encuentras en una AFP                              | que no esta en ningún sistema de pensiones |
      | CP09           | 75953952 | irvin.mendoza20mr@gmail.com    | 929214484 | Actualmente no te encuentras en una AFP                              | que se encuentra en ONP                    |
      | CP10           | 44545454 | proveedorirvin.mendoza@sura.pe | 929214450 | Cuéntanos, ¿actualmente vives en la dirección que aparece en tu DNI? | que se encuentre en otra AFP               |

    #DNI ya esta registrado en AFP integr #DNI que no esta registrado en reniec #usar DNI nuevo ,no esta en AFP, ONP y te deja afiliar
  #usar DNI,esta ONP y te deja afiliar #usar DNI,esta en AFP diferente a integra y mensaje


 #Ejecución exitosa en Azure (observado)  - Irvin
  @Escenario3 @IngresoPorLogin @Happy
  Scenario: CP11 El usuario valida el ingreso al formulario de solicitud de Traspaso AFP desde la pagina agencia digital AFP
    Given que el usuario está en la página de inicio de sesión
    When  el usuario hace clic en el botón Hazte cliente en agencia digital
    And  el usuario hace clic en el botón Cámbiate Ya
    And   el usuario acepta el cookis
    And  el usuario hace clic en el botón Cámbiarme aquí "De la Cabecera"
    Then el usuario valida que ingreso al formulario de solicitud de traspaso









#escenario falta colocar pasos (bloqueado el flujo)
  @Escenario4 @TraspasoExitoso @Happy
  Scenario Outline: "<Caso de Prueba>" El usuario con DNI "<caracteristicaDNI>" realiza su traspaso a AFP integra exitosamente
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

    Examples:
      | Caso de Prueba | DNI      | correo                         | celular   | caracteristicaDNI                          |
      | CP06           | 45335136 | irvin.mendoza20mr@gmail.com    | 929214484 | que se encuentra afiliado a AFP Integra    |
      | CP07           | 99999999 | irvin.mendoza20mr@gmail.com    | 929214484 | que no esta registrado en la reniec        |
      | CP08           | 06936146 | irvin.mendoza20mr@gmail.com    | 929214484 | que no esta en ningún sistema de pensiones |
      | CP09           | 75953952 | irvin.mendoza20mr@gmail.com    | 929214484 | que se encuentra en ONP                    |
      | CP10           | 44545454 | proveedorirvin.mendoza@sura.pe | 929214450 | que se encuentre en otra AFP               |
