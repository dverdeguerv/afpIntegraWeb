@AportesVoluntarios @all
Feature: Aportes Voluntarios
  Como un usuario registrado
  Quiero abrir una cuenta de aportes voluntarios y realizar depósitos
  Para gestión de ahorros
#Ejecución exitosa en Azure - Irvin
  @Escenario1 @SinFinPrevisional @Happy
  Scenario Outline: <Caso de Prueba> - El usuario abre una cuenta de aportes voluntarios sin fin previsional de tipo "<tipo fondo>"
    Given que el usuario está en la página de inicio de sesión
    When el usuario selecciona el tipo de documento "<Tipo Documento>"
    And  el usuario ingresa el número de documento "<Número Documento>" y contraseña "<Contraseña>"
    And  el usuario hace clic en el botón de inicio de sesión
    And el usuario hace clic en Ingresar del OnBoarding
    Then el usuario valida el mensaje de bienvenida
    And  el usuario cierra va ventana modal informativa
    And  el usuario hace clic en el botón Mis trámites del menu
    And  el usuario selecciona la opción Abre o deposita a tu cuenta de Aportes Voluntarios
    And  el usuario hace clic a Empecemos
    And  el usuario selecciona Abrir Una Cuenta "Con Aportes Voluntarios Sin Fin Previsional"
    And  el usuario hace clic en Continuar
    And  el usuario elige el tipo de fondo "<tipo fondo>"
    When el usuario hace clic en Abrir Cuenta
    Then el usuario valida que la cuenta se haya creado correctamente

    @CP0084_Abrir_Cuenta_Sin_Fin_Prevision_Fondo1 @CP0084
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | tipo fondo |
      | CP0084         | DNI            | 40038791         | Cercania2024 | Fondo 1    |

    @CP0085_Abrir_Cuenta_Sin_Fin_Prevision_Fondo2 @CP0085
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | tipo fondo |
      | CP0085         | DNI            | 44189028         | Cercania2024 | Fondo 2    |

    @CP0086_Abrir_Cuenta_Sin_Fin_Prevision_Fondo3 @CP0086
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | tipo fondo |
      | CP0086         | DNI            | 08037123         | Cercania2024 | Fondo 3    |

#Ejecución exitosa en Azure - Irvin
  @Escenario2 @ConFinPrevisional @Happy
  Scenario Outline: <Caso de Prueba> - El usuario abre una cuenta de aportes voluntarios con fin previsional de tipo "<tipo fondo>"
    Given que el usuario está en la página de inicio de sesión
    When el usuario selecciona el tipo de documento "<Tipo Documento>"
    And  el usuario ingresa el número de documento "<Número Documento>" y contraseña "<Contraseña>"
    And  el usuario hace clic en el botón de inicio de sesión
    And el usuario hace clic en Ingresar del OnBoarding
    Then el usuario valida el mensaje de bienvenida
    And  el usuario cierra va ventana modal informativa
    And  el usuario hace clic en el botón Mis trámites del menu
    And  el usuario selecciona la opción Abre o deposita a tu cuenta de Aportes Voluntarios
    And  el usuario hace clic a Empecemos
    And  el usuario selecciona Abrir Una Cuenta "Con Aportes Voluntarios Con Fin Previsional"
    And  el usuario hace clic en Continuar
    And  el usuario elige el tipo de fondo "<tipo fondo>"
    When el usuario hace clic en Abrir Cuenta
    Then el usuario valida que la cuenta se haya creado correctamente

    @CP0087_Abrir_Cuenta_Con_Fin_Prevision_Fondo1 @CP0087
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | tipo fondo |
      | CP0087         | CIA            | 72777884         | Cercania2024 | Fondo 1    |

    @CP0088_Abrir_Cuenta_Con_Fin_Prevision_Fondo2 @CP0088
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | tipo fondo |
      | CP0088         | DNI            | 47272121         | Cercania2024 | Fondo 2    |

    @CP0089_Abrir_Cuenta_Con_Fin_Prevision_Fondo3 @CP0089
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | tipo fondo |
      | CP0089         | DNI            | 32736818         | Cercania2024 | Fondo 3    |

