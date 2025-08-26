Feature: Crear empleado en Pim

Scenario: Ingreso al sistema en Pim y creo un empleado
Given Que el usuario esta en el Home page
When Verificar que el usuario este en el Home Page 
Then El usuario ingresa las credenciales
Then El usuario ingrea al modulo PIM
Then El usuario hace clic en ingresar empleado
And El usuario ingresa el nombre completo y ID del empleado
And El usuario guarda el formulario con los datos