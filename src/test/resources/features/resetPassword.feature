@CambiarContraseña @all
Feature: Cambiar contraseña y validar inicio de sesión en la aplicación web
  Como usuario de la aplicación web
  Quiero cambiar mi contraseña y validar el inicio de sesión
  Para asegurarme de que puedo acceder a mi cuenta de manera segura

  @Escenario1 @CambiarInicio @Happy
  Scenario Outline: <Caso de Prueba> - El usuario con tipo de documento "<Tipo Documento>" cambia la contraseña y valida el inicio de sesión
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona la opción de ¿Olvidaste tu contraseña?
    And   el usuario selecciona tipo documento "<Tipo Documento>" e ingresa número documento "<Número Documento>"
    And   el usuario hace clic en el siguiente botón
    And   el usuario hace click en el boton "Enviar correo"
    Then  el usuario debería ver el mensaje de confirmación de envio de correo para generar tu contraseña
    And   el usuario ingresa a su bandeja de entrada Outlook
    And   el usuario búsca el último correo con el asunto "AFP Integra - Generación de contraseña"
    And   el usuario hace click al enlace de Generación de contraseña
    And   el usuario cierra el mensaje informativo
    And   el usuario ingresa una nueva contraseña "<Nueva Contraseña>"
    And   el usuario hace clic en el siguiente
    Then  el usuario debería ver el mensaje de verificación "¡Estupendo!"
    When  el usuario abre la página de inicio de sesión para probar el cambio de contraseña
    And   el usuario selecciona el tipo de documento "<Tipo Documento>"
    And   el usuario ingresa el número de documento "<Número Documento>" y contraseña "<Nueva Contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
    And el usuario hace clic en Ingresar del OnBoarding
    Then  el usuario valida el mensaje de bienvenida

    @CP0016_Cambiar_Contraseña_DNI @CP0016
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Nueva Contraseña |
      | CP0016         | DNI            | 00797231         | Cercania2024     |

    @CP0017_Cambiar_Contraseña_CE @CP0017
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Nueva Contraseña |
      | CP0017         | CE             | 001108718        | Cercania2024     |

    @CP0018_Cambiar_Contraseña_PAS @CP0018
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Nueva Contraseña |
      | CP0018         | PAS            | D588394          | Cercania2024     |

    @CP0019_Cambiar_Contraseña_PTP @CP0019
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Nueva Contraseña |
      | CP0019         | PTP            | 85808405         | Cercania2024     |

    @CP0020_Cambiar_Contraseña_CRE @CP0020
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Nueva Contraseña |
      | CP0020         | CRE            | 09783628         | Cercania2024     |

    @CP0021_Cambiar_Contraseña_CIE @CP0021
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Nueva Contraseña |
      | CP0021         | CIE            | 013356551        | Cercania2024     |
    #  | CP0021         | CIE            | 0962710232       | Cercania2024     |

    @CP0022_Cambiar_Contraseña_CSR @CP0022
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Nueva Contraseña |
      | CP0022         | CSR            | 742402050        | Cercania2024     |

    @CP0023_Cambiar_Contraseña_CPP @CP0023
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Nueva Contraseña |
      | CP0023         | CPP            | 1234567890       | Cercania2024     |

    @CP0024_Cambiar_Contraseña_CIA @CP0024
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Nueva Contraseña |
      | CP0024         | CIA            | 72777884         | Cercania2024     |

    @CP0025_Cambiar_Contraseña_CFA @CP0025
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Nueva Contraseña |
      | CP0025         | CFA            | 31974330         | Cercania2024     |

  @Escenario2 @NumeroIncompletoCambioContraseña @UnHappy
  Scenario Outline: <Caso de Prueba> - El usuario no puede cambiar la contraseña por usuario incompleto
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona la opción de ¿Olvidaste tu contraseña?
    And   el usuario selecciona el tipo de documento "<Tipo Documento>"
    And   el usuario ingresa el nombre de usuario "<Número Documento>"
    Then  el usuario debería ver el mensaje de campo user incompleto "No es un campo valido"

    @CP0026_Cambiar_Contraseña_Usuario_Incompleto @CP0026
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento |
      | CP0026         | DNI            | 71               |

  @Escenario3 @UsuarioInvalido @UnHappy
  Scenario Outline: <Caso de Prueba> - El usuario no puede cambiar la contraseña porque el usuario es inválido
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona la opción de ¿Olvidaste tu contraseña?
    And   el usuario selecciona el tipo de documento "<Tipo Documento>"
    And   el usuario ingresa el nombre de usuario "<Número Documento>"
    And   el usuario hace clic en el siguiente botón
    Then el usuario debería ver el mensaje de usuario inválido

    @CP0027_Cambiar_Contraseña_Usuario_Inválido @CP0027
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento |
      | CP0027         | CE             | 001108710        |

  @Escenario4 @CorreoNoRegistrado @UnHappy
  Scenario Outline: <Caso de Prueba> - El usuario no puede cambiar la contraseña porque el correo no está registrado
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona la opción de ¿Olvidaste tu contraseña?
    And   el usuario selecciona el tipo de documento "<Tipo Documento>"
    And   el usuario ingresa el nombre de usuario "<Número Documento>"
    And   el usuario hace clic en el siguiente botón
    Then  el usuario deberia ver el mensaje de actualizar tus datos

    @CP0028_Cambiar_Contraseña_Correo_No_Registrado @CP0028
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento |
      | CP0028         | DNI            | 01700842         |

