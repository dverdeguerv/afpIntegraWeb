@CambioFondoAportes @all
Feature: Cambio de Fondos
  Como usuario de la Agencia Digital
  Quiero cambiar mis fondos de pensión y aportes voluntarios
  Para gestionar mejor mis inversiones y ahorros

  @Escenario1 @CambioFondo @Happy
  Scenario Outline: <Caso de Prueba> - El usuario realiza un cambio de su fondo <texto_auxiliar> exitoso
    Given que el usuario está en la página de inicio de sesión
    When   el usuario selecciona el tipo de documento "<Tipo Documento>"
    And   el usuario ingresa el número de documento "<Número Documento>" y contraseña "<Contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
    And el usuario hace clic en Ingresar del OnBoarding
    And   el usuario cierra va ventana modal informativa
    Then  el usuario valida el mensaje de bienvenida
    And   el usuario hace clic en el botón Mis trámites del menu
    And   el usuario hace clic en el botón Cambia tu tipo de fondo
    And   el usaurio hace clic en el botón Sí, empecemos
    And   el usuario elige en tipo de fondo "Tu Fondo de Pensión" el nuevo fondo "<Fondo de Pensión>"
    And   el usuario elige en tipo de fondo "Tu Aporte Voluntario con Fin Previsional" el nuevo fondo "<Aporte con Fin Previsional>"
    And   el usuario elige en tipo de fondo "Tu Aporte Voluntario sin Fin Previsional" el nuevo fondo "<Aporte sin Fin Previsional>"
    And   el usuario hace clic en el botón Continuar
    Then  el usuario debería ver "Este es el resumen de tu solicitud" en la página
    And   el usuario acepta los términos y condiciones
    And   el usuario hace clic en el botón Continuar para enviar código de seguridad
    And   el usuario ingresa a su bandeja de entrada Outlook
    And   el usuario búsca el último correo con el asunto "AFP Integra - Código de Seguridad para Cambio de Fondo"
    And   el usuario obtiene un código de seguridad
    And   el usuario ingresa el código de seguridad obtenido
    # When  el usuario hace clic en Confirmar Retiro
  #  Then  el usuario debería ver el siguiente mensaje de confirmación: "Cambio de fondo exitoso"
    @CP0040_Cambiar_Fondo_Fondo1 @CP0040
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | Fondo de Pensión | Aporte con Fin Previsional | Aporte sin Fin Previsional | texto_auxiliar                  |
      | CP0040         | CSR            | 742402050        | Cercania2024 | Fondo 1          |                            |                            | a su Fondo de pensión a Fondo 1 |

    @CP0041_Cambiar_Fondo_Fondo2_AporteConFin_Fondo1 @CP0041
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | Fondo de Pensión | Aporte con Fin Previsional | Aporte sin Fin Previsional | texto_auxiliar                                                            |
      | CP0041         | DNI            | 23471768         | Cercania2024 | Fondo 2          | Fondo 1                    |                            | a su fondo de pensión a Fondo 2 y su Aporte con fin previsional a Fondo 1 |

    @CP0042_Cambiar_Fondo_Fondo3_AporteSinFin_Fondo2 @CP0042
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | Fondo de Pensión | Aporte con Fin Previsional | Aporte sin Fin Previsional | texto_auxiliar                                                            |
      | CP0042         | DNI            | 42282317         | Cercania2024 | Fondo 3          |                            | Fondo 2                    | a su fondo de pensión a Fondo 3 y su Aporte sin fin previsional a Fondo 2 |

    @CP0043_Cambiar_AporteConFin_Fondo3 @CP0043
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | Fondo de Pensión | Aporte con Fin Previsional | Aporte sin Fin Previsional | texto_auxiliar                            |
      | CP0043         | CSR            | 742402050        | Cercania2024 |                  | Fondo 3                    |                            | a su Aporte con fin previsional a Fondo 3 |

    @CP0044_Cambiar_AporteSinFin_Fondo1 @CP0044
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | Fondo de Pensión | Aporte con Fin Previsional | Aporte sin Fin Previsional | texto_auxiliar                            |
      | CP0044         | DNI            | 23471768         | Cercania2024 |                  |                            | Fondo 1                    | a su Aporte sin fin previsional a Fondo 1 |

    @CP0045_Cambiar_Fondo_Fondo1_AporteConFin_Fondo2_AporteSinFin_Fondo3 @CP0045
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | Fondo de Pensión | Aporte con Fin Previsional | Aporte sin Fin Previsional | texto_auxiliar                                                                                                     |
      | CP0045         | DNI            | 42282317         | Cercania2024 | Fondo 1          | Fondo 2                    | Fondo 3                    | a su Fondo de pensión a Fondo 1, su Aporte con fin previsional a Fondo 2 y su Aporte sin fin previsional a Fondo 3 |


  @Escenario2 @SolicitudProceso @UnHappy
  Scenario Outline: <Caso de Prueba> - El usuario valida mensaje que tiene una solicitud de cambio de fondo en proceso
    Given que el usuario está en la página de inicio de sesión
    When   el usuario selecciona el tipo de documento "<Tipo Documento>"
    And   el usuario ingresa el número de documento "<Número Documento>" y contraseña "<Contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
    And el usuario hace clic en Ingresar del OnBoarding
    And   el usuario cierra va ventana modal informativa
    Then  el usuario valida el mensaje de bienvenida
    And   el usuario hace clic en el botón Mis trámites del menu
    And   el usuario hace clic en el botón Cambia tu tipo de fondo
    And   el usaurio hace clic en el botón Sí, empecemos
    Then  el usuario valida el mensaje "Actualmente no puedes cambiarte de fondo, ya que está en proceso"

    @CP0046_Validar_Solicitud_Cambio_De_Fondo_En_Proceso @CP0046
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   |
      | CP0046         | DNI            | 72159283         | Cercania2024 |

    # usuario mayor de 60años
    # validar en sus datos personales que tenga mayor a 60 (consultar si es mayor o mayor igual)
    # validar que el historial de cambio de fondo esté en estado [Automatico]

  # AFILIADO RECIENTE MENOS A 3 MESES
  # EL FONDO SE VISUALIZA EN EL DASHBOARD
  # usuario

