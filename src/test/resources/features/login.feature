@inicioSesion @all
Feature: Iniciar sesión en la aplicación web
  Como usuario de la aplicación web
  Quiero iniciar sesión con mis credenciales válidas
  Para acceder a mi Agencia Digital

  @Escenario1 @CredencialesValidas @Happy
  Scenario Outline: <Caso de Prueba> - El usuario inicia sesión con tipo documento "<Tipo Documento>" con credenciales válidas
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona el tipo de documento "<Tipo Documento>"
    And   el usuario ingresa el número de documento "<Número Documento>" y contraseña "<Contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
    And   el usuario cierra va ventana modal informativa
    Then  el usuario valida el mensaje de bienvenida

    @CP0001_Iniciar_Sesión_DNI @CP0001
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   |
      | CP0001         | DNI            | 72159283         | Cercania2024 |

    @CP0002_Iniciar_Sesión_CE @CP0002
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   |
      | CP0002         | CE             | 001108718        | Cercania2024 |

    @CP0003_Iniciar_Sesión_PAS @CP0003
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   |
      | CP0003         | PAS            | D588394          | Cercania2024 |

    @CP0004_Iniciar_Sesión_PTP @CP0004
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   |
      | CP0004         | PTP            | 85808405         | Cercania2024 |

    @CP0005_Iniciar_Sesión_CRE @CP0005
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   |
      | CP0005         | CRE            | 09783628         | Cercania2024 |

    @CP0006_Iniciar_Sesión_CIE @CP0006
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   |
      | CP0006         | CIE            | 013356551       | Cercania2024 |
    #  | CP0006         | CIE            | 0962710232       | Cercania2024 |

    @CP0007_Iniciar_Sesión_CSR @CP0007
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   |
      | CP0007         | CSR            | 742402050        | Cercania2024 |

    @CP0008_Iniciar_Sesión_CPP @CP0008
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   |
      | CP0008         | CPP            | 1234567890       | Cercania2024 |

    @CP0009_Iniciar_Sesión_CIA @CP0009
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   |
      | CP0009         | CIA            | 72777884         | Cercania2024 |

    @CP0010_Iniciar_Sesión_CFA @CP0010
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   |
      | CP0010         | CFA            | 31974330         | Cercania2024 |

  @Escenario2 @NumeroDocIncompletoIniciarSesion @UnHappy
  Scenario Outline: <Caso de Prueba> - El usuario no puede iniciar sesión por número de documento incompleto
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona el tipo de documento "<Tipo Documento>"
    And   el usuario ingresa el número de documento "<Número Documento>" y contraseña ""
    Then  el usuario debería ver el mensaje de campo user incompleto "No es un campo valido"

    @CP0011_Iniciar_Sesión_NroDoc_Incompleto @CP0011
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento |
      | CP0011         | DNI            | 71               |

  @Escenario3 @UsuarioInvalido @UnHappy
  Scenario Outline: <Caso de Prueba> - El usuario no puede iniciar sesión porque el usuario es inválido
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona el tipo de documento "<Tipo Documento>"
    And   el usuario ingresa el número de documento "<Número Documento>" y contraseña "<Contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
    Then  el usuario debería ver el mensaje de campo user inválido "Puede que no hayas ingresado correctamente tus datos o que no seas cliente de AFP Integra."

    @CP0012_Iniciar_Sesión_Usuario_Inválido @CP0012
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   |
      | CP0012         | CE             | 001108718        | CercaniaXXXX |

  @Escenario4 @ContraseñaIncompleta @UnHappy
  Scenario Outline: <Caso de Prueba> - El usuario no puede iniciar sesión porque la contraseña es incompleta
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona el tipo de documento "<Tipo Documento>"
    And   el usuario ingresa el número de documento "<Número Documento>" y contraseña "<Contraseña>"
    Then  el usuario debería ver el mensaje de campo password incompleta "Debe ingresar mínimo 8 dígitos"

    @CP0013_Iniciar_Sesión_Contraseña_Incompleta @CP0013
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña |
      | CP0013         | PAS            | D588394          | Cercan     |

  @Escenario5 @ContraseñaInvalida @UnHappy
  Scenario Outline: <Caso de Prueba> - El usuario no puede iniciar sesión porque la contraseña es inválida
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona el tipo de documento "<Tipo Documento>"
    And   el usuario ingresa el número de documento "<Número Documento>" y contraseña "<Contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
    Then  el usuario debe ver mensaje de contraseña inválida

    @CP0014_Iniciar_Sesión_Contraseña_Inválida @CP0014
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   |
      | CP0014         | DNI            | 45661984         | Cercania2020 |

  @Escenario6 @UsuarioNoRegistrado @UnHappy
  Scenario Outline: <Caso de Prueba> - El usuario no se encuentra registrado
    Given que el usuario está en la página de inicio de sesión
    When   el usuario selecciona el tipo de documento "<Tipo Documento>"
    And   el usuario ingresa el número de documento "<Número Documento>" y contraseña "<Contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
    Then  el usuario debería ver el mensaje de datos incorrectos o no es cliente de AFP Integra

    @CP0015_Iniciar_Sesión_Usuario_No_Registrado @CP0015
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña |
      | CP0015         | DNI            | 99999999         | abc123123  |