#falta el escenario 5 implemetar
  @Escenario5 @BloqueoUsuarioTercer @UnHappy  ##(revisar)
  Scenario Outline: <Caso de Prueba> - El usuario se bloquea al 3er intento por ingresar usuario incorrecto y debe cambiar contraseña
    Given que el usuario está en la página de inicio de sesión
    And  el usuario selecciona el tipo de documento "<Tipo Documento>"
    And   el usuario ingresa el nombre de usuario "<Número Documento>"
    And   el usuario ingresa la contraseña "abchg5g55"
    And   el usuario hace clic en el botón de inicio de sesión
    And   el usuario hace clic en el botón de inicio de sesión
    And   el usuario hace clic en el botón de inicio de sesión
    Then  el usuario debería ver el mensaje de Superaste el número de intentos
    And   el usuario hace clic en el botón de inicio de sesión
    Then  el usuario visualiza el mensaje de bloqueo temporal
    And   el usuario hace clic en el botón Cambiar contraseña
    And   el usuario hace click en el boton "Enviar correo"
    Then  el usuario debería ver el mensaje de confirmación de envio de correo para generar tu contraseña
    And   el usuario ingresa a su bandeja de entrada Outlook
    And   el usuario búsca el último correo con el asunto "AFP Integra - Generación de contraseña"
    And   el usuario hace click al enlace de Generación de contraseña
    And   el usuario cierra el mensaje informativo
    And   el usuario ingresa una nueva contraseña "<Nueva Contraseña>"
    And   el usuario hace clic en el siguiente
    Then  el usuario debería ver el mensaje de verificación "¡Estupendo!"
    When  el usuario selecciona el tipo de documento "<Tipo Documento>"
    And   el usuario ingresa el nombre de usuario "<Número Documento>"
    And   el usuario ingresa la contraseña "<Nueva Contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
    And el usuario hace clic en Ingresar del OnBoarding
    Then  el usuario valida el mensaje de bienvenida

    @CP0029_Cambiar_Contraseña_Bloqueo_Usuario @CP0029
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Nueva Contraseña |
      | CP0029         | DNI            | 21535926         | Cercania2024     |

  #escenario ejecución exitosa - Irvin
  @Escenario6 @CambioAlternativo @Happy
  Scenario Outline: <Caso de Prueba> - El usuario con tipo de documento "<Tipo Documento>" cambia la contraseña desde la pagina principal AFP Integra
    Given que el usuario está en la página principal
    And   el usuario acepta el cookis
    When   el usuario hace clic en la opción Crear o recuperar contraseña
    And   el usuario hace clic en el botón Cambiar contraseña desde pagina principal
    And   el usuario selecciona el tipo de documento "<Tipo Documento>"
    And   el usuario ingresa el nombre de usuario "<Número Documento>"
    And   el usuario hace clic en el siguiente botón
    And   el usuario hace click en el boton "Enviar correo"
    Then  el usuario debería ver el mensaje de confirmación de envio de correo para generar tu contraseña
    And   el usuario ingresa a su bandeja de entrada Outlook
    And   el usuario búsca el último correo con el asunto "AFP Integra - Generación de contraseña"
    And   el usuario hace click al enlace de Generación de contraseña
    And   el usuario cierra el mensaje informativo
    And   el usuario ingresa una nueva contraseña "<Nueva Contraseña>"
    And   el usuario hace clic en el siguiente
    Then  el usuario debería ver el mensaje de verificación "¡Estupendo!"
    When  el usuario abre la página de inicio de sesión para probar el cambio de contraseña
    And   el usuario selecciona el tipo de documento "<Tipo Documento>"
    And   el usuario ingresa el nombre de usuario "<Número Documento>"
    And   el usuario ingresa la contraseña "<Nueva Contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
    And el usuario hace clic en Ingresar del OnBoarding
    Then  el usuario valida el mensaje de bienvenida
    @CP0030_Cambiar_Contrasena_DNI_Desde_Pagina_Inicio @CP0030
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Nueva Contraseña |
      | CP0030         | DNI            | 21535926         | Cercania2024     |

    @CP0031_Cambiar_Contrasena_CE_Desde_Pagina_Inicio @CP0031
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Nueva Contraseña |
      | CP0031         | CE             | 001108718        | Cercania2024     |

    @CP0032_Cambiar_Contrasena_PAS_Desde_Pagina_Inicio @CP0032
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Nueva Contraseña |
      | CP0032         | PAS            | D588394          | Cercania2024     |

    @CP0033_Cambiar_Contrasena_PTP_Desde_Pagina_Inicio @CP0033
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Nueva Contraseña |
      | CP0033         | PTP            | 85808405         | Cercania2024     |

    @CP0034_Cambiar_Contrasena_CRE_Desde_Pagina_Inicio @CP0034
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Nueva Contraseña |
      | CP0034         | CRE            | 09783628         | Cercania2024     |

    @CP0035_Cambiar_Contrasena_CIE_Desde_Pagina_Inicio @CP0035
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Nueva Contraseña |
      | CP0035         | CIE            | 013356551        | Cercania2024     |
     # | CP0035         | CIE            | 0962710232       | Cercania2024     |

    @CP0036_Cambiar_Contrasena_CSR_Desde_Pagina_Inicio @CP0036
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Nueva Contraseña |
      | CP0036         | CSR            | 742402050        | Cercania2024     |

    @CP0037_Cambiar_Contrasena_CPP_Desde_Pagina_Inicio @CP0037
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Nueva Contraseña |
      | CP0037         | CPP            | 1234567890       | Cercania2024     |

    @CP0038_Cambiar_Contrasena_CIA_Desde_Pagina_Inicio @CP0038
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Nueva Contraseña |
      | CP0038         | CIA            | 72777884         | Cercania2024     |

    @CP0039_Cambiar_Contrasena_CFA_Desde_Pagina_Inicio @CP0039
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Nueva Contraseña |
      | CP0039         | CFA            | 31974330         | Cercania2024     |


  @Escenario7 @Unhappy
  Scenario Outline: <Caso de Prueba> - El usuario verifica modal Actualización disponible solo desde celular
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona la opción de ¿Olvidaste tu contraseña?
    And   el usuario selecciona tipo documento "<Tipo Documento>" e ingresa número documento "<Número Documento>"
    And   el usuario hace clic en el siguiente botón
    And el usuario hace click en el link: No es mi correo, mostrar otro metodo
    And el usuario hace click en el link: ¿No son tus datos? Actualízalos
    Then el usaurio valida el mensaje "Actualización disponible solo desde celular"

    @CP0125
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento |
      | CP0125         | DNI            | 00797231         |
