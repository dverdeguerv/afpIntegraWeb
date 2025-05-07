@RetiroAportesVoluntarios
Feature: Retiro de Aportes Voluntarios
  Como usuario afiliado
  Quiero realizar el retiro de mis aportes voluntarios de manera segura y eficiente
  Para poder disponer de mis fondos según lo requiera.

  @Escenario1 @RetiroParcial @Happy
  Scenario Outline: "<Caso de Prueba>" El usuario realiza un retiro de aportes voluntarios parcial seleccionando banco "<banco>" y tipo "<tipo de cuenta>"
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona el tipo de documento "<tipo documento>"
    And   el usuario ingresa el nombre de usuario "<usuario>"
    And   el usuario ingresa la contraseña "<contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
    Then  el usuario valida el mensaje de bienvenida
    And   el usuario cierra va ventana modal informativa
    And   el usuario hace clic en el botón Mis trámites del menu
    And   el usuario selecciona la opción Retira tus Aportes Voluntarios
    And   el usaurio hace clic en el botón Sí, empecemos
    And   el usuario selecciona el tipo de retiro "Retiro parcial"
    And   el usuario ingresa el monto de "<monto>" soles
    And   el usuario selecciona el banco "<banco>" donde recibirá su dinero
    And   el usuario selecciona el tipo de cuenta "<tipo de cuenta>"
    And   el usuario ingresa "<cuenta>" en número de cuenta
    And   el usuario ingresa "<cci>" en CCI
    And   el usuario acepta los términos y condiciones del retiro
    And   el usuario hace clic en el botón Continar retiro
    And   el usuario hace clic en el botón Continuar para enviar código de seguridad del retiro
    And   el usuario ingresa a outlook con el correo "pruebascalidad.arqti1@sura.pe" y clave "8mbKzo0b7V"
    And   el usuario búsca el último correo con el asunto "AFP Integra - Código de Seguridad para Retiro de Aporte Voluntario"
    And   el usuario obtiene un código de seguridad
    And   el usuario ingresa el código de seguridad obtenido
    When  el usuario hace clic en Confirmar Retiro
    Then  el usuario valida mensaje de retiro de aportes voluntario exitoso

    Examples:
      | Caso de Prueba | tipo documento | usuario  | contraseña   | monto | banco      | tipo de cuenta | cuenta      | cci |
 #     | CP01           | DNI            | 04413667 | Cercania2024 | 11    | BBVA  | Ahorro Soles   | 0011 - 1234 - 0212345678 | 123-123-123123123213-21 |
   #   | CP02           | DNI            | 04413667 | Cercania2024 | 2487.87 | BBVA       | Ahorro Soles           | 0011 - 1234 - 0212345678 | 123-123-123123123213-21 |
#      | CP03           | DNI            | 04413667 | Cercania2024 | 10.1    | BBVA       | Cuenta Corriente Soles | 0011-0661-0100004571     | 123-123-123123123213-21 |
#      | CP04           | DNI            | 21535926 | Cercania2024 | 2487.87 | BBVA       | Cuenta Corriente Soles | 0011-0661-0100004571     | 123-123-123123123213-21 |
 #     | CP05           | DNI            | 21535926 | Cercania2024 | 10.1    | BCP        | Ahorro Soles           | 191-00709940-0-95        |                         |
#      | CP06           | DNI            | 21535926 | Cercania2024 | 2487.87 | BCP        | Ahorro Soles           | 191-00709940-0-95        |                         |
#      | CP07           | DNI            | 72159283 | Cercania2024 | 10.1    | BCP        | Cuenta Corriente Soles | 191-0070994-0-09         |                         |
#      | CP08           | DNI            | 72159283 | Cercania2024 | 2487.87 | BCP        | Cuenta Corriente Soles | 191-0070994-0-09         |                         |
 #     | CP09           | DNI            | 72159283 | Cercania2024 | 10.1    | INTERBANK  | Ahorro Soles           | 100-0000137229           |                         |
#      | CP10           | DNI            | 06197878 | Cercania2024 | 2487.87 | INTERBANK  | Ahorro Soles           | 100-0000137229           |                         |
#      | CP11           | DNI            | 06197878 | Cercania2024 | 10.1    | INTERBANK  | Cuenta Corriente Soles | 100-0000137229           |                         |
#      | CP12           | DNI            | 06197878 | Cercania2024 | 2487.87 | INTERBANK  | Cuenta Corriente Soles | 100-0000137229           |                         |
      | CP13           | DNI            | 32956445 | Cercania2024 | 10.1  | SCOTIABANK | Ahorro Soles   | 010-0160000 |     |
