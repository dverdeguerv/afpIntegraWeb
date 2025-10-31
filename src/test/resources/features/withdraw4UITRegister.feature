Feature: Registro de Solicitud Retiro 4 UIT
  Como usuario de la aplicación web
  Quiero iniciar sesión con mis credenciales válidas
  Para acceder a mi Agencia Digital y registrar una solicitud de retiro de hasta 4 UIT

  Scenario Outline: <Caso de Prueba> - Registrar una solicitud entidad Peruana
    Given que el usuario está en la página de inicio de sesión
    When el usuario selecciona el tipo de documento "<Tipo Documento>"
    And el usuario ingresa el número de documento "<Número Documento>" y contraseña "<Contraseña>"
    And el usuario hace clic en el botón de inicio de sesión
    And el usuario hace clic en Solicitar Retiro
    And el usuario ingresa el monto que desea retirar de "<Monto>" soles
    And el usuario selecciona donde quiere enviar su dinero: "Enviar todo a un banco"
    And el usuario hace clic en Continuar para ingresar la info. de su banco
    And el usuario selecciona donde quiere recibir su dinero: "Entidad financiera en Perú"
    And el usuario ingresa los datos de su domicilio ("Departamento"): "<Departamento>"
    And el usuario ingresa los datos de su domicilio ("Provincia"): "<Provinicia>"
    And el usuario ingresa los datos de su domicilio ("Distrito"): "<Distrito>"
    And el usuario ingresa su dirección: "<Dirección>"
    And el usuario selecciona "Depósito en mi cuenta" para ingresar datos de su banco
    And el usuario selecciona su banco: "<Banco>" y su nro. cta. soles: "<Nro. Cta. Soles>"
    And el usuario hace clic en Continuar para ver el detalle
    When el usuario hace click en Registrar mi solicitud
    Then el usuario valida que su solicitud se ha registrado con éxito

    @CP0118
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | Monto | Departamento | Provinicia | Distrito | Dirección                    | Banco  | Nro. Cta. Soles |
      | CP0118         | DNI            | 43003111         | Cercania2025 | 1     | LA LIBERTAD  | TRUJILLO   | TRUJILLO | Calle #123 urb. Urbanización | BanBif | aleatorio       |


  Scenario Outline: <Caso de Prueba> - Registrar una solicitud entidad Extranjera
    Given que el usuario está en la página de inicio de sesión
    When el usuario selecciona el tipo de documento "<Tipo Documento>"
    And el usuario ingresa el número de documento "<Número Documento>" y contraseña "<Contraseña>"
    And el usuario hace clic en el botón de inicio de sesión
    And el usuario hace clic en Solicitar Retiro
    And el usuario ingresa el monto que desea retirar de "<Monto>" soles
    And el usuario selecciona donde quiere enviar su dinero: "Enviar todo a un banco"
    And el usuario hace clic en Continuar para ingresar la info. de su banco
    And el usuario selecciona donde quiere recibir su dinero: "Entidad financiera en el extranjero"
    And el usuario selecciona como su pais de residencia: "<Pais>"
    And el usuario ingresa su ciudad de residencia: "<Ciudad>"
    And el usuario ingresa su dirección de residencia: "<Dirección>"
    And el usuario ingresa los datos bancario de su país (Banco destino): "<Banco Destino>"
    And el usuario ingresa los datos bancario de su país (Ciudad de banco destino): "<Ciudad Banco Destino>"
    And el usuario ingresa los datos bancario de su país (Nombres registrados en el banco): "<Nombre Registrado Banco>"
    And el usuario ingresa los datos bancario de su país (Apellidos registrados en el banco): "<Apellido Registrado Banco>"
    And el usuario selecciona los datos de su cuenta (Moneda para transferencia): "<Moneda>"
    And el usuario selecciona los datos de su cuenta (Tipo de cuenta): "<Tipo Cuenta>"
    And el usuario ingresa su número de cuenta estino: "<Nro Cuenta Destino>"
    And el usuario selecciona los datos de su cta. (Tipo SWIFT o BIC): "<Tipo SWIFT o BIC>" con el núm: "<Num Tipo SWIFT o BIC>"
    And el usuario selecciona los datos de su cta. (Tipo ABA o IBAN): "<Tipo ABA o IBAN>" con el núm: "<Num Tipo ABA o IBAN>"
    And el usuario selecciona los datos de su cta. (Tipo CLABE o Transit Number): "<Tipo CLABE o Transit Number>" con el núm: "<Num Tipo CLABE o Transit Number>"


#    And el usuario ingresa los datos de su domicilio ("Provincia"): "<Provinicia>"
#    And el usuario ingresa los datos de su domicilio ("Distrito"): "<Distrito>"
#    And el usuario ingresa su dirección: "<Dirección>"
#    And el usuario selecciona "Depósito en mi cuenta" para ingresar datos de su banco
#    And el usuario selecciona su banco: "<Banco>" y su nro. cta. soles: "<Nro. Cta. Soles>"

#    And el usuario hace clic en Continuar para ver el detalle
#    When el usuario hace click en Registrar mi solicitud
#    Then el usuario valida que su solicitud se ha registrado con éxito

    @CP0119
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | Monto | Pais  | Ciudad | Dirección                    | Banco Destino | Ciudad Banco Destino | Nombre Registrado Banco | Apellido Registrado Banco | Moneda | Tipo Cuenta | Nro Cuenta Destino | Tipo SWIFT o BIC | Num Tipo SWIFT o BIC | Tipo ABA o IBAN | Num Tipo ABA o IBAN | Tipo CLABE o Transit Number | Num Tipo CLABE o Transit Number |
      | CP0118         | DNI            | 43003111         | Cercania2025 | 371   | Chile | Arica  | Calle #123 urb. Urbanización | Falabella     | Atacama              | Falabella               | Apellido banco            | Euro   | Corriente   | 1234567890         | BIC              | 123456789            | No aplica       |                     | No aplica                   |                                 |


