@cambioAFP
Feature: xxxxxxxxxx
  Como usuario afiliado  xxxxxxxxxxx
  Quiero realizar en cambio de  xxxxxxxxxxxxxxx
  Para poder disponer de mis fondos según lo requiera.xxxxxxxxxxxxxxxx

  @cambioAFP_esc01 @happy
  Scenario Outline: "<Caso de Prueba>" El usuario realiza un traspaso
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
      | Caso de Prueba | tipo documento | usuario  | contraseña   | monto   | banco      | tipo de cuenta         | cuenta                   | cci                     | correo                        | clave      |
      | CP01           | DNI            | 04413667 | Cercania2024 | 11      | BBVA       | Ahorro Soles           | 0011 - 1234 - 0212345678 | 123-123-123123123213-21 | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | CP02           | DNI            | 04413667 | Cercania2024 | 2487.87 | BBVA       | Ahorro Soles           | 0011 - 1234 - 0212345678 | 123-123-123123123213-21 | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | CP03           | DNI            | 04413667 | Cercania2024 | 10.1    | BBVA       | Cuenta Corriente Soles | 0011-0661-0100004571     | 123-123-123123123213-21 | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | CP04           | DNI            | 21535926 | Cercania2024 | 2487.87 | BBVA       | Cuenta Corriente Soles | 0011-0661-0100004571     | 123-123-123123123213-21 | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | CP05           | DNI            | 21535926 | Cercania2024 | 10.1    | BCP        | Ahorro Soles           | 191-00709940-0-95        |                         | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | CP06           | DNI            | 21535926 | Cercania2024 | 2487.87 | BCP        | Ahorro Soles           | 191-00709940-0-95        |                         | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | CP07           | DNI            | 72159283 | Cercania2024 | 10.1    | BCP        | Cuenta Corriente Soles | 191-0070994-0-09         |                         | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | CP08           | DNI            | 72159283 | Cercania2024 | 2487.87 | BCP        | Cuenta Corriente Soles | 191-0070994-0-09         |                         | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | CP09           | DNI            | 72159283 | Cercania2024 | 10.1    | INTERBANK  | Ahorro Soles           | 100-0000137229           |                         | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | CP10           | DNI            | 06197878 | Cercania2024 | 2487.87 | INTERBANK  | Ahorro Soles           | 100-0000137229           |                         | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | CP11           | DNI            | 06197878 | Cercania2024 | 10.1    | INTERBANK  | Cuenta Corriente Soles | 100-0000137229           |                         | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | CP12           | DNI            | 06197878 | Cercania2024 | 2487.87 | INTERBANK  | Cuenta Corriente Soles | 100-0000137229           |                         | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | CP13           | DNI            | 32956445 | Cercania2024 | 10.1    | SCOTIABANK | Ahorro Soles           | 010-0160000              |                         | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | CP14           | DNI            | 32956445 | Cercania2024 | 2487.87 | SCOTIABANK | Ahorro Soles           | 010-0160000              |                         | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | CP15           | DNI            | 32956445 | Cercania2024 | 10.1    | SCOTIABANK | Cuenta Corriente Soles | 010-0160000              |                         | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
      | CP16           | DNI            | 16002553 | Cercania2024 | 2487.87 | SCOTIABANK | Cuenta Corriente Soles | 010-0160000              |                         | pruebascalidad.arqti1@sura.pe | 8mbKzo0b7V |