#      | CP14           | DNI            | 32956445 | Cercania2024 | 2487.87 | SCOTIABANK | Ahorro Soles           | 010-0160000              |                         |
#      | CP15           | DNI            | 32956445 | Cercania2024 | 10.1    | SCOTIABANK | Cuenta Corriente Soles | 010-0160000              |                         |
#      | CP16           | DNI            | 16002553 | Cercania2024 | 2487.87 | SCOTIABANK | Cuenta Corriente Soles | 010-0160000              |                         |

  @Escenario2 @RetiroTotal @Happy
  Scenario Outline: "<Caso de Prueba>" El usuario realiza un retiro de aportes voluntarios total seleccionando banco "<banco>" y tipo "<tipo de cuenta>"
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona el tipo de documento "<tipo documento>"
    And   el usuario ingresa el nombre de usuario "<usuario>"
    And   el usuario ingresa la contraseña "<contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
    Then  el usuario valida el mensaje de bienvenida
    And   el usuario cierra va ventana modal informativa
    And   el usuario hace clic en el botón Mis trámites del menu
    And   el usuario selecciona la opción Retira tus Aportes Voluntarios
    And   el usaurio hace clic en el botón Sí, empecemos
    And   el usuario selecciona el tipo de retiro "Retiro total"
    And   el usuario selecciona el banco "<banco>" donde recibirá su dinero
    And   el usuario selecciona el tipo de cuenta "<tipo de cuenta>"
    And   el usuario ingresa "<cuenta>" en número de cuenta
    And   el usuario ingresa "<cci>" en CCI
    And   el usuario acepta los términos y condiciones del retiro
    And   el usuario hace clic en el botón Continar retiro
    And   el usuario hace clic en el botón Continuar para enviar código de seguridad del retiro
    And   el usuario ingresa a outlook con su correo: "<correo>" y clave: "<clave>"
    And   el usuario búsca el último correo con el asunto "AFP Integra - Código de Seguridad para Retiro de Aporte Voluntario" y obtiene el código de seguridad
    And   el usuario ingresa el código de seguridad obtenido
    When  el usuario hace clic en Confirmar Retiro
    Then  el usuario valida mensaje de retiro de aportes voluntario exitoso

    Examples:
      | Caso de Prueba | tipo documento | usuario  | contraseña   | banco      | tipo de cuenta         | cuenta                   | cci                     | correo                        | clave      |
      | CP17           | DNI            | 42694046 | Cercania2024 | BBVA       | Ahorro Soles           | 0011 - 1234 - 0212345678 | 123-123-123123123213-21 | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | CP18           | DNI            | 41217929 | Cercania2024 | BBVA       | Cuenta Corriente Soles | 0011-0661-0100004571     | 123-123-123123123213-21 | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | CP19           | DNI            | 21434393 | Cercania2024 | BCP        | Ahorro Soles           | 191-00709940-0-95        |                         | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | CP20           | DNI            | 80253182 | Cercania2024 | BCP        | Cuenta Corriente Soles | 191-0070994-0-09         |                         | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | CP21           | DNI            | 41244783 | Cercania2024 | INTERBANK  | Ahorro Soles           | 100-0000137229           |                         | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | CP22           | DNI            | 32814303 | Cercania2024 | INTERBANK  | Cuenta Corriente Soles | 100-0000137229           |                         | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | CP23           | DNI            | 40337251 | Cercania2024 | SCOTIABANK | Ahorro Soles           | 010-0160000              |                         | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | CP24           | DNI            | 42821897 | Cercania2024 | SCOTIABANK | Cuenta Corriente Soles | 010-0160000              |                         | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |

  @Escenario3 @MontoMayor @Unhappy
  Scenario Outline: "<Caso de Prueba>" El usuario intenta retirar un monto mayor a lo permitido
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona el tipo de documento "<tipo documento>"
    And   el usuario ingresa el nombre de usuario "<usuario>"
    And   el usuario ingresa la contraseña "<contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
    Then  el usuario valida el mensaje de bienvenida
    And   el usuario cierra va ventana modal informativa
    And   el usuario hace clic en el botón Mis trámites del menu
    And   el usuario selecciona la opción Retira tus Aportes Voluntarios
    And   el usaurio hace clic en el botón Sí, empecemos
    And   el usuario selecciona el tipo de retiro "Retiro parcial"
    And   el usuario ingresa el monto de "<monto>" soles
    Then  el usuario visualizará el mensaje "El monto de retiro excede al fondo actual"

    Examples:
      | Caso de Prueba | tipo documento | usuario  | contraseña   | monto    |
      | CP25           | DNI            | 06540138 | Cercania2024 | 99999999 |

  @Escenario4 @MontoMenor @UnHappy
  Scenario Outline: "<Caso de Prueba>" El usuario intenta retirar un monto menor a lo permitido
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona el tipo de documento "<tipo documento>"
    And   el usuario ingresa el nombre de usuario "<usuario>"
    And   el usuario ingresa la contraseña "<contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
    Then  el usuario valida el mensaje de bienvenida
    And   el usuario cierra va ventana modal informativa
    And   el usuario hace clic en el botón Mis trámites del menu
    And   el usuario selecciona la opción Retira tus Aportes Voluntarios
    And   el usaurio hace clic en el botón Sí, empecemos
    And   el usuario selecciona el tipo de retiro "Retiro parcial"
    And   el usuario ingresa el monto de "<monto>" soles
    Then  el usuario visualizará el mensaje "El monto mínimo de retiro es de 10.00"

    Examples:
      | Caso de Prueba | tipo documento | usuario  | contraseña   | monto |
      | CP26           | DNI            | 06540138 | Cercania2024 | 9.99  |

  @Escenario5 @CuentaInvalida @UnHappy
  Scenario Outline: "<Caso de Prueba>" El usuario ingresa el banco "<banco>" y tipo "<tipo de cuenta>" con un número de cuenta no válido
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona el tipo de documento "<tipo documento>"
    And   el usuario ingresa el nombre de usuario "<usuario>"
    And   el usuario ingresa la contraseña "<contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
    Then  el usuario valida el mensaje de bienvenida
    And   el usuario cierra va ventana modal informativa
    And   el usuario hace clic en el botón Mis trámites del menu
    And   el usuario selecciona la opción Retira tus Aportes Voluntarios
    And   el usaurio hace clic en el botón Sí, empecemos
    And   el usuario selecciona el tipo de retiro "Retiro total"
    And   el usuario selecciona el banco "<banco>" donde recibirá su dinero
    And   el usuario selecciona el tipo de cuenta "<tipo de cuenta>"
    And   el usuario ingresa "<cuenta>" en número de cuenta
    And   el usuario ingresa "<cci>" en CCI
    Then  el usuario visualizará el mensaje "Número de cuenta incorrecto"

    Examples:
      | Caso de Prueba | tipo documento | usuario  | contraseña   | banco      | tipo de cuenta         | cuenta             | cci                 |
      | CP27           | DNI            | 06540138 | Cercania2024 | BBVA       | Ahorro Soles           | 000000000000000000 | 0000000000000000000 |
      | CP28           | DNI            | 06540138 | Cercania2024 | BBVA       | Cuenta Corriente Soles | 000000000000000001 | 0000000000000000000 |
      | CP29           | DNI            | 06540138 | Cercania2024 | INTERBANK  | Ahorro Soles           | 000000000000       |                     |
      | CP30           | DNI            | 06540138 | Cercania2024 | INTERBANK  | Cuenta Corriente Soles | 000000000000       |                     |
      | CP31           | DNI            | 06540138 | Cercania2024 | BCP        | Ahorro Soles           | 0000000000000      |                     |
      | CP32           | DNI            | 06540138 | Cercania2024 | BCP        | Cuenta Corriente Soles | 000000000000       |                     |
      | CP33           | DNI            | 06540138 | Cercania2024 | SCOTIABANK | Ahorro Soles           | 000000000          |                     |
      | CP34           | DNI            | 06540138 | Cercania2024 | SCOTIABANK | Cuenta Corriente Soles | 000000000          |                     |

  @Escenario6 @CodigoIncorrecto @UnHappy
  Scenario Outline: "<Caso de Prueba>" El usuario ingresa el banco "<banco>" y tipo "<tipo de cuenta>" con un código de seguridad incorrecto
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona el tipo de documento "<tipo documento>"
    And   el usuario ingresa el nombre de usuario "<usuario>"
    And   el usuario ingresa la contraseña "<contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
    Then  el usuario valida el mensaje de bienvenida
    And   el usuario cierra va ventana modal informativa
    And   el usuario hace clic en el botón Mis trámites del menu
    And   el usuario selecciona la opción Retira tus Aportes Voluntarios
    And   el usaurio hace clic en el botón Sí, empecemos
    And   el usuario selecciona el tipo de retiro "Retiro parcial"
    And   el usuario ingresa el monto de "<monto>" soles
    And   el usuario selecciona el banco "<banco>" donde recibirá su dinero
    And   el usuario selecciona el tipo de cuenta "<tipo de cuenta>"
    And   el usuario ingresa "<cuenta>" en número de cuenta
    And   el usuario ingresa "<cci>" en CCI
    And   el usuario acepta los términos y condiciones del retiro
    And   el usuario hace clic en el botón Continar retiro
    And   el usuario hace clic en el botón Continuar para enviar código de seguridad del retiro
    And   el usuario ingresa un código de seguridad "999999"
    When  el usuario hace clic en Confirmar Retiro
    Then  el usuario visualiza el mensaje de error: "Es posible que no estés ingresando el código correctamente"

    Examples:
      | Caso de Prueba | tipo documento | usuario  | contraseña   | monto | banco      | tipo de cuenta         | cuenta                   | cci                     |
      | CP35           | DNI            | 42247066 | Cercania2024 | 100   | BCP        | Ahorro Soles           | 57997499829034           |                         |
      | CP36           | DNI            | 42247066 | Cercania2024 | 100   | BCP        | Cuenta Corriente Soles | 191-0070994-0-09         |                         |
      | CP37           | DNI            | 42247066 | Cercania2024 | 100   | BBVA       | Ahorro Soles           | 0011 - 1234 - 0212345678 | 123-123-123123123213-21 |
      | CP38           | DNI            | 25731851 | Cercania2024 | 100   | BBVA       | Cuenta Corriente Soles | 0011-0661-0100004571     | 123-123-123123123213-21 |
      | CP39           | DNI            | 25731851 | Cercania2024 | 100   | INTERBANK  | Ahorro Soles           | 100-0000137229           |                         |
      | CP40           | DNI            | 25731851 | Cercania2024 | 100   | INTERBANK  | Cuenta Corriente Soles | 100-0000137229           |                         |
      | CP41           | DNI            | 40770739 | Cercania2024 | 100   | SCOTIABANK | Ahorro Soles           | 010-0160000              |                         |
      | CP42           | DNI            | 40770739 | Cercania2024 | 100   | SCOTIABANK | Cuenta Corriente Soles | 010-0160000              |                         |

  @Escenario7 @RetiroSinSaldo @UnHappy
  Scenario Outline: "<Caso de Prueba>" El usuario intenta retirar sin saldo mínimo
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona el tipo de documento "<tipo documento>"
    And   el usuario ingresa el nombre de usuario "<usuario>"
    And   el usuario ingresa la contraseña "<contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
    Then  el usuario valida el mensaje de bienvenida
    And   el usuario cierra va ventana modal informativa
    And   el usuario hace clic en el botón Mis trámites del menu
    And   el usuario selecciona la opción Retira tus Aportes Voluntarios
    Then  el usuario visualizará el mensaje informativo "Para realizar un retiro, debes tener un saldo mínimo de S/10.00 en tu cuenta"
    And   el usuario hace clic en el boton Entendido

    Examples:
      | Caso de Prueba | tipo documento | usuario  | contraseña   |
      | CP43           | DNI            | 23253853 | Cercania2024 |

