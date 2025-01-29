Feature: Cambiar contraseña y validar inicio de sesión en la aplicación web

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
      | casoPrueba   | tipoDocumento | usuario | usuarioOutlook               | contraseñaOutlook | nuevaContraseña | mensaje                         | contraseña   |
#      | PRUEBA     | DNI           | 07374061 | pruebascalidad.arqti@sura.pe | c6KJBv4zB0        | Cercania2024    | Bienvenido a tu Agencia Digital | Cercania2024 |
#      | PRUEBA 2   | DNI           | 07186832 | pruebascalidad.arqti@sura.pe | c6KJBv4zB0        | Cercania2024    | Bienvenido a tu Agencia Digital | Cercania2024 |
#      | PRUEBA 3   | CE            | 00277579 | pruebascalidad.arqti@sura.pe | c6KJBv4zB0        | Cercania2025    | Bienvenido a tu Agencia Digital | Cercania2025 |
#      | PRUEBA 4 -1  | CE            | 000255460 | pruebascalidad.arqti@sura.pe | c6KJBv4zB0        | Cercania2003    | Bienvenido a tu Agencia Digital | Cercania2003 |
#      | PRUEBA 5  - 1 | CE            | 00029623 | pruebascalidad.arqti@sura.pe | c6KJBv4zB0        | Cercania2003    | Bienvenido a tu Agencia Digital | Cercania2003 |
#      | PRUEBA 6 - 1 | CE            | N68133  | pruebascalidad.arqti@sura.pe | c6KJBv4zB0        | Cercania2003    | Bienvenido a tu Agencia Digital | Cercania2003 |
#      | PRUEBA 7 - 1 | PAS           | CG6NFV54Z | pruebascalidad.arqti@sura.pe | c6KJBv4zB0        | Cercania2085    | Bienvenido a tu Agencia Digital | Cercania2085 |
#      | PRUEBA 8   | PAS           | AP485283 | pruebascalidad.arqti@sura.pe | c6KJBv4zB0        | Cercania2060    | Bienvenido a tu Agencia Digital | Cercania2065 |
      | PRUEBA 9 - 1 | PAS           | 1514568 | pruebascalidad.arqti@sura.pe | c6KJBv4zB0        | Cercania2061    | Bienvenido a tu Agencia Digital | Cercania2061 |
#      | CP01       | DNI           | 72159283 | pruebascalidad.arqti@sura.pe | c6KJBv4zB0      | Cercania2001    | Bienvenido a tu Agencia Digital | Cercania2001 |
#      | CP02       | CE            | 001108718 | pruebascalidad.arqti@sura.pe | c6KJBv4zB0        | NuevaClave2010  | Bienvenido a tu Agencia Digital | NuevaClave2010 |
#      | CP03       | PAS           | D588394 | pruebascalidad.arqti@sura.pe | c6KJBv4zB0        | NuevaClave2001  | Bienvenido a tu Agencia Digital | NuevaClave2001 |
#      | CP04       | PTP           | 85808405 | pruebascalidad.arqti@sura.pe | c6KJBv4zB0        | NuevaClave2595  | Bienvenido a tu Agencia Digital | NuevaClave2595 |
#      | CP05       | CRE           | 09783628 | pruebascalidad.arqti@sura.pe | c6KJBv4zB0        | NuevaClave0525  | Bienvenida a tu Agencia Digital | NuevaClave0525 |
#      | CP06       | CIE           | 0962710232 | pruebascalidad.arqti@sura.pe | c6KJBv4zB0        | NuevaClave0025  | Bienvenida a tu Agencia Digital | NuevaClave0025 |
#      | CP07       | CSR           | 742402050 | pruebascalidad.arqti@sura.pe | c6KJBv4zB0        | NuevaClave0025  | Bienvenido a tu Agencia Digital | NuevaClave0025 |
#      | CP08       | CPP           | 1234567890 | pruebascalidad.arqti@sura.pe | c6KJBv4zB0        | NuevaClave0015  | Bienvenido a tu Agencia Digital | NuevaClave0015 |
#      | CP09       | CIA           | 72777884 | pruebascalidad.arqti@sura.pe | c6KJBv4zB0        | NuevaClave0095  | Bienvenido a tu Agencia Digital | NuevaClave0095 |
#      | CP10       | CFA           | 31974330 | pruebascalidad.arqti@sura.pe | c6KJBv4zB0        | NuevaClave0095  | Bienvenido a tu Agencia Digital | NuevaClave0095 |

#  @unhappy @forgotPassword @esc02
#  Scenario Outline: El usuario no puede cambiar la contraseña por usuario incompleto
#    Given que el usuario está en la página de inicio de sesión
#    When  el usuario selecciona la opción de "¿Olvidaste tu contraseña?"
#    And   el usuario ingresa el tipo de documento "<tipoDocumento>"
#    And   el usuario ingresa el nombre de usuario "<usuario>"
#    Then  el usuario debería ver el mensaje de campo user incompleto "<mensaje>"
#
#    Examples:
#      | casoPrueba | tipoDocumento | usuario | mensaje               |
#      | CP11       | DNI           | 71      | No es un campo válido |
#
#  @unhappy @forgotPassword @esc03
#  Scenario Outline: El usuario no puede cambiar la contraseña porque el usuario es inválido
#    Given que el usuario está en la página de inicio de sesión
#    When  el usuario selecciona la opción de "¿Olvidaste tu contraseña?"
#    And   el usuario ingresa el tipo de documento "<tipoDocumento>"
#    And   el usuario ingresa el nombre de usuario "<usuario>"
#    Then  el usuario debería ver el mensaje de campo user inválido "<mensaje>"
#
#    Examples:
#      | casoPrueba | tipoDocumento | usuario   | mensaje                                                                                    |
#      | CP12       | CE            | 001108710 | Puede que no hayas ingresado correctamente tus datos o que no seas cliente de AFP Integra. |
#
#  @unhappy @forgotPassword @esc04
#  Scenario Outline: El usuario no puede cambiar la contraseña porque el correo no está registrado
#    Given que el usuario está en la página de inicio de sesión
#    When  el usuario selecciona la opción de "¿Olvidaste tu contraseña?"
#    And   el usuario ingresa el tipo de documento "<tipoDocumento>"
#    And   el usuario ingresa el nombre de usuario "<usuario>"
#    Then  el usuario debería ver el mensaje de correo no registrado "<mensaje>"
#
#    Examples:
#      | casoPrueba | tipoDocumento | usuario | mensaje                      |
#      | CP13       | PAS           | D588394 | El correo no está registrado |