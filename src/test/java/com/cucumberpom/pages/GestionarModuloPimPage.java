package com.cucumberpom.pages;

import java.time.Duration;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.cucumberpom.base.BaseTest;
import com.cucumberpom.utils.MetodosGenerales;


public class GestionarModuloPimPage extends BaseTest{
	
	@FindBy(xpath = "//a[text()='Add Employee']")
    WebElement agregarEmpleado;
	
	
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));


	public GestionarModuloPimPage() {
		PageFactory.initElements(driver, this);
	}
	
	public void UsuarioIngresaAlModuloPim() throws InterruptedException {
		try {
			
			WebElement pim = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PIM']")));
					pim.click();
				
		}catch(Exception e) {
			System.out.println("Opcion no disponible");
		}
		
	}
		
		public void UsuarioHaceClicEnIngresarEmpleado() throws InterruptedException {
			try {
				
				WebElement empleado = wait.until(ExpectedConditions.elementToBeClickable(agregarEmpleado));
						empleado.click();
					
			}catch(Exception e) {
				System.out.println("Opcion no disponible");
			}
		
	}
		
		
		public void usuarioIngresaElNombreCompletoYIDDelEmpleado(){
			Map<String, String> datos = MetodosGenerales.obtenerRegistroDisponibleYMarcarUsado("src/test/resources/datos.xlsx");
			String primerNombre =  datos.get("Primer Nombre");
			String segundoNombre = datos.get("Segundo Nombre");
			String apellido = datos.get("Apellido");
			String otroId = datos.get("Cedula");
			String numeroLicenciaConduccion = datos.get("Licencia de conduccion");
			String fechaExpiracionLicencia = datos.get("Fecha expiracion Licencia");
			String fechaDeNacimiento = datos.get("Fecha de Nacimiento");
			String genero = datos.get("Genero");
			String numeroNacionalidad = datos.get("Numeronacionalidad");
			int numeroNacionalidadInt = Integer.parseInt(numeroNacionalidad);
			String estadoCivil = datos.get("Numero estado civil");
			int numeroEstadoCivilInt = Integer.parseInt(estadoCivil);

			


			//System.out.println("OOOOOOOOOOOJOOOOOOOOOOOOOOOOOOOOJOOOOOOOOOOOOOOOOO" + primerNombre + segundoNombre);
			try {				
				WebElement campoNombre =wait.until(ExpectedConditions.visibilityOfElementLocated(
						By.name("firstName")));
				WebElement campoSegundoNombre =wait.until(ExpectedConditions.visibilityOfElementLocated(
						By.name("middleName")));
				WebElement campoApellido =wait.until(ExpectedConditions.visibilityOfElementLocated(
						By.name("lastName")));
				
				campoNombre.sendKeys(primerNombre);
				campoSegundoNombre.sendKeys(segundoNombre);
				campoApellido.sendKeys(apellido);
				
				WebElement guardar1 = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > form > div.oxd-form-actions > button.oxd-button.oxd-button--medium.oxd-button--secondary.orangehrm-left-space")));
				guardar1.click();
				
				Thread.sleep(5000);
				WebElement CampoOtroId =wait.until(ExpectedConditions.visibilityOfElementLocated(
						By.xpath("//label[contains(text(),'Other Id')]/following::input[1]")));
				CampoOtroId.sendKeys(otroId);

				WebElement CampoLicenciaConduccion =wait.until(ExpectedConditions.visibilityOfElementLocated(
						By.xpath("//label[contains(text(),\"Driver's License Number\")]/following::input[1]")));
				CampoLicenciaConduccion.sendKeys(numeroLicenciaConduccion);
				
				
				WebElement CampoFechaExpiracionLicencia =wait.until(ExpectedConditions.visibilityOfElementLocated(
						By.xpath("//label[contains(text(),\"License Expiry Date\")]/following::input[1]")));
				CampoFechaExpiracionLicencia.sendKeys(fechaExpiracionLicencia);
				
				WebElement nacionalidad = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[@class=\"oxd-select-text oxd-select-text--active\"])[1]")));
				nacionalidad.click();
				
				MetodosGenerales.recorrerCombo(driver,numeroNacionalidadInt);
				
				WebElement estadoMarital = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[@class=\"oxd-select-text oxd-select-text--active\"])[1]")));
				estadoMarital.click();
				
				MetodosGenerales.recorrerCombo(driver,numeroEstadoCivilInt);

				
				WebElement CampoFechaDeNacimiento =wait.until(ExpectedConditions.visibilityOfElementLocated(
						By.xpath("//label[contains(text(),\"Date of Birth\")]/following::input[1]")));
				CampoFechaDeNacimiento.sendKeys(fechaDeNacimiento);
				
				//Validar genero
				if(genero.equalsIgnoreCase("Femenino")) {
				WebElement GeneroPersona = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//span[@class='oxd-radio-input oxd-radio-input--active --label-right oxd-radio-input'])[2]")));
				GeneroPersona.click();
				}else if(genero.equalsIgnoreCase("Masculino")) {
					WebElement GeneroPersona = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//span[@class='oxd-radio-input oxd-radio-input--active --label-right oxd-radio-input'])[1]")));
					GeneroPersona.click();	
					
				}

			}catch (Exception e) {
				System.out.println("Error al ingresar dato"+ e.getMessage());
			}
		}
		
		public void usuarioGuardaElFormularioConLosDatos() throws InterruptedException {
			try {
				
				WebElement guardar = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/form/div[4]/button")));
				guardar.click();
				Thread.sleep(5000);
				MetodosGenerales.marcarPrimerDisponibleComoUsado("src/test/resources/datos.xlsx");
				
			}catch(Exception e) {
				System.out.println("Opcion no disponible");
			}
		
}
}
