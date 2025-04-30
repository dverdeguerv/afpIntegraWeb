@resetPassword
Feature: Cambiar contraseña y validar inicio de sesión en la aplicación web
  Como usuario de la aplicación web
  Quiero cambiar mi contraseña y validar el inicio de sesión
  Para asegurarme de que puedo acceder a mi cuenta de manera segura

  @esc01resetPassword @happy
  Scenario Outline: "<Caso de prueba>" El usuario con tipo de documento "<Tipo de Documento>" cambia la contraseña y valida el inicio de sesión
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona la opción de ¿Olvidaste tu contraseña?
    And   el usuario selecciona el tipo de documento "<Tipo de Documento>"
    And   el usuario ingresa el nombre de usuario "<Usuario>"
    And   el usuario hace clic en el siguiente botón
    And   el usuario hace click en el boton "Enviar correo"
    Then  el usuario debería ver el mensaje de confirmación "Te hemos enviado un correo para generar tu contraseña al siguiente correo:"
    And   el usuario ingresa a outlook con el correo "pruebascalidad.arqti1@sura.pe" y clave "8mbKzo0b7V"
    And   el usuario búsca el último correo con el asunto "AFP Integra - Generación de contraseña"
    And   el usuario hace click al enlace de Generación de contraseña
#    When  el usuario abre el enlace en su correo
#    And   el usuario ingresa el usuario "pruebascalidad.arqti1@sura.pe" del correo
#    And   el usuario hace clic en el siguiente botón
#    And   el usuario ingresa la contraseña "8mbKzo0b7V" del correo
#    And   el usuario hace clic en el siguiente botón
#    And   el usuario "Sí" desea recordar la sesión
#    And   el usuario busca el correo "AFP Integra - Generación de contraseña"
    And   el usuario cierra el mensaje informativo
    And   el usuario ingresa una nueva contraseña "<Nueva Contraseña>"
    And   el usuario hace clic en el siguiente
    Then  el usuario debería ver el mensaje de verificación "¡Estupendo!"
    When  el usuario abre la página de inicio de sesión para probar el cambio de contraseña
    And   el usuario selecciona el tipo de documento "<Tipo de Documento>"
    And   el usuario ingresa el nombre de usuario "<Usuario>"
    And   el usuario ingresa la contraseña "<Nueva Contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
    Then  el usuario valida el mensaje de bienvenida

    Examples:
      | Caso de prueba | Tipo de Documento | Usuario  | Nueva Contraseña |
   #   | CP01           | DNI               | 00797231 | Cercania2024     |
      | CP02           | CE                | 001108718  | Cercania2024   |
#      | CP03           | PAS               | D588394    | Cercania2024   |
#      | CP04           | PTP               | 85808405   | Cercania2024   |
    #  | CP05           | CRE               | 09783628   | Cercania2024     |
   # | CP06           | CIE               | 0962710232 | Cercania2024     |
    #  | CP07           | CSR               | 742402050  | Cercania2024     |
    #  | CP08           | CPP               | 1234567890 | Cercania2024   |
     # | CP09           | CIA               | 72777884   | Cercania2024   |
    # | CP10           | CFA               | 31974330   | Cercania2024   |
    #  | CPXX           | DNI               | 21535926    | Cercania2024   |

  @esc02resetPassword @unhappy
  Scenario Outline: "<Caso de prueba>" El usuario no puede cambiar la contraseña por usuario incompleto
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona la opción de ¿Olvidaste tu contraseña?
    And   el usuario selecciona el tipo de documento "<tipoDocumento>"
    And   el usuario ingresa el nombre de usuario "<usuario>"
    Then  el usuario debería ver el mensaje de campo user incompleto "No es un campo valido"

    Examples:
      | Caso de prueba | tipoDocumento | usuario |
      | CP11           | DNI           | 71      |

  @esc03resetPassword @unhappy
  Scenario Outline: "<Caso de prueba>" El usuario no puede cambiar la contraseña porque el usuario es inválido
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona la opción de ¿Olvidaste tu contraseña?
    And   el usuario selecciona el tipo de documento "<tipoDocumento>"
    And   el usuario ingresa el nombre de usuario "<usuario>"
    And   el usuario hace clic en el siguiente botón
    Then  el usuario debería ver el mensaje de campo user inválido "Puede que no hayas ingresado correctamente tus datos o que no seas cliente de AFP Integra."

    Examples:
      | Caso de prueba | tipoDocumento | usuario   |
      | CP12           | CE            | 001108710 |


    #falta el escenario 4 y 5 implemetar  FALTA
  @esc04resetPassword @happy
  Scenario Outline: "<Caso de prueba>" El usuario no puede cambiar la contraseña porque el correo no está registrado
    Given que el usuario está en la página de inicio de sesión
    When  el usuario selecciona la opción de ¿Olvidaste tu contraseña?
    And   el usuario selecciona el tipo de documento "<tipoDocumento>"
    And   el usuario ingresa el nombre de usuario "<usuario>"
    Then  el usuario debería ver el mensaje de correo no registrado
