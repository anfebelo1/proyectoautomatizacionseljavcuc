package com.cucumber.stepdefinitions;

import com.cucumberpom.base.BaseTest;
import com.cucumberpom.pages.GestionarModuloPimPage;

import io.cucumber.java.en.Then;




public class GestionarModuloPimPageSteps extends BaseTest {

	GestionarModuloPimPage crearPim = new GestionarModuloPimPage();
	
	
	@Then("^El usuario ingrea al modulo PIM$")
	public void elUsuarioIngresaAlModuloPim() throws InterruptedException {	
		crearPim.UsuarioIngresaAlModuloPim();
	}
	
	@Then("^El usuario hace clic en ingresar empleado$")
	public void elUsuarioHaceClicEnIngresarEmpleado() throws InterruptedException {	
		crearPim.UsuarioHaceClicEnIngresarEmpleado();
	}

	@Then("^El usuario ingresa el nombre completo y ID del empleado$")
	public void elUsuarioIngresaElNombreCompletoYIDDelEmpleado() throws InterruptedException {	
		crearPim.usuarioIngresaElNombreCompletoYIDDelEmpleado();
	}
	
	@Then("^El usuario guarda el formulario con los datos")
	public void elUsuarioGuardaElFormularioConLosDatos() throws InterruptedException {	
		crearPim.usuarioGuardaElFormularioConLosDatos();
	}
}
