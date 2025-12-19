@TraspasoIntegra @all
Feature: Traspaso a AFP Integra
  Como usuario de un fondo de pensión
  Quiero realizar el traspaso a AFP Integra
  Para poder obtener mejores beneficios

  #Ejecución exitosa en Azure - Irvin
  @Escenario1 @CambiarmeAqui @Happy
  Scenario Outline: <Caso de Prueba> - El usuario valida que el botón "<Posición>" redireccione a la Solicitud de Traspaso a AFP Integra
    Given que el usuario está en la página principal
    And   el usuario acepta el cookis
    When  el usuario hace clic en el botón de Hazte cliente
    #And  el usuario hace clic en el botón Cámbiate Ya
    And  el usuario hace clic en el botón Cámbiarme aquí "<Posición>"
    Then el usuario valida que ingreso al formulario de solicitud de traspaso

    @CP0094_Botón_De_la_Cabecera_redirecciona_a_Traspaso_afp @CP0094
    Examples:
      | Caso de Prueba | Posición       |
      | CP0094         | De la Cabecera |

    @CP0095_Botón_Del_Banner_redirecciona_a_Traspaso_afp @CP0095
    Examples:
      | Caso de Prueba | Posición   |
      | CP0095         | Del Banner |

    @CP0096_Botón_Del_Carrusel_vertical_redirecciona_a_Traspaso_afp @CP0096
    Examples:
      | Caso de Prueba | Posición              |
      | CP0096         | Del Carrusel vertical |

    @CP0097_Botón_Del_Contenedor_Azul_redirecciona_a_Traspaso_afp @CP0097
    Examples:
      | Caso de Prueba | Posición            |
      | CP0097         | Del Contenedor Azul |

    @CP0098_Botón_Del_Pie_de_página_redirecciona_a_Traspaso_afp @CP0098
    Examples:
      | Caso de Prueba | Posición          |
      | CP0098         | Del Pie de página |

#escenario ejecucion exitosa en producción
  @Escenario2 @MensajeEstado @Happy
  Scenario Outline: <Caso de Prueba> - El usuario con DNI "<caracteristicaDNI>" valida el mensaje "<mensaje>"
    Given que el usuario está en la página principal
    And  el usuario acepta el cookis
    When el usuario hace clic en el botón de Hazte cliente
   # And  el usuario hace clic en el botón Cámbiate Ya
    And  el usuario hace clic en el botón Cámbiarme aquí "De la Cabecera"
    And  el usuario ingresa "<DNI>" en DNI
    And  el usuario ingresa "<correo>" en Correo Electrónico
    And  el usuario ingresa "<correo>" en Confirmar Correo Electrónico
    And  el usuario ingresa "<celular>" en Celular
    And  el usuario "marca" el check de mejores oportunidades de ahorro e inversión
    And  el usuario sigue el proceso haciendo clic en el botón Continuar
    Then el usuario valida el mensaje "<mensaje>" al realizar un traspaso AFP Integra
    @CP0099_Mensaje_Afiliado_AFP_Integra @CP0099
    Examples:
      | Caso de Prueba | DNI      | correo                        | celular   | mensaje                         | caracteristicaDNI                       |
      | CP0099         | 45335136 | pruebascalidad.arqti1@sura.pe | 929214484 | Tú ya eres parte de AFP Integra | que se encuentra afiliado a AFP Integra |

    @CP0100_Mensaje_No_Registrado_Reniec @CP0100
    Examples:
      | Caso de Prueba | DNI      | correo                        | celular   | mensaje                                 | caracteristicaDNI                   |
      | CP0100         | 99999999 | pruebascalidad.arqti1@sura.pe | 929214484 | Actualmente no te encuentras en una AFP | que no esta registrado en la reniec |

    @CP0101_Mensaje_No_Sistema_Pensiones @CP0101
    Examples:
      | Caso de Prueba | DNI      | correo                        | celular   | mensaje                                 | caracteristicaDNI                          |
      | CP0101         | 06936146 | pruebascalidad.arqti1@sura.pe | 929214484 | Actualmente no te encuentras en una AFP | que no esta en ningún sistema de pensiones |

    @CP0102_Mensaje_ONP @CP0102
    Examples:
      | Caso de Prueba | DNI      | correo                        | celular   | mensaje                                 | caracteristicaDNI       |
      | CP0102         | 75953952 | pruebascalidad.arqti1@sura.pe | 929214484 | Actualmente no te encuentras en una AFP | que se encuentra en ONP |

    @CP0103_Mensaje_Otra_AFP @CP0103
    Examples:
      | Caso de Prueba | DNI      | correo                        | celular   | mensaje                                                              | caracteristicaDNI            |
      | CP0103         | 44545454 | pruebascalidad.arqti1@sura.pe | 929214450 | Cuéntanos, ¿actualmente vives en la dirección que aparece en tu DNI? | que se encuentre en otra AFP |

    #DNI ya esta registrado en AFP integr #DNI que no esta registrado en reniec #usar DNI nuevo ,no esta en AFP, ONP y te deja afiliar
  #usar DNI,esta ONP y te deja afiliar #usar DNI,esta en AFP diferente a integra y mensaje


 #Ejecución exitosa en Azure (observado)  - Irvin
  @Escenario3 @IngresoPorLogin @Happy
  Scenario Outline: <Caso de Prueba> El usuario valida el ingreso al formulario de solicitud de Traspaso AFP desde la pagina agencia digital AFP
    Given que el usuario está en la página de inicio de sesión
    When  el usuario hace clic en el botón Hazte cliente en agencia digital
    #And  el usuario hace clic en el botón Cámbiate Ya
    And   el usuario acepta el cookis
    And  el usuario hace clic en el botón Cámbiarme aquí "De la Cabecera"
    Then el usuario valida que ingreso al formulario de solicitud de traspaso

    @CP0104_Validar_Ingreso_Formulario_Traspaso_AFP @CP0104
    Examples:
      | Caso de Prueba |
      | CP0104         |

