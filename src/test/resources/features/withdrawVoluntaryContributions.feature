@wyvc
Feature: Retiro de Aportes Voluntarios
  Como usuario afiliado
  Quiero realizar el retiro de mis aportes voluntarios de manera segura y eficiente
  Para poder disponer de mis fondos según lo requiera.

  @wyvc_esc01 @happy
  Scenario Outline: El usuario realiza un retiro de aportes voluntarios parcial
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
    And   el usuario ingresa a outlook con su correo: "<correo>" y clave: "<clave>"
    And   el usuario búsca el último correo con el asunto "AFP Integra - Código de Seguridad para Retiro de Aporte Voluntario" y obtiene el código de seguridad
    And   el usuario ingresa el código de seguridad obtenido
    When  el usuario hace clic en Confirmar Retiro
    Then  el usuario valida mensaje de retiro de aportes voluntario exitoso

    Examples:
      | tipo documento | usuario  | contraseña   | monto   | banco      | tipo de cuenta         | cuenta                   | cci                     | correo                        | clave      |
      | DNI            | 04413667 | Cercania2024 | 11      | BBVA       | Ahorro Soles           | 0011 - 1234 - 0212345678 | 123-123-123123123213-21 | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | DNI            | 04413667 | Cercania2024 | 2487.87 | BBVA       | Ahorro Soles           | 0011 - 1234 - 0212345678 | 123-123-123123123213-21 | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | DNI            | 04413667 | Cercania2024 | 10.1    | BBVA       | Cuenta Corriente Soles | 0011-0661-0100004571     | 123-123-123123123213-21 | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | DNI            | 04413667 | Cercania2024 | 2487.87 | BBVA       | Cuenta Corriente Soles | 0011-0661-0100004571     | 123-123-123123123213-21 | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | DNI            | 04413667 | Cercania2024 | 10.1    | BCP        | Ahorro Soles           | 191-00709940-0-95        |                         | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | DNI            | 04413667 | Cercania2024 | 2487.87 | BCP        | Ahorro Soles           | 191-00709940-0-95        |                         | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | DNI            | 04413667 | Cercania2024 | 10.1    | BCP        | Cuenta Corriente Soles | 191-0070994-0-09         |                         | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | DNI            | 04413667 | Cercania2024 | 2487.87 | BCP        | Cuenta Corriente Soles | 191-0070994-0-09         |                         | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | DNI            | 04413667 | Cercania2024 | 10.1    | INTERBANK  | Ahorro Soles           | 100-0000137229           |                         | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | DNI            | 04413667 | Cercania2024 | 2487.87 | INTERBANK  | Ahorro Soles           | 100-0000137229           |                         | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | DNI            | 04413667 | Cercania2024 | 10.1    | INTERBANK  | Cuenta Corriente Soles | 100-0000137229           |                         | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | DNI            | 04413667 | Cercania2024 | 2487.87 | INTERBANK  | Cuenta Corriente Soles | 100-0000137229           |                         | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | DNI            | 04413667 | Cercania2024 | 10.1    | SCOTIABANK | Ahorro Soles           | 010-0160000              |                         | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | DNI            | 04413667 | Cercania2024 | 2487.87 | SCOTIABANK | Ahorro Soles           | 010-0160000              |                         | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | DNI            | 04413667 | Cercania2024 | 10.1    | SCOTIABANK | Cuenta Corriente Soles | 010-0160000              |                         | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | DNI            | 04413667 | Cercania2024 | 2487.87 | SCOTIABANK | Cuenta Corriente Soles | 010-0160000              |                         | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |

  @wyvc_esc02 @happy
  Scenario Outline: El usuario realiza un retiro de aportes voluntarios total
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
      | tipo documento | usuario  | contraseña   | banco      | tipo de cuenta         | cuenta                   | cci                     | correo                        | clave      |
      | DNI            | 72159283 | Cercania2024 | BBVA       | Ahorro Soles           | 0011 - 1234 - 0212345678 | 123-123-123123123213-21 | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | DNI            | 72159283 | Cercania2024 | BBVA       | Cuenta Corriente Soles | 0011-0661-0100004571     | 123-123-123123123213-21 | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | DNI            | 72159283 | Cercania2024 | BCP        | Ahorro Soles           | 191-00709940-0-95        |                         | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | DNI            | 72159283 | Cercania2024 | BCP        | Cuenta Corriente Soles | 191-0070994-0-09         |                         | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | DNI            | 72159283 | Cercania2024 | INTERBANK  | Ahorro Soles           | 100-0000137229           |                         | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | DNI            | 72159283 | Cercania2024 | INTERBANK  | Cuenta Corriente Soles | 100-0000137229           |                         | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | DNI            | 72159283 | Cercania2024 | SCOTIABANK | Ahorro Soles           | 010-0160000              |                         | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | DNI            | 72159283 | Cercania2024 | SCOTIABANK | Cuenta Corriente Soles | 010-0160000              |                         | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |

  @wyvc_esc03 @unhappy
  Scenario Outline: El usuario intenta retirar un monto mayor al permitido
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
      | tipo documento | usuario  | contraseña   | monto    |
      | DNI            | 72159283 | Cercania2024 | 99999999 |

  @wyvc_esc04 @unhappy
  Scenario Outline: El usuario intenta retirar un monto menor al lo permitido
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
      | tipo documento | usuario  | contraseña   | monto    |
      | DNI            | 72159283 | Cercania2024 | 9.99     |

  @wyvc_esc05 @unhappy
  Scenario Outline: El usuario ingresa un número de cuenta no válido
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
      | tipo documento | usuario  | contraseña   | banco      | tipo de cuenta         | cuenta             | cci                 |
      | DNI            | 72159283 | Cercania2024 | BBVA       | Ahorro Soles           | 000000000000000000 | 0000000000000000000 |
      | DNI            | 72159283 | Cercania2024 | BBVA       | Cuenta Corriente Soles | 000000000000000001 | 0000000000000000000 |
      | DNI            | 72159283 | Cercania2024 | INTERBANK  | Ahorro Soles           | 000000000000       |                     |
      | DNI            | 72159283 | Cercania2024 | INTERBANK  | Cuenta Corriente Soles | 000000000000       |                     |
      | DNI            | 72159283 | Cercania2024 | BCP        | Ahorro Soles           | 0000000000000      |                     |
      | DNI            | 72159283 | Cercania2024 | BCP        | Cuenta Corriente Soles | 000000000000       |                     |
      | DNI            | 72159283 | Cercania2024 | SCOTIABANK | Ahorro Soles           | 000000000          |                     |
      | DNI            | 72159283 | Cercania2024 | SCOTIABANK | Cuenta Corriente Soles | 000000000          |                     |

  @wyvc_esc06 @unhappy
  Scenario Outline: El usuario ingresa un código de seguridad incorrecto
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
      | tipo documento | usuario  | contraseña   | monto | banco | tipo de cuenta | cuenta         | cci |
      | DNI            | 72159283 | Cercania2024 | 100   | BCP   | Ahorro Soles   | 57997499829034 |     |
     # FALTA AGREGAR MAS CASOS