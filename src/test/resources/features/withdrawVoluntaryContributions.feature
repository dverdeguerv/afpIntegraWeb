@RetiroAportesVoluntarios @all
Feature: Retiro de Aportes Voluntarios
  Como usuario afiliado
  Quiero realizar el retiro de mis aportes voluntarios de manera segura y eficiente
  Para poder disponer de mis fondos según lo requiera.
  #Ejecución exitosa en Azure - Irvin
  @Escenario1 @RetiroParcial @Happy
  Scenario Outline: "<Caso de Prueba>" El usuario realiza un retiro de aportes voluntarios parcial seleccionando banco "<banco>" y tipo "<tipo de cuenta>"
    Given que el usuario está en la página de inicio de sesión
    When   el usuario selecciona el tipo de documento "<Tipo Documento>"
    And   el usuario ingresa el número de documento "<Número Documento>" y contraseña "<Contraseña>"
    And   el usuario hace clic en el botón de inicio de sesión
    Then  el usuario valida el mensaje de bienvenida
    And   el usuario cierra va ventana modal informativa
    And   el usuario hace clic en el botón Mis trámites del menu
    And   el usuario selecciona la opción Retira tus Aportes Voluntarios
    And   el usaurio hace clic en el botón Sí, empecemos
    And   el usuario selecciona el tipo de retiro "Retiro parcial"
    And   el usuario ingresa el monto de "<monto>" soles
    And   el usuario selecciona el banco "<banco>" donde recibirá su dinero
    And   el usuario selecciona el tipo de cuenta "<tipo de cuenta>"
    And   el usuario ingresa "<cuenta>" en número de cuenta
    And   el usuario ingresa "<cci>" en CCI
    And   el usuario acepta los términos y condiciones del retiro
    And   el usuario hace clic en el botón Continar retiro
    And   el usuario hace clic en el botón Continuar para enviar código de seguridad del retiro
    And   el usuario ingresa a outlook con el correo "pruebascalidad.arqti1@sura.pe" y clave "8mbKzo0b7V"
    And   el usuario búsca el último correo con el asunto "AFP Integra - Código de Seguridad para Retiro de Aporte Voluntario"
    And   el usuario obtiene un código de seguridad
    And   el usuario ingresa el código de seguridad obtenido
    When  el usuario hace clic en Confirmar Retiro
    Then  el usuario valida mensaje de retiro de aportes voluntario exitoso

    @CP0048_Retiro_Parcial_BBVA_Ahorro_Soles
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | monto | banco | tipo de cuenta | cuenta                   | cci                     |
      | CP0048         | DNI            | 04413667         | Cercania2024 | 10.1  | BBVA  | Ahorro Soles   | 0011 - 1234 - 0212345678 | 123-123-123123123213-21 |

    @CP0049_Retiro_Parcial_BBVA_Ahorro_Soles
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | monto  | banco | tipo de cuenta | cuenta                   | cci                     |
      | CP0049         | DNI            | 04413667         | Cercania2024 | 100.87 | BBVA  | Ahorro Soles   | 0011 - 1234 - 0212345678 | 123-123-123123123213-21 |

    @CP0050_Retiro_Parcial_BBVA_Cuenta_Corriente_Soles
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | monto | banco | tipo de cuenta         | cuenta               | cci                     |
      | CP0050         | DNI            | 04413667         | Cercania2024 | 10.1  | BBVA  | Cuenta Corriente Soles | 0011-0661-0100004571 | 123-123-123123123213-21 |

    @CP0051_Retiro_Parcial_BBVA_Cuenta_Corriente_Soles
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | monto  | banco | tipo de cuenta         | cuenta               | cci                     |
      | CP0051         | DNI            | 21535926         | Cercania2024 | 100.87 | BBVA  | Cuenta Corriente Soles | 0011-0661-0100004571 | 123-123-123123123213-21 |

    @CP0052_Retiro_Parcial_BCP_Ahorro_Soles
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | monto | banco | tipo de cuenta | cuenta            | cci |
      | CP0052         | DNI            | 21535926         | Cercania2024 | 10.1  | BCP   | Ahorro Soles   | 191-00709940-0-95 |     |

    @CP0053_Retiro_Parcial_BCP_Ahorro_Soles
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | monto  | banco | tipo de cuenta | cuenta            | cci |
      | CP0053         | DNI            | 21535926         | Cercania2024 | 100.87 | BCP   | Ahorro Soles   | 191-00709940-0-95 |     |

    @CP0054_Retiro_Parcial_BCP_Cuenta_Corriente_Soles
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | monto | banco | tipo de cuenta         | cuenta           | cci |
      | CP0054         | DNI            | 72159283         | Cercania2024 | 10.1  | BCP   | Cuenta Corriente Soles | 191-0070994-0-09 |     |

    @CP0055_Retiro_Parcial_BCP_Cuenta_Corriente_Soles
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | monto  | banco | tipo de cuenta         | cuenta           | cci |
      | CP0055         | DNI            | 72159283         | Cercania2024 | 100.87 | BCP   | Cuenta Corriente Soles | 191-0070994-0-09 |     |

  @Escenario2 @RetiroTotal @Happy
  Scenario Outline: "<Caso de Prueba>" El usuario realiza un retiro de aportes voluntarios total seleccionando banco "<banco>" y tipo "<tipo de cuenta>"
    Given que el usuario está en la página de inicio de sesión
    When el usuario selecciona el tipo de documento "<Tipo Documento>"
    And  el usuario ingresa el número de documento "<Número Documento>" y contraseña "<Contraseña>"
    And  el usuario hace clic en el botón de inicio de sesión
    Then el usuario valida el mensaje de bienvenida
    And  el usuario cierra va ventana modal informativa
    And  el usuario hace clic en el botón Mis trámites del menu
    And  el usuario selecciona la opción Retira tus Aportes Voluntarios
    And  el usaurio hace clic en el botón Sí, empecemos
    And  el usuario selecciona el tipo de retiro "Retiro total"
    And  el usuario selecciona el banco "<banco>" donde recibirá su dinero
    And  el usuario selecciona el tipo de cuenta "<tipo de cuenta>"
    And  el usuario ingresa "<cuenta>" en número de cuenta
    And  el usuario ingresa "<cci>" en CCI
    And  el usuario acepta los términos y condiciones del retiro
    And  el usuario hace clic en el botón Continar retiro
    And  el usuario hace clic en el botón Continuar para enviar código de seguridad del retiro
    And  el usuario ingresa a outlook con el correo "pruebascalidad.arqti1@sura.pe" y clave "8mbKzo0b7V"
    And  el usuario búsca el último correo con el asunto "AFP Integra - Código de Seguridad para Retiro de Aporte Voluntario"
    And  el usuario obtiene un código de seguridad
    And  el usuario ingresa el código de seguridad obtenido
    When el usuario hace clic en Confirmar Retiro
    Then el usuario valida mensaje de retiro de aportes voluntario exitoso

    @CP0056_Retiro_Total_BBVA_Ahorro_Soles
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | banco | tipo de cuenta | cuenta                   | cci                     |
      | CP0056         | DNI            | 42694046         | Cercania2024 | BBVA  | Ahorro Soles   | 0011 - 1234 - 0212345678 | 123-123-123123123213-21 |

    @CP0057_Retiro_Total_BBVA_Cuenta_Corriente_Soles
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | banco | tipo de cuenta         | cuenta               | cci                     |
      | CP0057         | DNI            | 41217929         | Cercania2024 | BBVA  | Cuenta Corriente Soles | 0011-0661-0100004571 | 123-123-123123123213-21 |

    @CP0058_Retiro_Total_BCP_Ahorro_Soles
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | banco | tipo de cuenta | cuenta            | cci |
      | CP0058         | DNI            | 21434393         | Cercania2024 | BCP   | Ahorro Soles   | 191-00709940-0-95 |     |

    @CP0059_Retiro_Total_BCP_Cuenta_Corriente_Soles
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | banco | tipo de cuenta         | cuenta           | cci |
      | CP0059         | DNI            | 80253182         | Cercania2024 | BCP   | Cuenta Corriente Soles | 191-0070994-0-09 |     |

    @CP0060_Retiro_Total_INTERBANK_Ahorro_Soles
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | banco     | tipo de cuenta | cuenta         | cci |
      | CP0060         | DNI            | 41244783         | Cercania2024 | INTERBANK | Ahorro Soles   | 100-0000137229 |     |

    @CP0061_Retiro_Total_INTERBANK_Cuenta_Corriente_Soles
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | banco     | tipo de cuenta         | cuenta         | cci |
      | CP0061         | DNI            | 32814303         | Cercania2024 | INTERBANK | Cuenta Corriente Soles | 100-0000137229 |     |

    @CP0062_Retiro_Total_SCOTIABANK_Ahorro_Soles
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | banco      | tipo de cuenta | cuenta      | cci |
      | CP0062         | DNI            | 40337251         | Cercania2024 | SCOTIABANK | Ahorro Soles   | 010-0160000 |     |

    @CP0063_Retiro_Total_SCOTIABANK_Cuenta_Corriente_Soles
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | banco      | tipo de cuenta         | cuenta      | cci |
      | CP0063         | DNI            | 42821897         | Cercania2024 | SCOTIABANK | Cuenta Corriente Soles | 010-0160000 |     |

 #Ejecución exitosa en Azure - Irvin
  @Escenario3 @MontoMayor @Unhappy
  Scenario Outline: "<Caso de Prueba>" El usuario intenta retirar un monto mayor a lo permitido
    Given que el usuario está en la página de inicio de sesión
    When el usuario selecciona el tipo de documento "<Tipo Documento>"
    And  el usuario ingresa el número de documento "<Número Documento>" y contraseña "<Contraseña>"
    And  el usuario hace clic en el botón de inicio de sesión
    Then  el usuario valida el mensaje de bienvenida
    And   el usuario cierra va ventana modal informativa
    And   el usuario hace clic en el botón Mis trámites del menu
    And   el usuario selecciona la opción Retira tus Aportes Voluntarios
    And   el usaurio hace clic en el botón Sí, empecemos
    And   el usuario selecciona el tipo de retiro "Retiro parcial"
    And   el usuario ingresa el monto de "<monto>" soles
    Then  el usuario visualizará el mensaje "El monto de retiro excede al fondo actual"

    @CP0064_Retiro_Monto_Mayor
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | monto    |
      | CP0064         | DNI            | 06540138         | Cercania2024 | 99999999 |

  #Ejecución exitosa en Azure - Irvin
  @Escenario4 @MontoMenor @UnHappy
  Scenario Outline: "<Caso de Prueba>" El usuario intenta retirar un monto menor a lo permitido
    Given que el usuario está en la página de inicio de sesión
    When el usuario selecciona el tipo de documento "<Tipo Documento>"
    And  el usuario ingresa el número de documento "<Número Documento>" y contraseña "<Contraseña>"
    And  el usuario hace clic en el botón de inicio de sesión
    Then  el usuario valida el mensaje de bienvenida
    And   el usuario cierra va ventana modal informativa
    And   el usuario hace clic en el botón Mis trámites del menu
    And   el usuario selecciona la opción Retira tus Aportes Voluntarios
    And   el usaurio hace clic en el botón Sí, empecemos
    And   el usuario selecciona el tipo de retiro "Retiro parcial"
    And   el usuario ingresa el monto de "<monto>" soles
    Then  el usuario visualizará el mensaje "El monto mínimo de retiro es de 10.00"

    @CP0065_Retiro_Monto_Menor
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | monto |
      | CP0065         | DNI            | 06540138         | Cercania2024 | 9.99  |

  @Escenario5 @CuentaInvalida @UnHappy
  Scenario Outline: "<Caso de Prueba>" El usuario ingresa el banco "<banco>" y tipo "<tipo de cuenta>" con un número de cuenta no válido
    Given que el usuario está en la página de inicio de sesión
    When el usuario selecciona el tipo de documento "<Tipo Documento>"
    And  el usuario ingresa el número de documento "<Número Documento>" y contraseña "<Contraseña>"
    And  el usuario hace clic en el botón de inicio de sesión
    Then  el usuario valida el mensaje de bienvenida
    And   el usuario cierra va ventana modal informativa
    And   el usuario hace clic en el botón Mis trámites del menu
    And   el usuario selecciona la opción Retira tus Aportes Voluntarios
    And   el usaurio hace clic en el botón Sí, empecemos
    And   el usuario selecciona el tipo de retiro "Retiro total"
    And   el usuario selecciona el banco "<banco>" donde recibirá su dinero
    And   el usuario selecciona el tipo de cuenta "<tipo de cuenta>"
    And   el usuario ingresa "<cuenta>" en número de cuenta
    And   el usuario ingresa "<cci>" en CCI
    Then  el usuario visualizará el mensaje "Número de cuenta incorrecto"

    @CP0066_Cuenta_Invalida_BBVA_Ahorro_Soles
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | banco      | tipo de cuenta         | cuenta             | cci                 |
      | CP0066         | DNI            | 06540138         | Cercania2024 | BBVA       | Ahorro Soles           | 000000000000000000 | 0000000000000000000 |

    @CP0067_Cuenta_Invalida_BBVA_Cuenta_Corriente_Soles
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | banco      | tipo de cuenta         | cuenta             | cci                 |
      | CP0067         | DNI            | 06540138         | Cercania2024 | BBVA       | Cuenta Corriente Soles | 000000000000000001 | 0000000000000000000 |

    @CP0068_Cuenta_Invalida_INTERBANK_Ahorro_Soles
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | banco      | tipo de cuenta         | cuenta             | cci                 |
      | CP0068         | DNI            | 06540138         | Cercania2024 | INTERBANK  | Ahorro Soles           | 000000000000       |                     |

    @CP0069_Cuenta_Invalida_INTERBANK_Cuenta_Corriente_Soles
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | banco      | tipo de cuenta         | cuenta             | cci                 |
      | CP0069         | DNI            | 06540138         | Cercania2024 | INTERBANK  | Cuenta Corriente Soles | 000000000000       |                     |

    @CP0070_Cuenta_Invalida_BCP_Ahorro_Soles
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | banco      | tipo de cuenta         | cuenta             | cci                 |
      | CP0070         | DNI            | 06540138         | Cercania2024 | BCP        | Ahorro Soles           | 0000000000000      |                     |

    @CP0071_Cuenta_Invalida_BCP_Cuenta_Corriente_Soles
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | banco      | tipo de cuenta         | cuenta             | cci                 |
      | CP0071         | DNI            | 06540138         | Cercania2024 | BCP        | Cuenta Corriente Soles | 000000000000       |                     |

    @CP0072_Cuenta_Invalida_SCOTIABANK_Ahorro_Soles
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | banco      | tipo de cuenta         | cuenta             | cci                 |
      | CP0072         | DNI            | 06540138         | Cercania2024 | SCOTIABANK | Ahorro Soles           | 000000000          |                     |

    @CP0073_Cuenta_Invalida_SCOTIABANK_Cuenta_Corriente_Soles
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | banco      | tipo de cuenta         | cuenta             | cci                 |
      | CP0073         | DNI            | 06540138         | Cercania2024 | SCOTIABANK | Cuenta Corriente Soles | 000000000          |                     |

  @Escenario6 @CodigoIncorrecto @UnHappy
  Scenario Outline: "<Caso de Prueba>" El usuario ingresa el banco "<banco>" y tipo "<tipo de cuenta>" con un código de seguridad incorrecto
    Given que el usuario está en la página de inicio de sesión
    When el usuario selecciona el tipo de documento "<Tipo Documento>"
    And  el usuario ingresa el número de documento "<Número Documento>" y contraseña "<Contraseña>"
    And  el usuario hace clic en el botón de inicio de sesión
    Then  el usuario valida el mensaje de bienvenida
    And   el usuario cierra va ventana modal informativa
    And   el usuario hace clic en el botón Mis trámites del menu
    And   el usuario selecciona la opción Retira tus Aportes Voluntarios
    And   el usaurio hace clic en el botón Sí, empecemos
    And   el usuario selecciona el tipo de retiro "Retiro parcial"
    And   el usuario ingresa el monto de "<monto>" soles
    And   el usuario selecciona el banco "<banco>" donde recibirá su dinero
    And   el usuario selecciona el tipo de cuenta "<tipo de cuenta>"
    And   el usuario ingresa "<cuenta>" en número de cuenta
    And   el usuario ingresa "<cci>" en CCI
    And   el usuario acepta los términos y condiciones del retiro
    And   el usuario hace clic en el botón Continar retiro
    And   el usuario hace clic en el botón Continuar para enviar código de seguridad del retiro
    And   el usuario ingresa un código de seguridad "999999"
    When  el usuario hace clic en Confirmar Retiro
    Then  el usuario visualiza el mensaje de error: "Es posible que no estés ingresando el código correctamente"

    @CP0074_Codigo_Incorrecto_BCP_Ahorro_Soles
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | monto | banco      | tipo de cuenta         | cuenta                   | cci                     |
      | CP0074         | DNI            | 42247066         | Cercania2024 | 100   | BCP        | Ahorro Soles           | 57997499829034           |                         |

    @CP0075_Codigo_Incorrecto_BCP_Cuenta_Corriente_Soles
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | monto | banco      | tipo de cuenta         | cuenta                   | cci                     |
      | CP0075         | DNI            | 42247066         | Cercania2024 | 100   | BCP        | Cuenta Corriente Soles | 191-0070994-0-09         |                         |

    @CP0076_Codigo_Incorrecto_BBVA_Ahorro_Soles
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | monto | banco      | tipo de cuenta         | cuenta                   | cci                     |
      | CP0076         | DNI            | 42247066         | Cercania2024 | 100   | BBVA       | Ahorro Soles           | 0011 - 1234 - 0212345678 | 123-123-123123123213-21 |

    @CP0077_Codigo_Incorrecto_BBVA_Cuenta_Corriente_Soles
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | monto | banco      | tipo de cuenta         | cuenta                   | cci                     |
      | CP0077         | DNI            | 25731851         | Cercania2024 | 100   | BBVA       | Cuenta Corriente Soles | 0011-0661-0100004571     | 123-123-123123123213-21 |

    @CP0078_Codigo_Incorrecto_INTERBANK_Ahorro_Soles
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | monto | banco      | tipo de cuenta         | cuenta                   | cci                     |
      | CP0078         | DNI            | 25731851         | Cercania2024 | 100   | INTERBANK  | Ahorro Soles           | 100-0000137229           |                         |

    @CP0079_Codigo_Incorrecto_INTERBANK_Cuenta_Corriente_Soles
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | monto | banco      | tipo de cuenta         | cuenta                   | cci                     |
      | CP0079         | DNI            | 25731851         | Cercania2024 | 100   | INTERBANK  | Cuenta Corriente Soles | 100-0000137229           |                         |

    @CP0080_Codigo_Incorrecto_SCOTIABANK_Ahorro_Soles
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | monto | banco      | tipo de cuenta         | cuenta                   | cci                     |
      | CP0080         | DNI            | 40770739         | Cercania2024 | 100   | SCOTIABANK | Ahorro Soles           | 010-0160000              |                         |

    @CP0081_Codigo_Incorrecto_SCOTIABANK_Cuenta_Corriente_Soles
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | monto | banco      | tipo de cuenta         | cuenta                   | cci                     |
      | CP0081         | DNI            | 40770739         | Cercania2024 | 100   | SCOTIABANK | Cuenta Corriente Soles | 010-0160000              |                         |

  @Escenario7 @RetiroSinSaldo @UnHappy
  Scenario Outline: "<Caso de Prueba>" El usuario intenta retirar sin saldo mínimo
    Given que el usuario está en la página de inicio de sesión
    When el usuario selecciona el tipo de documento "<Tipo Documento>"
    And  el usuario ingresa el número de documento "<Número Documento>" y contraseña "<Contraseña>"
    And  el usuario hace clic en el botón de inicio de sesión
    Then  el usuario valida el mensaje de bienvenida
    And   el usuario cierra va ventana modal informativa
    And   el usuario hace clic en el botón Mis trámites del menu
    And   el usuario selecciona la opción Retira tus Aportes Voluntarios
    Then  el usuario visualizará el mensaje informativo "Para realizar un retiro, debes tener un saldo mínimo de S/10.00 en tu cuenta"
    And   el usuario hace clic en el boton Entendido

    @CP0082_Retiro_Sin_Saldo_Minimo
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento  | Contraseña   |
      | CP0082         | DNI            | 23253853 | Cercania2024 |

