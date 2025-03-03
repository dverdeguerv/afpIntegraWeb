@resetPassword
Feature: Cambiar contraseña y validar inicio de sesión en la aplicación web
  Como usuario de la aplicación web
  Quiero cambiar mi contraseña y validar el inicio de sesión
  Para asegurarme de que puedo acceder a mi cuenta de manera segura

  @esc01resetPassword @happy
  Scenario Outline: "<casoPrueba>" El usuario cambia la contraseña y valida el inicio de sesión
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona la opción de ¿Olvidaste tu contraseña?
    And   el usuario selecciona el tipo de documento "<tipoDocumento>"
    And   el usuario ingresa el nombre de usuario "<usuario>"
    And   el usuario hace clic en el siguiente botón
    And   el usuario hace click en el boton "Enviar correo"
    Then  el usuario debería ver el mensaje de confirmación "Te hemos enviado un correo para generar tu contraseña al siguiente correo:"
    When  el usuario abre el enlace en su correo
    And   el usuario ingresa el usuario "<usuarioOutlook>" del correo
    And   el usuario hace clic en el siguiente botón
    And   el usuario ingresa la contraseña "<contraseñaOutlook>" del correo
    And   el usuario hace clic en el siguiente botón
    And   el usuario "Sí" desea recordar la sesión
    And   el usuario busca el correo "AFP Integra - Generación de contraseña"
    And   el usuario ingresa una nueva contraseña "<nuevaContraseña>"
    And   el usuario hace clic en el siguiente
    Then  el usuario debería ver el mensaje de verificación "¡Estupendo!"
    When  el usuario selecciona el tipo de documento "<tipoDocumento>"
    And   el usuario ingresa el nombre de usuario "<usuario>"
    And   el usuario ingresa la contraseña "<contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
    Then  el usuario debería ver el mensaje de "<mensaje>"

    Examples:
      | casoPrueba | tipoDocumento | usuario    | usuarioOutlook                | contraseñaOutlook | nuevaContraseña | mensaje                         | contraseña     |
      | PRUEBA     | DNI           | 07374061   | pruebascalidad.arqti1@sura.pe | 7mbKzo0b7V        | Cercania2099    | Bienvenido a tu Agencia Digital | Cercania2099   |
      | PRUEBA 2   | DNI           | 07186832   | pruebascalidad.arqti1@sura.pe | 7mbKzo0b7V        | Nueva999        | Bienvenido a tu Agencia Digital | Nueva999       |
      | PRUEBA 3   | CE            | 00277579   | pruebascalidad.arqti1@sura.pe | 7mbKzo0b7V        | Nueva123        | Bienvenido a tu Agencia Digital | Nueva123       |
      | CP01       | DNI           | 72159283   | pruebascalidad.arqti1@sura.pe | 7mbKzo0b7V        | Cercania2099    | Bienvenido a tu Agencia Digital | Cercania2099   |
      | CP02       | CE            | 001108718  | pruebascalidad.arqti1@sura.pe | 7mbKzo0b7V        | NuevaClave2110  | Bienvenido a tu Agencia Digital | NuevaClave2110 |
      | CP03       | PAS           | D588394    | pruebascalidad.arqti1@sura.pe | 7mbKzo0b7V        | NuevaClave2140  | Bienvenido a tu Agencia Digital | NuevaClave2140 |
      | CP04       | PTP           | 85808405   | pruebascalidad.arqti1@sura.pe | 7mbKzo0b7V        | NuevaClave2555  | Bienvenido a tu Agencia Digital | NuevaClave2555 |
      | CP05       | CRE           | 09783628   | pruebascalidad.arqti1@sura.pe | 7mbKzo0b7V        | NuevaClave2555  | Bienvenida a tu Agencia Digital | NuevaClave2555 |
      | CP06       | CIE           | 0962710232 | pruebascalidad.arqti1@sura.pe | 7mbKzo0b7V        | NuevaClave0025  | Bienvenida a tu Agencia Digital | NuevaClave0025 |
      | CP07       | CSR           | 742402050  | pruebascalidad.arqti1@sura.pe | 7mbKzo0b7V        | NuevaClave0025  | Bienvenido a tu Agencia Digital | NuevaClave0025 |
      | CP08       | CPP           | 1234567890 | pruebascalidad.arqti1@sura.pe | 7mbKzo0b7V        | NuevaClave0115  | Bienvenido a tu Agencia Digital | NuevaClave0115 |
      | CP09       | CIA           | 72777884   | pruebascalidad.arqti1@sura.pe | 7mbKzo0b7V        | NuevaClave0095  | Bienvenido a tu Agencia Digital | NuevaClave0095 |
      | CP10       | CFA           | 31974330   | pruebascalidad.arqti1@sura.pe | 7mbKzo0b7V        | NuevaClave0095  | Bienvenido a tu Agencia Digital | NuevaClave0095 |

  @esc02resetPassword @unhappy
  Scenario Outline: El usuario no puede cambiar la contraseña por usuario incompleto
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona la opción de ¿Olvidaste tu contraseña?
    And   el usuario selecciona el tipo de documento "<tipoDocumento>"
    And   el usuario ingresa el nombre de usuario "<usuario>"
    Then  el usuario debería ver el mensaje de campo user incompleto "<mensaje>"

    Examples:
      | casoPrueba | tipoDocumento | usuario | mensaje               |
      | CP11       | DNI           | 71      | No es un campo valido |

  @esc03resetPassword @unhappy
  Scenario Outline: El usuario no puede cambiar la contraseña porque el usuario es inválido
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona la opción de ¿Olvidaste tu contraseña?
    And   el usuario selecciona el tipo de documento "<tipoDocumento>"
    And   el usuario ingresa el nombre de usuario "<usuario>"
    And   el usuario hace clic en el siguiente botón
    Then  el usuario debería ver el mensaje de campo user inválido "<mensaje>"

    Examples:
      | casoPrueba | tipoDocumento | usuario   | mensaje                                                                                    |
      | CP12       | CE            | 001108710 | Puede que no hayas ingresado correctamente tus datos o que no seas cliente de AFP Integra. |

#  @esc04resetPassword @happy  ES MANUAL
#  Scenario Outline: El usuario no puede cambiar la contraseña porque el correo no está registrado
#    Given que el usuario está en la página de inicio de sesión
#    When  el usuario selecciona la opción de ¿Olvidaste tu contraseña?
#    And   el usuario selecciona el tipo de documento "<tipoDocumento>"
#    And   el usuario ingresa el nombre de usuario "<usuario>"
#    Then  el usuario debería ver el mensaje de correo no registrado "<mensaje>"
#
#    Examples:
#      | casoPrueba | tipoDocumento | usuario  | mensaje                      |
#      | CP13       | DNI           | 07701658 | El correo no está registrado |