Feature: Registro de Estudiantes en el formulario DEMOQOA
como usuario del la pagina DEMOQ0A
  QUIERO LLENAR DATOS


  Scenario: Registro exitoso con campos obligatorios
    Given el usuario navega en la pagina DEMOQOA
    When completa el campo  Name con "raul"
    And completa el campo apellido con "flores"
    And completa el campo genero con "Male"
    And completa el campo numro con "9128190121"
    And click en submit
    Then el formulario debe mostrar el mensaje de registro exitoso


  Scenario: Registro con campos adicionales
    Given el usuario navega en la pagina DEMOQOA
    When completa el campo  Name con "lucho"
    And completa el campo apellido con "Lope"
    And completa el campo Email con "lucho.lopez@test.com"
    And completa el campo genero con "Male"
    And completa el campo numro con "9128162819"
    And selecciona el hobbie "Reading"
    And completa el campo Current Address con "lima,jiron union 21"
    And click en submit
    Then el formulario debe mostrar el mensaje de registro exitoso


Scenario:  Validación de formulario incompleto
Given el usuario navega en la pagina DEMOQOA
  When completa el campo  Name con "raul"
And click en submit
