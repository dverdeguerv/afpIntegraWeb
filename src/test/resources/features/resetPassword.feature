Feature: Cambiar contraseña y validar inicio de sesión en la aplicación web

  @esc01resetPassword @happy
  Scenario Outline: "<casoPrueba>" El usuario cambia la contraseña y valida el inicio de sesión
    Given que el usuario está en la página de inicio de sesión
   # When  el usuario selecciona la opción de ¿Olvidaste tu contraseña?
   # And   el usuario selecciona el tipo de documento "<tipoDocumento>"
   # And   el usuario ingresa el nombre de usuario "<usuario>"
   # And   el usuario hace clic en el siguiente botón
   # And   el usuario hace click en el boton "Enviar correo"
   # Then  el usuario debería ver el mensaje de confirmación "Te hemos enviado un correo para generar tu contraseña al siguiente correo:"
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
      | casoPrueba | tipoDocumento | usuario  | usuarioOutlook               | contraseñaOutlook | nuevaContraseña | mensaje                         | contraseña     |
#      | CP01       | DNI           | 72159283 | pruebascalidad.arqti@sura.pe | Cercania2027      | Cercania2025    | Bienvenido a tu Agencia Digital | Cercania2027 |
#      | CP02       | CE            | 001108718  | pruebascalidad.arqti@sura.pe | M(293103312731us  | NuevaClave2025  | Bienvenido a tu Agencia Digital |
#      | CP03       | PAS           | D588394    | pruebascalidad.arqti@sura.pe | M(293103312731us  | NuevaClave2025  | Bienvenido a tu Agencia Digital |
#      | CP04       | PTP           | 85808405 | pruebascalidad.arqti@sura.pe | c6KJBv4zB0        | NuevaClave2525  | Bienvenido a tu Agencia Digital | NuevaClave2525 |
#      | CP05       | CRE           | 09783628   | pruebascalidad.arqti@sura.pe | c6KJBv4zB0  | NuevaClave2525  | Bienvenida a tu Agencia Digital |NuevaClave2025|
#      | CP06       | CIE           | 0962710232 | pruebascalidad.arqti@sura.pe | c6KJBv4zB0        | NuevaClave2525  | Bienvenida a tu Agencia Digital | NuevaClave2525 |
#      | CP07       | CSR           | 742402050 | pruebascalidad.arqti@sura.pe | c6KJBv4zB0        | NuevaClave2525  | Bienvenido a tu Agencia Digital | NuevaClave2525 |
#      | CP08       | CPP           | 1234567890 | pruebascalidad.arqti@sura.pe | c6KJBv4zB0  | NuevaClave2525  | Bienvenido a tu Agencia Digital | NuevaClave2525 |
      | CP09       | CIA           | 72777884 | pruebascalidad.arqti@sura.pe | c6KJBv4zB0        | NuevaClave2525  | Bienvenido a tu Agencia Digital | NuevaClave2525 |
#      | CP10       | CFA           | 31974330   | pruebascalidad.arqti@sura.pe | M(293103312731us  | NuevaClave2025  | Bienvenido a tu Agencia Digital |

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