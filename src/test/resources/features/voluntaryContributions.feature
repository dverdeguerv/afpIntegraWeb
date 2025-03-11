@AV
Feature: Aportes Voluntarios

  @AV_SFP
  Scenario Outline: El usuario abre una cuenta de aportes voluntarios sin fin previsional
    Given que el usuario está en la página de inicio de sesión
    When el usuario selecciona el tipo de documento "<tipo documento>"
    And  el usuario ingresa el nombre de usuario "<usuario>"
    And  el usuario ingresa la contraseña "<contraseña>"
    And  el usuario hace clic en el botón de inicio de sesión
    And  el usuario cierra va ventana modal informativa
    And  el usuario hace clic en el botón Mis trámites del menu
    And  el usuario selecciona la opción Abre o deposita a tu cuenta de Aportes Voluntarios
    And  el usuario hace clic a Empecemos
    And  el usuario selecciona Abrir Una Cuenta "Con Aportes Voluntarios Sin Fin Previsional"
    And  el usuario hace clic en Continuar
    And  el usuario elige el tipo de fondo "<tipo fondo>"
    And  el usuario hace clic en Abrir Cuenta
    And  el usuario hace clic en Realizar depósito
    And  el usuario elige el deposito "recurrente"

    Examples:
      | tipo documento | usuario    | contraseña   | tipo fondo |
      | CIE            | 0962710232  | Cercania2024 | Fondo 3    |

  @AV_CFP
  Scenario Outline: El usuario abre una cuenta de aportes voluntarios con fin previsional
    Given que el usuario está en la página de inicio de sesión
    When el usuario selecciona el tipo de documento "<tipo documento>"
    And  el usuario ingresa el nombre de usuario "<usuario>"
    And  el usuario ingresa la contraseña "<contraseña>"
    And  el usuario hace clic en el botón de inicio de sesión
    And  el usuario cierra va ventana modal informativa
    And  el usuario hace clic en el botón Mis trámites del menu
    And  el usuario selecciona la opción Abre o deposita a tu cuenta de Aportes Voluntarios
    And  el usuario hace clic a Empecemos
    And  el usuario selecciona Abrir Una Cuenta "Con Aportes Voluntarios Sin Fin Previsional"
    And  el usuario hace clic en Continuar
    And  el usuario elige el tipo de fondo "<tipo fondo>"
    And  el usuario hace clic en Abrir Cuenta

    Examples:
      | tipo documento | usuario    | contraseña   | tipo fondo |
      | CIA            | 72777884   | Cercania2024 | Fondo 3    |
