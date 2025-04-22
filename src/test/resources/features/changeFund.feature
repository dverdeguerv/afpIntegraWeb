@changeFund @web
Feature: Cambio de Fondos
  Como usuario de la Agencia Digital
  Quiero cambiar mis fondos de pensión y aportes voluntarios
  Para gestionar mejor mis inversiones y ahorros

  @changeFund_esc01
  Scenario Outline: "<Caso de Prueba>" El usuario realiza un cambio de su fondo de pensiones a "<fondo de pensión>" exitoso
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona el tipo de documento "<tipoDocumento>"
    And   el usuario ingresa el nombre de usuario "<usuario>"
    And   el usuario ingresa la contraseña "<contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
    And   el usuario cierra va ventana modal informativa
    Then  el usuario valida el mensaje de bienvenida
    And   el usuario hace clic en el botón Mis trámites del menu
    And   el usuario hace clic en el botón Cambia tu tipo de fondo
    And   el usaurio hace clic en el botón Sí, empecemos
    And   el usuario elige en tipo de fondo "Tu Fondo de Pensión" el nuevo fondo "<fondo de pensión>"
    And   el usuario elige en tipo de fondo "Tu Aporte Voluntario con Fin Previsional" el nuevo fondo "<aporte voluntario con fin previsional>"
    And   el usuario elige en tipo de fondo "Tu Aporte Voluntario sin Fin Previsional" el nuevo fondo "<aporte voluntario sin fin previsional>"
    And   el usuario hace clic en el botón Continuar
    Then  el usuario debería ver "Este es el resumen de tu solicitud" en la página
    And   el usuario acepta los términos y condiciones
    And   el usuario hace clic en el botón Continuar para enviar código de seguridad
    And   el usuario ingresa a outlook con su correo: "<correo>" y clave: "<clave>", búsca el úmtimo correo con el asunto "AFP Integra - Código de Seguridad para Cambio de Fondo" y obtiene el código de seguridad
    And   el usuario ingresa el código de seguridad obtenido
    And   el usuario hacel clic en Validar código
  #  Then  el usuario debería ver el siguiente mensaje de confirmación: "Cambio de fondo exitoso"

    Examples:
      | Caso de Prueba | tipoDocumento | usuario   | contraseña   | fondo de pensión | aporte voluntario con fin previsional | aporte voluntario sin fin previsional | correo                        | clave      |
      | CP01           | CSR           | 742402050 | Cercania2024 | Fondo 1          |                                       |                                       | pruebascalidad.arqti1@sura.pe | 7mbKzo0b7V |
# pendiente agregar mas casos

  @changeFund_esc02
  Scenario Outline: "<Caso de Prueba>" El usuario con tipo de documento "<tipo documento>" valida mensaje que tiene una solicitud de cambio de fondo en proceso
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona el tipo de documento "<tipoDocumento>"
    And   el usuario ingresa el nombre de usuario "<usuario>"
    And   el usuario ingresa la contraseña "<contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
    And   el usuario cierra va ventana modal informativa
    Then  el usuario valida el mensaje de bienvenida
    And   el usuario hace clic en el botón Mis trámites del menu
    And   el usuario hace clic en el botón Cambia tu tipo de fondo
    And   el usaurio hace clic en el botón Sí, empecemos
    Then  el usuario valida el mensaje "Actualmente no puedes cambiarte de fondo, ya que está en proceso"

    Examples:
      | Caso de Prueba | tipoDocumento | usuario  | contraseña   |
      | CP02           | DNI           | 72159283 | Cercania2024 |

    # usuario mayor de 60años
    # validar en sus datos personales que tenga mayor a 60 (consultar si es mayor o mayor igual)
    # validar que el historial de cambio de fondo esté en estado [Automatico]

  # AFILIADO RECIENTE MENOS A 3 MESES
  # EL FONDO SE VISUALIZA EN EL DASHBOARD
  # usuario

##nuevo cambio de fondo alternativo cambio de fondo desde página principal
  @changeFund_esc03
  Scenario Outline: "<Caso de Prueba>" El usuario realiza un cambio de su fondo de pensiones desde la página principal con exito
    Given que el usuario está en la página principal
    And   el usuario acepta el cookis
    And   el usuario hace clic en la opción Cambiar tu Tipo de Fondo
    And   el usuario hace clic en el botón iniciar trámite
#    When  el usuario selecciona el tipo de documento "<tipoDocumento>"
#    And   el usuario ingresa el nombre de usuario "<usuario>"
#    And   el usuario ingresa la contraseña "<contraseña>"
#    And   el usuario hace clic en el botón de inicio de sesión
#    And   el usuario cierra va ventana modal informativa
#    Then  el usuario valida el mensaje de bienvenida
#    And   el usuario hace clic en el botón Mis trámites del menu
#    And   el usuario hace clic en el botón Cambia tu tipo de fondo
#    And   el usaurio hace clic en el botón Sí, empecemos
#    And   el usuario elige en tipo de fondo "Tu Fondo de Pensión" el nuevo fondo "<fondo de pensión>"
#    And   el usuario elige en tipo de fondo "Tu Aporte Voluntario con Fin Previsional" el nuevo fondo "<aporte voluntario con fin previsional>"
#    And   el usuario elige en tipo de fondo "Tu Aporte Voluntario sin Fin Previsional" el nuevo fondo "<aporte voluntario sin fin previsional>"
#    And   el usuario hace clic en el botón Continuar
#    Then  el usuario debería ver "Este es el resumen de tu solicitud" en la página
#    And   el usuario acepta los términos y condiciones
#    And   el usuario hace clic en el botón Continuar para enviar código de seguridad
#    And   el usuario ingresa a outlook con su correo: "<correo>" y clave: "<clave>", búsca el úmtimo correo con el asunto "AFP Integra - Código de Seguridad para Cambio de Fondo" y obtiene el código de seguridad
#    And   el usuario ingresa el código de seguridad obtenido
#    And   el usuario hacel clic en Validar código
#  #  Then  el usuario debería ver el siguiente mensaje de confirmación: "Cambio de fondo exitoso"

    Examples:
      | Caso de Prueba | tipoDocumento | usuario   | contraseña   | fondo de pensión | aporte voluntario con fin previsional | aporte voluntario sin fin previsional | correo                        | clave      |
      | CP03           | CSR           | 742402050 | Cercania2024 | Fondo 1          |                                       |                                       | pruebascalidad.arqti1@sura.pe | 7mbKzo0b7V |
# pendiente agregar mas casos


