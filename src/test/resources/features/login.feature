@inicioSesion @web
Feature: Iniciar sesión en la aplicación web

  @esc01 @happy
  Scenario Outline: "<casoPrueba>" El usuario inicia sesión con credenciales válidas
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona el tipo de documento "<tipoDocumento>"
    And   el usuario ingresa el nombre de usuario "<usuario>"
    And   el usuario ingresa la contraseña "<contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
    Then  el usuario debería ver el mensaje de "<mensaje>"


    Examples:
      | casoPrueba | tipoDocumento | usuario    | contraseña   | mensaje                         |
      | CP01       | DNI           | 72159283   | Cercania2000 | Bienvenido a tu Agencia Digital |
    #   | CP01       | DNI           | 72159283   | Cercania2024 | Bienvenido a tu Agencia Digital |
    #  | CP02       | CE            | 001108718  | Cercania2021 | Bienvenido a tu Agencia Digital |
    #  | CP03       | PAS           | D588394    | Cercania2024 | Bienvenido a tu Agencia Digital |
    #  | CP04       | PTP           | 85808405   | Cercania2024 | Bienvenido a tu Agencia Digital |
    #  | CP05       | CRE           | 09783628   | Cercania2024 | Bienvenida a tu Agencia Digital |
    #  | CP06       | CIE           | 0962710232 | Cercania2024 | Bienvenida a tu Agencia Digital |
#      | CP07       | CSR           | 742402050  | Cercania2024 | Bienvenido a tu Agencia Digital |
#      | CP08       | CPP           | 1234567890 | Cercania2024 | Bienvenido a tu Agencia Digital |
#      | CP09       | CIA           | 72777884   | Cercania2024 | Bienvenido a tu Agencia Digital |
#      | CP10       | CFA           | 31974330   | Cercania2024 | Bienvenido a tu Agencia Digital |
      #| CP01       | DNI           | 6636861   | Cercania2024 | Bienvenido a tu Agencia Digital |

  @unhappy @login @esc02
  Scenario Outline: El usuario no puede iniciar sesión por el usuario incompleto
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona el tipo de documento "<tipoDocumento>"
    And   el usuario ingresa el nombre de usuario "<usuario>"
    Then  el usuario debería ver el mensaje de campo user incompleto "<mensaje>"

    Examples:
      | casoPrueba | tipoDocumento | usuario | mensaje               |
      | CP11       | DNI           | 71      | No es un campo valido |


  @unhappy @login @esc03
  Scenario Outline: El usuario no puede iniciar sesión porque el usuario es inválido
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona el tipo de documento "<tipoDocumento>"
    And   el usuario ingresa el nombre de usuario "<usuario>"
    And   el usuario ingresa la contraseña "<contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
    Then  el usuario debería ver el mensaje de campo user inválido "<mensaje>"

    Examples:
      | casoPrueba | tipoDocumento | usuario   | contraseña   | mensaje                                                                                    |
      | CP12       | CE            | 001108710 | Cercania2021 | Puede que no hayas ingresado correctamente tus datos o que no seas cliente de AFP Integra. |

  @unhappy @login @esc04
  Scenario Outline: El usuario no puede iniciar sesión porque la contraseña es incompleta
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona el tipo de documento "<tipoDocumento>"
    And   el usuario ingresa el nombre de usuario "<usuario>"
    And   el usuario ingresa la contraseña "<contraseña>"
    Then  el usuario debería ver el mensaje de campo password incompleta "<mensaje>"

    Examples:
      | casoPrueba | tipoDocumento | usuario | contraseña | mensaje                        |
      | CP13       | PAS           | D588394 | Cercan     | Debe ingresar mínimo 8 dígitos |

  @unhappy @login @esc05
  Scenario Outline: El usuario no puede iniciar sesión porque la contraseña es inválida
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona el tipo de documento "<tipoDocumento>"
    And   el usuario ingresa el nombre de usuario "<usuario>"
    And   el usuario ingresa la contraseña "<contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
    Then  el usuario debería ver el mensaje de campo password inválida "<mensaje>"

    Examples:
      | casoPrueba | tipoDocumento | usuario  | contraseña   | mensaje                                                 |
      | CP14       | CIA           | 72777884 | Cercania2020 | Tienes dos (2) intentos más para ingresar tu contraseña |