#escenario alternativo falta implementar (cambio tipo de fondo esta bloqueado en boton si empecemos)
  @Escenario3 @CambioAlternativo @Happy
  Scenario Outline: <Caso de Prueba> - El usuario realiza un cambio de su fondo de pensiones desde la página principal con exito
    Given que el usuario está en la página principal
    And   el usuario acepta el cookis
    And   el usuario hace clic en la opción Cambiar tu Tipo de Fondo
    And   el usuario hace clic en el botón iniciar trámite
    When   el usuario selecciona el tipo de documento "<Tipo Documento>"
    And   el usuario ingresa el número de documento "<Número Documento>" y contraseña "<Contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
    And el usuario hace clic en Ingresar del OnBoarding
    And   el usaurio hace clic en el botón Sí, empecemos
    And   el usuario elige en tipo de fondo "Tu Fondo de Pensión" el nuevo fondo "<fondo de pensión>"
    And   el usuario elige en tipo de fondo "Tu Aporte Voluntario con Fin Previsional" el nuevo fondo "<aporte voluntario con fin previsional>"
    And   el usuario elige en tipo de fondo "Tu Aporte Voluntario sin Fin Previsional" el nuevo fondo "<aporte voluntario sin fin previsional>"
    And   el usuario hace clic en el botón Continuar
    Then  el usuario debería ver "Este es el resumen de tu solicitud" en la página
    And   el usuario acepta los términos y condiciones
    And   el usuario hace clic en el botón Continuar para enviar código de seguridad
    And   el usuario ingresa a su bandeja de entrada Outlook
    And   el usuario búsca el último correo con el asunto "AFP Integra - Código de Seguridad para Cambio de Fondo"
    And   el usuario obtiene un código de seguridad
    And   el usuario ingresa el código de seguridad obtenido
 #   When  el usuario hace clic en Confirmar Retiro
 #  Then  el usuario debería ver el siguiente mensaje de confirmación: "Cambio de fondo exitoso"

    @CP0047_Cambiar_Fondo_Desde_Pagina_Principal_Fondo1 @CP0047
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | fondo de pensión | aporte voluntario con fin previsional | aporte voluntario sin fin previsional |
      | CP0047         | DNI            | 41974720         | Cercania2024 | Fondo 1          |                                       |                                       |