#escenario alternativo falta ejecución
  @Escenario8 @RetiroParcial @Alternativo
  Scenario Outline: "<Caso de Prueba>" El usuario desde la pagina AFP Integra realiza retiro de aportes voluntarios parcial con banco "<banco>" y tipo "<tipo de cuenta>"
    Given que el usuario está en la página principal
    And   el usuario acepta el cookis
    When  el usuario hace la búsqueda de Retirar de tu cuenta de Aportes Voluntarios
    And  el usuario hace clic en la opción Retirar de tu cuenta de Aportes Voluntarios
    And  el usuario hace clic en el botón iniciar trámite
    When  el usuario selecciona el tipo de documento "<tipo documento>"
    And   el usuario ingresa el nombre de usuario "<usuario>"
    And   el usuario ingresa la contraseña "<contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
    And   el usuario selecciona el tipo de retiro "Retiro parcial"
    And   el usuario ingresa el monto de "<monto>" soles
    And   el usuario selecciona el banco "<banco>" donde recibirá su dinero
    And   el usuario selecciona el tipo de cuenta "<tipo de cuenta>"
    And   el usuario ingresa "<cuenta>" en número de cuenta
    And   el usuario ingresa "<cci>" en CCI
    And   el usuario acepta los términos y condiciones del retiro
    And   el usuario hace clic en el botón Continar retiro
    And   el usuario hace clic en el botón Continuar para enviar código de seguridad del retiro
    And   el usuario ingresa a outlook con el correo "pruebascalidad.arqti1@sura.pe" y clave "8mbKzo0b7V"
    And   el usuario búsca el último correo con el asunto "AFP Integra - Código de Seguridad para Retiro de Aporte Voluntario"
    And   el usuario obtiene un código de seguridad
    And   el usuario ingresa el código de seguridad obtenido
    When  el usuario hace clic en Confirmar Retiro
    Then  el usuario valida mensaje de retiro de aportes voluntario exitoso

    Examples:
      | Caso de Prueba | tipo documento | usuario  | contraseña   | monto | banco     | tipo de cuenta | cuenta         | cci |
      | CP09           | DNI            | 72159283 | Cercania2024 | 10.1  | INTERBANK | Ahorro Soles   | 100-0000137229 |     |