#Ejecución exitosa en Azure - Irvin
  @Escenario3 @SinFinPrevisional @Alternativo @Happy
  Scenario Outline: <Caso de Prueba> - El usuario desde la pagina AFP Integra abre una cuenta de aportes voluntarios sin fin previsional de tipo "<tipo fondo>"
    Given que el usuario está en la página principal
    And   el usuario acepta el cookis
    When  el usuario hace la búsqueda de Abrir una cuenta de Aportes Aporte Voluntarios
    And  el usuario hace clic en la opción Abrir una cuenta de Aportes Aporte Voluntarios
    And  el usuario hace clic en el botón iniciar trámite
    When el usuario selecciona el tipo de documento "<Tipo Documento>"
    And  el usuario ingresa el número de documento "<Número Documento>" y contraseña "<Contraseña>"
    And  el usuario hace clic en el botón de inicio de sesión
    And el usuario hace clic en Ingresar del OnBoarding
    And  el usuario hace clic a Empecemos
    And  el usuario selecciona Abrir Una Cuenta "Con Aportes Voluntarios Sin Fin Previsional"
    And  el usuario hace clic en Continuar
    And  el usuario elige el tipo de fondo "<tipo fondo>"
    When el usuario hace clic en Abrir Cuenta
    Then el usuario valida que la cuenta se haya creado correctamente

    @CP0090_Abrir_Cuenta_Sin_Fin_Prevision_Alternativo_Fondo1 @CP0090
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | tipo fondo |
      | CP0090         | DNI            | 01770753         | Cercania2024 | Fondo 1    |

    @CP0091_Abrir_Cuenta_Sin_Fin_Prevision_Alternativo_Fondo2 @CP0091
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | tipo fondo |
      | CP0091         | DNI            | 71122150         | Cercania2024 | Fondo 2    |

    @CP0092_Abrir_Cuenta_Sin_Fin_Prevision_Alternativo_Fondo3 @CP0092
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | tipo fondo |
      | CP0092         | DNI            | 15862996         | Cercania2024 | Fondo 3    |

  #Ejecución exitosa en Azure - Irvin  #primero pasa el proceso y segunda vez mensaje que ya esta en proceso
  @Escenario4 @SolicitudProceso @Unhappy
  Scenario Outline: <Caso de Prueba> - El usuario crea solicitud de aportes voluntarios y validar que ya tiene solicitud en proceso
    Given que el usuario está en la página de inicio de sesión
    When el usuario selecciona el tipo de documento "<Tipo Documento>"
    And  el usuario ingresa el número de documento "<Número Documento>" y contraseña "<Contraseña>"
    And  el usuario hace clic en el botón de inicio de sesión
    And el usuario hace clic en Ingresar del OnBoarding
    Then el usuario valida el mensaje de bienvenida
    And  el usuario cierra va ventana modal informativa
    And  el usuario hace clic en el botón Mis trámites del menu
    And  el usuario selecciona la opción Abre o deposita a tu cuenta de Aportes Voluntarios
    And  el usuario hace clic a Empecemos
    And  el usuario selecciona Abrir Una Cuenta "Con Aportes Voluntarios Sin Fin Previsional"
    And  el usuario hace clic en Continuar
    And  el usuario elige el tipo de fondo "<tipo fondo>"
    When el usuario hace clic en Abrir Cuenta
    And  el usuario hace clic en Ir al inicio
    And  el usuario hace clic en el botón Mis trámites del menu
    And  el usuario selecciona la opción Abre o deposita a tu cuenta de Aportes Voluntarios
    And  el usuario hace clic a Empecemos
    And  el usuario selecciona Abrir Una Cuenta "Con Aportes Voluntarios Sin Fin Previsional"
    And  el usuario hace clic en Continuar
    And  el usuario elige el tipo de fondo "<tipo fondo>"
    When el usuario hace clic en Abrir Cuenta
    Then el usuario valida que tiene solicitud de aportes voluntarios en proceso

    @CP0093_Solicitud_En_Proceso_Sin_Fin_Prevision @CP0093
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | tipo fondo |
      | CP0093         | DNI            | 01700842         | Cercania2024 | Fondo 1    |

    #deposito bloqueado
  @Escenario5 @SinFinPrevisional @Deposito
  Scenario Outline: <Caso de Prueba> - El usuario abre una cuenta de aportes voluntarios SFP de tipo "<tipo fondo>" y realiza un deposito único con la entidad bancaria "<banco>"
    Given que el usuario está en la página de inicio de sesión
    When el usuario selecciona el tipo de documento "<tipo documento>"
    And  el usuario ingresa el nombre de usuario "<usuario>"
    And  el usuario ingresa la contraseña "<contraseña>"
    And  el usuario hace clic en el botón de inicio de sesión
    And el usuario hace clic en Ingresar del OnBoarding
    And  el usuario cierra va ventana modal informativa
    And  el usuario hace clic en el botón Mis trámites del menu
    And  el usuario selecciona la opción Abre o deposita a tu cuenta de Aportes Voluntarios
    And  el usuario hace clic a Empecemos
    And  el usuario selecciona Abrir Una Cuenta "Con Aportes Voluntarios Sin Fin Previsional"
    And  el usuario hace clic en Continuar
    And  el usuario elige el tipo de fondo "<tipo fondo>"
    When el usuario hace clic en Abrir Cuenta
    Then el usuario valida que la cuenta se haya creado correctamente
    And  el usuario hace clic en Realizar depósito
    And  el usuario elige el tipo de deposito "Depósito único"
 #   And  el usuario elige el tipo de deposito "Depósito recurrente"
    And  el usuario elige el banco "<banco>"
    And  el usuario ingresa el monto que desea aportar de "<monto>" soles
    And  el usuario hace clic en Continuar para depositar
    And  el usuario selecciona "<pais>" como país donde vive actualmente y el número de nit "<nit>" si se requiera
    And  el usuario selecciona "<pais operaciones>" como país de origen del dinero que usará para sus operaciones
    And  el usuario selecciona "<origen del dinero>" como origen del dinero
    And  el usuario marca el check de nacionalidad americana si tiene documento fiscal de EEUU "<documento fiscal EEUU>"
    And  el usuario marca el check de Ha sido investigado si tiene algún delito y lo detalla "<detalle delito>"
    And  el usuario marca el check de Acepto que la información es Confidencial "<acepta info confidencial>"
    And  el usuario marca "<acepta mas info>" en el check de Me gustaría recibir más información sobre oportunidades de ahorro

    @CP0110
    Examples:
      | Caso de Prueba | tipo documento | usuario  | contraseña   | tipo fondo | banco | monto | pais | nit | pais operaciones | origen del dinero                                                                         | documento fiscal EEUU | detalle delito | acepta info confidencial | acepta mas info |
      | CP0110         | CIA            | 72777884 | Cercania2024 | Fondo 3    | Yape  | 100   | PERÚ |     | PERÚ             | Otros (especificar) - BBVA, Prestación de servicios - bcp, Venta de propiedad - interbank |                       |                |                          |                 |
    # |CP05| CIA            | 72777884 | Cercania2024 | Fondo 3    | BCP        | 100   | PERÚ    |      | PERÚ             | Otros (especificar) - BBVA, Prestación de servicios - bcp, Venta de propiedad - interbank |                      |                |                          |                 |
    # | CP06           | CIA            | 72777884 | Cercania2024 | Fondo 3    | Interbank | 100   | ZAMBIA | 9999 | CHILE            | Otros (especificar) - BBVA, Prestación de servicios - bcp, Venta de propiedad - interbank | 999999                | delito         | Si                       | Si              |
    # |CP07| CIA            | 72777884 | Cercania2024 | Fondo 3    | Scotiabank | 100   | PERÚ    |      | PERÚ             | Otros (especificar) - BBVA, Prestación de servicios - bcp, Venta de propiedad - interbank |                      |                |                          |                 |
    # |CP08| CIA            | 72777884 | Cercania2024 | Fondo 3    | BBVA       | 100   | PERÚ    |      | PERÚ             | Otros (especificar) - BBVA, Prestación de servicios - bcp, Venta de propiedad - interbank |                      |                |                          |                 |



