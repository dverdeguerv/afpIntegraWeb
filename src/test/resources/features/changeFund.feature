@changeFund @web
Feature: Cambio de Fondos

  @changeFund_esc01
  Scenario Outline: El usuario inicia sesión con credenciales válidas
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona el tipo de documento "<tipoDocumento>"
    And   el usuario ingresa el nombre de usuario "<usuario>"
    And   el usuario ingresa la contraseña "<contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
    Then  el usuario debería ver el mensaje de "Bienvenido a tu Agencia Digital"
    And   el usuario hace clic en el botón Mis trámites del menu
    And   el usuario hace clic en el botón Cambia tu tipo de fondo
  #  Then  el usuario se encuentra en la página de consideraciones
    And   el usaurio hace clic en el botón Sí, empecemos
    And   el usuario elige en tipo de fondo "Tu Fondo de Pensión" el nuevo fondo "<fondo de pensión>"
    And   el usuario elige en tipo de fondo "Tu Aporte Voluntario con Fin Previsional" el nuevo fondo "<aporte voluntario con fin previsional>"
    And   el usuario elige en tipo de fondo "Tu Aporte Voluntario sin Fin Previsional" el nuevo fondo "<aporte voluntario sin fin previsional>"
    And   el usuario hace clic en el botón Continuar
#    And   el usuario valida el resumen
    And   el usuario acepta los términos y condiciones
    And   el usuario hace clic en el botón Continuar para enviar el código de seguridad
 #   And   el usuario obtiene el código de seguridad en su bandeja
    And   el usuario ingresa el código de seguridad obtenido

    Examples:
      | tipoDocumento | usuario | contraseña   | fondo de pensión | aporte voluntario con fin previsional | aporte voluntario sin fin previsional |
      | PTP           | 85808405 | Cercania2024 | Fondo 3          |                                       |                                       |