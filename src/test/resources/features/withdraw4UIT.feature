Feature: Validaciones de Solicitud Retiro 4 UIT
  Como usuario de la aplicación web
  Quiero iniciar sesión con mis credenciales válidas
  Para acceder a mi Agencia Digital y validar una solicitud de retiro de hasta 4 UIT

  @ESCENARIO_NO_APLICA_RETIRO
  Scenario Outline: <Caso de Prueba> - El usuario valida el mensaje no aplicable al retiro: "<Mensaje>"
    Given que el usuario está en la página de inicio de sesión
    When el usuario selecciona el tipo de documento "<Tipo Documento>"
    And el usuario ingresa el número de documento "<Número Documento>" y contraseña "<Contraseña>"
    And el usuario hace clic en el botón de inicio de sesión
    And el usuario hace clic en Solicitar Retiro
    Then el usaurio valida el mensaje "<Mensaje>"

    @CP0111
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | Mensaje                                                       |
      | CP0111         | DNI            | 03642715         | Cercania2025 | Verificamos que, de acuerdo a tu perfil, no aplicas al retiro |
    @CP0112
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | Mensaje                                                    |
      | CP0112         | CPP            | 003409942        | Cercania2025 | Verificamos que no cumples las condiciones para realizarlo |
    @CP0113
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | Mensaje                                  |
      | CP0113         | DNI            | 17902920         | Cercania2025 | Ya realizaste un trámite de Retiro 95.5% |
    @CP0114
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | Mensaje                                 |
      | CP0114         | DNI            | 04820401         | Cercania2025 | Esta cuenta es de un afiliado fallecido |
    @CP0115
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | Mensaje                                                   |
      | CP0115         | DNI            | 07766952         | Cercania2025 | Verificamos que tienes un trámite de invalidez en proceso |
    @CP0116
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | Mensaje                                                        |
      | CP0116         | DNI            | 32800463         | Cercania2025 | Verificamos que cuentas con una pensión de jubilación aprobada |
    @CP0117
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | Mensaje                                                |
      | CP0117         | DNI            | 07731188         | Cercania2025 | Verificamos que no tienes saldo disponible en tu fondo |

