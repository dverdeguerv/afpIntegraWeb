@inicioSesion @all
Feature: Iniciar sesión en la aplicación web
  Como usuario de la aplicación web
  Quiero iniciar sesión con mis credenciales válidas
  Para acceder a mi Agencia Digital

  @Escenario1 @CredencialesValidas @Happy
  Scenario Outline: "<Caso de Prueba>" El usuario inicia sesión con tipo documento "<Tipo Documento>" con credenciales válidas
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona el tipo de documento "<Tipo Documento>"
    And   el usuario ingresa el número de documento "<Número Documento>" y contraseña "<Contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
    And   el usuario cierra va ventana modal informativa
    Then  el usuario valida el mensaje de bienvenida

    @example1
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   |
      | CP01           | DNI            | 72159283         | Cercania2024 |

    @example2
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   |
      | CP02           | CE             | 001108718        | Cercania2024 |

    @example3
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   |
      | CP03           | PAS            | D588394          | Cercania2024 |

    @example4
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   |
      | CP04           | PTP            | 85808405         | Cercania2024 |

    @example5
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   |
      | CP05           | CRE            | 09783628         | Cercania2024 |

    @example6
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   |
      | CP06           | CIE            | 0962710232       | Cercania2024 |

    @example7
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   |
      | CP07           | CSR            | 742402050        | Cercania2024 |

    @example8
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   |
      | CP08           | CPP            | 1234567890       | Cercania2024 |

    @example9
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   |
      | CP09           | CIA            | 72777884         | Cercania2024 |

    @example10
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   |
      | CP10           | CFA            | 31974330         | Cercania2024 |

  @Escenario2 @NumeroDocIncompletoIniciarSesion @UnHappy
  Scenario Outline: "<Caso de Prueba>" El usuario no puede iniciar sesión por el usuario incompleto
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona el tipo de documento "<Tipo Documento>"
    And   el usuario ingresa el número de documento "<Número Documento>" y contraseña ""
    Then  el usuario debería ver el mensaje de campo user incompleto "No es un campo valido"

    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento |
      | CP11           | DNI            | 71               |

  @Escenario3 @UsuarioInvalido @UnHappy
  Scenario Outline: "<Caso de Prueba>" El usuario no puede iniciar sesión porque el usuario es inválido
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona el tipo de documento "<Tipo Documento>"
    And   el usuario ingresa el número de documento "<Número Documento>" y contraseña "<Contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
    Then  el usuario debería ver el mensaje de campo user inválido "Puede que no hayas ingresado correctamente tus datos o que no seas cliente de AFP Integra."

    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   |
      | CP12           | CE             | 001108710        | Cercania2021 |

  @Escenario4 @ContraseñaIncompleta @UnHappy
  Scenario Outline: "<Caso de Prueba>" El usuario no puede iniciar sesión porque la contraseña es incompleta
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona el tipo de documento "<Tipo Documento>"
    And   el usuario ingresa el número de documento "<Número Documento>" y contraseña "<Contraseña>"
    Then  el usuario debería ver el mensaje de campo password incompleta "Debe ingresar mínimo 8 dígitos"

    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña |
      | CP13           | PAS            | D588394          | Cercan     |

  @Escenario5 @ContraseñaInvalida @UnHappy
  Scenario Outline: "<Caso de Prueba>" El usuario no puede iniciar sesión porque la contraseña es inválida
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona el tipo de documento "<Tipo Documento>"
    And   el usuario ingresa el número de documento "<Número Documento>" y contraseña "<Contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
    Then  el usuario debe ver mensaje de contraseña inválida

    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   |
     # | CP14           | CIA            | 72777884 | Cercania2020 |
      | CP14           | DNI            | 45661984         | Cercania2020 |

  @Escenario6 @UsuarioNoRegistrado @UnHappy
  Scenario Outline: "<Caso de prueba>" El usuario no se encuentra registrado
    Given que el usuario está en la página de inicio de sesión
    When   el usuario selecciona el tipo de documento "<Tipo Documento>"
    And   el usuario ingresa el número de documento "<Número Documento>" y contraseña "<Contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
    Then  el usuario debería ver el mensaje de datos incorrectos o no es cliente de AFP Integra

    Examples:
      | Caso de prueba | Tipo Documento | Número Documento | Contraseña |
      | CP15           | DNI            | 99999999         | abc123123  |