#escenario alternativo ejecución exitosa
  @Escenario8 @RetiroParcial @Alternativo
  Scenario Outline: "<Caso de Prueba>" El usuario desde la pagina AFP Integra realiza retiro de aportes voluntarios parcial con banco "<banco>" y tipo "<tipo de cuenta>"
    Given que el usuario está en la página principal
    And   el usuario acepta el cookis
    When  el usuario hace la búsqueda de Retirar de tu cuenta de Aportes Voluntarios
    And  el usuario hace clic en la opción Retirar de tu cuenta de Aportes Voluntarios
    And  el usuario hace clic en el botón iniciar trámite
    When el usuario selecciona el tipo de documento "<Tipo Documento>"
    And  el usuario ingresa el número de documento "<Número Documento>" y contraseña "<Contraseña>"
    And  el usuario hace clic en el botón de inicio de sesión
    And   el usuario selecciona el tipo de retiro "Retiro parcial"
    And   el usuario ingresa el monto de "<monto>" soles
    And   el usuario selecciona el banco "<banco>" donde recibirá su dinero
    And   el usuario selecciona el tipo de cuenta "<tipo de cuenta>"
    And   el usuario ingresa "<cuenta>" en número de cuenta
    And   el usuario ingresa "<cci>" en CCI
    And   el usuario acepta los términos y condiciones del retiro
    And   el usuario hace clic en el botón Continar retiro
    And   el usuario hace clic en el botón Continuar para enviar código de seguridad del retiro
    And   el usuario ingresa a outlook con el correo "pruebascalidad.arqti1@sura.pe" y clave "8mbKzo0b7V"
    And   el usuario búsca el último correo con el asunto "AFP Integra - Código de Seguridad para Retiro de Aporte Voluntario"
    And   el usuario obtiene un código de seguridad
    And   el usuario ingresa el código de seguridad obtenido
    When  el usuario hace clic en Confirmar Retiro
    Then  el usuario valida mensaje de retiro de aportes voluntario exitoso

    @CP0083_Retiro_Parcial_Alternativo_INTERBANK_Ahorro_Soles
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento  | Contraseña   | monto | banco     | tipo de cuenta | cuenta         | cci |
      | CP0083         | DNI            | 72159283 | Cercania2024 | 10.1  | INTERBANK | Ahorro Soles   | 100-0000137229 |     |