#escenario falta colocar pasos (bloqueado el flujo)
  @Escenario4 @TraspasoExitoso @Happy
  Scenario Outline: <Caso de Prueba> El usuario realiza su traspaso a AFP integra exitosamente
    Given que el usuario está en la página principal
    And el usuario acepta el cookis
    When el usuario hace clic en el botón de Hazte cliente
    And el usuario hace clic en el botón Cámbiarme aquí "De la Cabecera"
    And el usuario ingresa "<DNI>" en DNI
    And el usuario ingresa "<correo>" en Correo Electrónico
    And el usuario ingresa "<correo>" en Confirmar Correo Electrónico
    And el usuario ingresa "<celular>" en Celular
    And el usuario "marca" el check de mejores oportunidades de ahorro e inversión
    And el usuario sigue el proceso haciendo clic en el botón Continuar
    And el usuario selecciona que "Sí" vive en la dirección de su DNI
    And el usuario hace clic en continuar
    And el usuario selecciona "<AFP actual>" como AFP actual
    And el usuario selecciona "<Tipo fondo>" como su Tipo de Fondo
    And el usuario selecciona "<Tipo trabajador>" como su Tipo de trabajador
    And el usuario hace clic en continuar
    And el usuario hace clic en el Check: Acepto estar informado sobre la rentabilidad y comisiones de AFP Integra
    And el usuario hace clic en continuar
    Then el usuario valida que está en la página: Firma tu contrato con un selfie

    @CP0105_Traspaso_Exitoso_Afiliado_AFP_Integra @CP0105
    Examples:
      | Caso de Prueba | DNI      | correo                        | celular   | AFP actual | Tipo fondo | Tipo trabajador           |
      | CP0105         | 07787855 | pruebascalidad.arqti1@sura.pe | 999999999 | Profuturo  | Fondo 3    | Dependiente (En planilla) |


  @Escenario5 @TraspasoExitoso @Happy
  Scenario Outline: <Caso de Prueba> El usuario realiza su traspaso a AFP integra Actividad Econom. Adicional  exitosamente
    Given que el usuario está en la página principal
    And el usuario acepta el cookis
    When el usuario hace clic en el botón de Hazte cliente
    And el usuario hace clic en el botón Cámbiarme aquí "De la Cabecera"
    And el usuario ingresa "<DNI>" en DNI
    And el usuario ingresa "<correo>" en Correo Electrónico
    And el usuario ingresa "<correo>" en Confirmar Correo Electrónico
    And el usuario ingresa "<celular>" en Celular
    And el usuario "marca" el check de mejores oportunidades de ahorro e inversión
    And el usuario sigue el proceso haciendo clic en el botón Continuar
    And el usuario selecciona que "Sí" vive en la dirección de su DNI
    And el usuario hace clic en continuar
    And el usuario selecciona "<AFP actual>" como AFP actual
    And el usuario selecciona "<Tipo fondo>" como su Tipo de Fondo
    And el usuario selecciona "<Tipo trabajador>" como su Tipo de trabajador
    And el usuario hace clic en continuar
    And el usaurio hace clic en el Check: Realizó alguna actididad economica adicional
    And el usuario ingresa "<Actividad Económica>" como su actividad económica adicional
    And el usuario hace clic en el Check: Acepto estar informado sobre la rentabilidad y comisiones de AFP Integra
    And el usuario hace clic en continuar
    Then el usuario valida que está en la página: Firma tu contrato con un selfie

    @CP0106_Traspaso_Exitoso_Actividad_Economica_Adicional @CP0106
    Examples:
      | Caso de Prueba | DNI      | correo                        | celular   | AFP actual | Tipo fondo | Tipo trabajador           | Actividad Económica |
      | CP0106         | 07787855 | pruebascalidad.arqti1@sura.pe | 999999999 | Profuturo  | Fondo 3    | Dependiente (En planilla) | Consultor           |

  @Escenario6 @TraspasoExitoso @Happy
  Scenario Outline: <Caso de Prueba> El usuario realiza su traspaso a AFP integra Cargo público  exitosamente
    Given que el usuario está en la página principal
    And el usuario acepta el cookis
    When el usuario hace clic en el botón de Hazte cliente
    And el usuario hace clic en el botón Cámbiarme aquí "De la Cabecera"
    And el usuario ingresa "<DNI>" en DNI
    And el usuario ingresa "<correo>" en Correo Electrónico
    And el usuario ingresa "<correo>" en Confirmar Correo Electrónico
    And el usuario ingresa "<celular>" en Celular
    And el usuario "marca" el check de mejores oportunidades de ahorro e inversión
    And el usuario sigue el proceso haciendo clic en el botón Continuar
    And el usuario selecciona que "Sí" vive en la dirección de su DNI
    And el usuario hace clic en continuar
    And el usuario selecciona "<AFP actual>" como AFP actual
    And el usuario selecciona "<Tipo fondo>" como su Tipo de Fondo
    And el usuario selecciona "<Tipo trabajador>" como su Tipo de trabajador
    And el usuario hace clic en continuar
    And el usaurio hace clic en el Check: Cargo público nacional o internacional
    And el usuario ingresa "<Cargo>" como su Cargo
    And el usuario ingresa "<Institución>" como su Institución
    And el usuario hace clic en el Check: Acepto estar informado sobre la rentabilidad y comisiones de AFP Integra
    And el usuario hace clic en continuar
    Then el usuario valida que está en la página: Firma tu contrato con un selfie

    @CP0107_Traspaso_Exitoso_Cargo_Publico @CP0107
    Examples:
      | Caso de Prueba | DNI      | correo                        | celular   | AFP actual | Tipo fondo | Tipo trabajador           | Cargo     | Institución |
      | CP0107         | 07787855 | pruebascalidad.arqti1@sura.pe | 999999999 | Profuturo  | Fondo 3    | Dependiente (En planilla) | Consultor | onp         |

  @Escenario7 @TraspasoExitoso @Happy
  Scenario Outline: <Caso de Prueba> El usuario realiza su traspaso a AFP integra nacionalidad EEUU  exitosamente
    Given que el usuario está en la página principal
    And el usuario acepta el cookis
    When el usuario hace clic en el botón de Hazte cliente
    And el usuario hace clic en el botón Cámbiarme aquí "De la Cabecera"
    And el usuario ingresa "<DNI>" en DNI
    And el usuario ingresa "<correo>" en Correo Electrónico
    And el usuario ingresa "<correo>" en Confirmar Correo Electrónico
    And el usuario ingresa "<celular>" en Celular
    And el usuario "marca" el check de mejores oportunidades de ahorro e inversión
    And el usuario sigue el proceso haciendo clic en el botón Continuar
    And el usuario selecciona que "Sí" vive en la dirección de su DNI
    And el usuario hace clic en continuar
    And el usuario selecciona "<AFP actual>" como AFP actual
    And el usuario selecciona "<Tipo fondo>" como su Tipo de Fondo
    And el usuario selecciona "<Tipo trabajador>" como su Tipo de trabajador
    And el usuario hace clic en continuar
    And el usaurio hace clic en el Check: Tengo nacionalidad EEUU, Reidente, Ciudadano o +180 Días en EEUU
    And el usuario hace clic en el Check: Acepto estar informado sobre la rentabilidad y comisiones de AFP Integra
    And el usuario hace clic en continuar
    Then el usuario valida que está en la página: Firma tu contrato con un selfie

    @CP0108_Traspaso_nacionalidad_EEUU @CP0108
    Examples:
      | Caso de Prueba | DNI      | correo                        | celular   | AFP actual | Tipo fondo | Tipo trabajador           |
      | CP0108         | 07787855 | pruebascalidad.arqti1@sura.pe | 999999999 | Profuturo  | Fondo 3    | Dependiente (En planilla) |

  @Escenario8 @TraspasoExitoso @Happy
  Scenario Outline: <Caso de Prueba> El usuario realiza su traspaso a AFP integra todas las opciones exitosamente
    Given que el usuario está en la página principal
    And el usuario acepta el cookis
    When el usuario hace clic en el botón de Hazte cliente
    And el usuario hace clic en el botón Cámbiarme aquí "De la Cabecera"
    And el usuario ingresa "<DNI>" en DNI
    And el usuario ingresa "<correo>" en Correo Electrónico
    And el usuario ingresa "<correo>" en Confirmar Correo Electrónico
    And el usuario ingresa "<celular>" en Celular
    And el usuario "marca" el check de mejores oportunidades de ahorro e inversión
    And el usuario sigue el proceso haciendo clic en el botón Continuar
    And el usuario selecciona que "Sí" vive en la dirección de su DNI
    And el usuario hace clic en continuar
    And el usuario selecciona "<AFP actual>" como AFP actual
    And el usuario selecciona "<Tipo fondo>" como su Tipo de Fondo
    And el usuario selecciona "<Tipo trabajador>" como su Tipo de trabajador
    And el usuario hace clic en continuar
    And el usaurio hace clic en el Check: Realizó alguna actididad economica adicional
    And el usuario ingresa "<Actividad Económica>" como su actividad económica adicional
    And el usaurio hace clic en el Check: Cargo público nacional o internacional
    And el usuario ingresa "<Cargo>" como su Cargo
    And el usuario ingresa "<Institución>" como su Institución
    And el usaurio hace clic en el Check: Tengo nacionalidad EEUU, Reidente, Ciudadano o +180 Días en EEUU
    And el usuario hace clic en el Check: Acepto estar informado sobre la rentabilidad y comisiones de AFP Integra
    And el usuario hace clic en continuar
    Then el usuario valida que está en la página: Firma tu contrato con un selfie

    @CP0109_Traspaso_Exitoso_Todas_Las_Opciones @CP0109
    Examples:
      | Caso de Prueba | DNI      | correo                        | celular   | AFP actual | Tipo fondo | Tipo trabajador           | Actividad Económica | Cargo     | Institución |
      | CP0109         | 07787855 | pruebascalidad.arqti1@sura.pe | 999999999 | Profuturo  | Fondo 3    | Dependiente (En planilla) | Consultor           | Consultor | onp         |