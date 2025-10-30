Feature: Registro de Solicitud Retiro 4 UIT
  Como usuario de la aplicación web
  Quiero iniciar sesión con mis credenciales válidas
  Para acceder a mi Agencia Digital y registrar una solicitud de retiro de hasta 4 UIT

  Scenario Outline: <Caso de Prueba> - Registrar una solicitud entidad Peruana
    Given que el usuario está en la página de inicio de sesión
    When el usuario selecciona el tipo de documento "<Tipo Documento>"
    And el usuario ingresa el número de documento "<Número Documento>" y contraseña "<Contraseña>"
    And el usuario hace clic en Solicitar Retiro
    And el usuario ingresa el monto que desea retirar de "<Monto>" soles
    And el usuario selecciona donde quiere enviar su dinero: "Enviar todo a un banco"
    And el usuario hace clic en Continuar para ingresar la info. de su banco
    And el usuario selecciona donde quiere recibir su dinero: "Entidad financiera en Perú"
    And el usuario ingresa los datos de su domicilio ("Departamento"): "<Departamento>"
    And el usuario ingresa los datos de su domicilio ("Provinicia"): "<Provinicia>"
    And el usuario ingresa los datos de su domicilio ("Distrito"): "<Distrito>"
    And el usuario ingresa los datos de su domicilio ("Dirección"): "<Dirección>"
    And el usuario selecciona "Depósito en mi cuenta" para ingresar datos de su banco
    And el usuario selecciona su banco: "<Banco>" y su nro. cta. soles: "<Nro. Cta. Soles>"
    And el usuario hace clic en Continuar para ver el detalle
    When el usuario hace click en Registrar mi solicitud
    Then el usuario valida que su solicitud se ha registrado con éxito


    @CP0118
    Examples:
      | Caso de Prueba | Tipo Documento | Número Documento | Contraseña   | Monto | Departamento | Provinicia | Distrito | Dirección                    | Banco  | Nro. Cta. Soles |
      | CP0118         | DNI            | 03642715         | Cercania2025 | 1     | LA LIBERTAD  | TRUJILLO   | TRUJILLO | Calle #123 urb. Urbanización | BanBif | aleatorio       |

