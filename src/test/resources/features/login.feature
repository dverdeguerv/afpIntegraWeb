@inicioSesion @web
Feature: Iniciar sesión en la aplicación web
  Como usuario de la aplicación web
  Quiero iniciar sesión con mis credenciales válidas
  Para acceder a mi Agencia Digital

  @esc01 @happy
  Scenario Outline: "<casoPrueba>" El usuario inicia sesión con credenciales válidas
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona el tipo de documento "<tipoDocumento>"
    And   el usuario ingresa el nombre de usuario "<usuario>"
    And   el usuario ingresa la contraseña "<contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
    And   el usuario cierra va ventana modal informativa
    Then  el usuario debería ver el mensaje de "Bienvenido a tu Agencia Digital"

    Examples:
      | casoPrueba | tipoDocumento | usuario    | contraseña   |
      | CP01       | DNI           | 72159283   | Cercania2024 |
    #  | CP01      | DNI           | 72159283   | Cercania2024 |
    #  | CP02       | CE            | 001108718  | Cercania2025 |
    #  | CP03       | PAS           | D588394    | Cercania2024 |
    #  | CP04       | PTP           | 85808405   | Cercania2024 |
    #  | CP05       | CRE           | 09783628   | Cercania2024 |
    #  | CP06       | CIE           | 0962710232 | Cercania2024 |
#      | CP07       | CSR           | 742402050  | Cercania2024 |
#      | CP08       | CPP           | 1234567890 | Cercania2024 |
#      | CP09       | CIA           | 72777884   | Cercania2024 |
#      | CP10       | CFA           | 31974330   | Cercania2024 |
      #| CP01       | DNI           | 6636861   | Cercania2024 |

  @unhappy @login @esc02
  Scenario Outline: El usuario no puede iniciar sesión por el usuario incompleto
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona el tipo de documento "<tipoDocumento>"
    And   el usuario ingresa el nombre de usuario "<usuario>"
    Then  el usuario debería ver el mensaje de campo user incompleto "No es un campo valido"

    Examples:
      | casoPrueba | tipoDocumento | usuario |
      | CP11       | DNI           | 71      |


  @unhappy @login @esc03
  Scenario Outline: El usuario no puede iniciar sesión porque el usuario es inválido
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona el tipo de documento "<tipoDocumento>"
    And   el usuario ingresa el nombre de usuario "<usuario>"
    And   el usuario ingresa la contraseña "<contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
    Then  el usuario debería ver el mensaje de campo user inválido "Puede que no hayas ingresado correctamente tus datos o que no seas cliente de AFP Integra."

    Examples:
      | casoPrueba | tipoDocumento | usuario   | contraseña   |
      | CP12       | CE            | 001108710 | Cercania2021 |

  @unhappy @login @esc04
  Scenario Outline: El usuario no puede iniciar sesión porque la contraseña es incompleta
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona el tipo de documento "<tipoDocumento>"
    And   el usuario ingresa el nombre de usuario "<usuario>"
    And   el usuario ingresa la contraseña "<contraseña>"
    Then  el usuario debería ver el mensaje de campo password incompleta "Debe ingresar mínimo 8 dígitos"

    Examples:
      | casoPrueba | tipoDocumento | usuario | contraseña |
      | CP13       | PAS           | D588394 | Cercan     |

  @unhappy @login @esc05
  Scenario Outline: El usuario no puede iniciar sesión porque la contraseña es inválida
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona el tipo de documento "<tipoDocumento>"
    And   el usuario ingresa el nombre de usuario "<usuario>"
    And   el usuario ingresa la contraseña "<contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
    Then  el usuario debería ver el mensaje de campo password inválida "Tienes dos (2) intentos más para ingresar tu contraseña"

    Examples:
      | casoPrueba | tipoDocumento | usuario  | contraseña   |
      | CP14       | CIA           | 72777884 | Cercania2020 |