##CONSULTAR A HEBER
    Examples:
      | Caso de prueba | tipoDocumento | usuario  |
      | CP13           | DNI           | 07701658 |


  @esc05resetPassword @happy  ##(revisar)
  Scenario Outline: "<Caso de prueba>" El usuario se bloquea al 3er intento por ingresar usuario incorrecto y debe cambiar contraseña
    Given que el usuario está en la página de inicio de sesión
    And  el usuario selecciona el tipo de documento "<Tipo de Documento>"
    And   el usuario ingresa el nombre de usuario "<Usuario>"
    And   el usuario ingresa la contraseña "abchg5g55"
    And   el usuario hace clic en el botón de inicio de sesión
    And   el usuario hace clic en el botón de inicio de sesión
    And   el usuario hace clic en el botón de inicio de sesión
    Then  el usuario debería ver el mensaje de Superaste el número de intentos
    And   el usuario hace clic en el botón de inicio de sesión
    Then  el usuario visualiza el mensaje de bloqueo temporal
    And   el usuario hace clic en el botón Cambiar contraseña
    And   el usuario hace click en el boton "Enviar correo"
    Then  el usuario debería ver el mensaje de confirmación "Te hemos enviado un correo para generar tu contraseña al siguiente correo:"
    When  el usuario abre el enlace en su correo
    And   el usuario ingresa el usuario "pruebascalidad.arqti1@sura.pe" del correo
    And   el usuario hace clic en el siguiente botón
    And   el usuario ingresa la contraseña "8mbKzo0b7V" del correo
    And   el usuario hace clic en el siguiente botón
    And   el usuario "Sí" desea recordar la sesión
    And   el usuario busca el correo "AFP Integra - Generación de contraseña"
    And   el usuario ingresa una nueva contraseña "<Nueva Contraseña>"
    And   el usuario hace clic en el siguiente
    Then  el usuario debería ver el mensaje de verificación "¡Estupendo!"
    When  el usuario selecciona el tipo de documento "<Tipo de Documento>"
    And   el usuario ingresa el nombre de usuario "<Usuario>"
    And   el usuario ingresa la contraseña "<Nueva Contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
    Then  el usuario valida el mensaje de bienvenida

    Examples:
      | Caso de prueba | Tipo de Documento | Usuario  | Nueva Contraseña |
      | CP13           | DNI               | 21535926 | Cercania2024     |
     # | CP13           | DNI               | 06197878 | Cercania2024     |
     # | CP13           | DNI               | 04413667  | Cercania2024 |
     # | CP13           | DNI               | 72159283 | Cercania2024     |

    #Superaste el número de intentos. Para acceder nuevamente haz clic en "Olvidé mi contraseña"32956445.


  #escenario alternativo falta implementar (bloqueante en correo)
  @esc06resetPassword @happy
  Scenario Outline: "<Caso de prueba>" El usuario con tipo de documento "<Tipo de Documento>" cambia la contraseña desde la pagina principal AFP Integra
    Given que el usuario está en la página principal
    And   el usuario acepta el cookis
    When   el usuario hace clic en la opción Crear o recuperar contraseña
    And   el usuario hace clic en el botón Cambiar contraseña desde pagina principal
    And   el usuario selecciona el tipo de documento "<Tipo de Documento>"
    And   el usuario ingresa el nombre de usuario "<Usuario>"
    And   el usuario hace clic en el siguiente botón
    And   el usuario hace click en el boton "Enviar correo"
    Then  el usuario debería ver el mensaje de confirmación "Te hemos enviado un correo para generar tu contraseña al siguiente correo:"
    When  el usuario abre el enlace en su correo
    And   el usuario ingresa el usuario "pruebascalidad.arqti1@sura.pe" del correo
    And   el usuario hace clic en el siguiente botón
    And   el usuario ingresa la contraseña "8mbKzo0b7V" del correo
    And   el usuario hace clic en el siguiente botón
    And   el usuario "Sí" desea recordar la sesión
    And   el usuario busca el correo "AFP Integra - Generación de contraseña"
    And   el usuario ingresa una nueva contraseña "<Nueva Contraseña>"
    And   el usuario hace clic en el siguiente
    Then  el usuario debería ver el mensaje de verificación "¡Estupendo!"
    When  el usuario selecciona el tipo de documento "<Tipo de Documento>"
    And   el usuario ingresa el nombre de usuario "<Usuario>"
    And   el usuario ingresa la contraseña "<Nueva Contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
    Then  el usuario valida el mensaje de bienvenida

    Examples:
      | Caso de prueba | Tipo de Documento | Usuario  | Nueva Contraseña |
   #   | CP01           | DNI               | 00797231   | Cercania2024   |
   #   | CP02           | CE                | 001108718  | Cercania2024   |
#      | CP03           | PAS               | D588394    | Cercania2024   |
#      | CP04           | PTP               | 85808405   | Cercania2024   |
    #  | CP05           | CRE               | 09783628   | Cercania2024     |
   #  | CP06           | CIE               | 0962710232 | Cercania2024     |
#      | CP07           | CSR               | 742402050  | Cercania2024     |
#      | CP08           | CPP               | 1234567890 | Cercania2024   |
   #   | CP09           | CIA               | 72777884   | Cercania2024   |
  #   | CP10           | CFA               | 31974330   | Cercania2024   |
      | CPXX           | DNI               | 21535926 | Cercania2024     |