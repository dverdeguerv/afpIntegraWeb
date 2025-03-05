@wyvc
Feature: Retiro de Aportes Voluntarios

  @wyvc_esc01
  Scenario Outline: El usuario realiza un retiro de aportes voluntarios parcial
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona el tipo de documento "<tipoDocumento>"
    And   el usuario ingresa el nombre de usuario "<usuario>"
    And   el usuario ingresa la contraseña "<contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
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
      | tipoDocumento | usuario   | contraseña   | monto | banco | tipo de cuenta | cuenta                   | cci                        | correo                        | clave      |
     # | DNI           | 72159283  | Cercania2024 | 100   | BBVA  | Ahorro Soles   | 0011 - 1234 - 0212345678 | 123-123-123123123213-21    | pruebascalidad.arqti1@sura.pe | 7mbKzo0b7V |
      | DNI           | 08456733  | Cercania2024 | 100   | BBVA  | Ahorro Soles   | 0011 - 1234 - 0212345678 | 123-123-123123123213-21    | pruebascalidad.arqti1@sura.pe | 7mbKzo0b7V |



  @wyvc_esc02
  Scenario Outline: El usuario realiza un retiro de aportes voluntarios total
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona el tipo de documento "<tipoDocumento>"
    And   el usuario ingresa el nombre de usuario "<usuario>"
    And   el usuario ingresa la contraseña "<contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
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
      | tipoDocumento | usuario   | contraseña    | banco | tipo de cuenta | cuenta                   | cci                        | correo                        | clave      |
      | DNI           | 72159283  | Cercania2024  | BBVA  | Ahorro Soles   | 0011 - 1234 - 0212345678 | 123-123-123123123213-21    | pruebascalidad.arqti1@sura.pe | 7mbKzo0b7V |

