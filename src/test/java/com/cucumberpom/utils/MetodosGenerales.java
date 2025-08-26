package com.cucumberpom.utils;

import java.io.*;
import java.util.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;


public class MetodosGenerales {
	
	//Metodo statico que recibe la ruta del archivo excel, busca fila disponible "Disponible"
	public static Map<String, String> obtenerRegistroDisponibleYMarcarUsado(String rutaArchivo){
		
		//Mapa donde se almancenara la informacion de la fila encontrada (clave= nombre columna, valor = valor celda)
		Map<String, String> filaLeida = new HashMap<>();
		
		try (
		   //Abre el archivo excel indicado en "rutaArchivo"
		   FileInputStream fis = new FileInputStream(rutaArchivo);
				
		   Workbook workbook = new XSSFWorkbook(fis))
				
	        //Crea un objeto Workbook para leer archivos excel
		   //XSSFWorkbook workbook = new XSSFWorkbook(fis))
		{
			//Optener la primera hoja del archivo excel
			Sheet sheet= workbook.getSheetAt(0);
			
			//Lee la primera fila, que corresponde al encabezado con los nombres de la columna
			Row encabezado = sheet.getRow(0);
			
			//Busca el indice de la columna llamada "Estado"
			int colEstado = obtenerIndiceColumna(encabezado, "Estado");
			
			//Si no encuentra la columna "Estado", muestra error y retorna el mapa vacio.
			if(colEstado == -1) {
				System.err.println("No se encontro la columna estado");
				return filaLeida;
			}
			
			//Recorre todas las filas empezando desde la segunda (indice 1), porque la primera es el encabezado
			for(int i = 1; i<=sheet.getLastRowNum(); i ++){
				Row fila = sheet.getRow(i);
				if(fila == null)continue;// si la fila es nula(vacia) pasa a la siguiente. si hay dato no sigue como es nuestro caso
				
				// Obtiene la celda correspondiente a la columna estado.
				Cell estadoCell = fila.getCell(colEstado);
				if(estadoCell == null) continue;// si la celda es nula, sigue con la siguiente fila, si hay dato se queda ahi.
				
				// Se asegura de que el valor de la celda se lea como texto.
				estadoCell.setCellType(CellType.STRING);
				String estado = estadoCell.getStringCellValue().trim();// obtiene el estado limpio de espacios
				
				//si el estado es "Disponible" 
				if("Disponible".equalsIgnoreCase(estado)) {
					//Lee todos los valores de la fila y los guarda en el mapa junto con su nombre de columna
					for(int j = 0; j<encabezado.getLastCellNum(); j++) {
						String clave = encabezado.getCell(j).getStringCellValue().trim();
						Cell valorCell = fila.getCell(j);
						
						if(valorCell == null) continue;//si la celda esta vacia la omite						
						valorCell.setCellType(CellType.STRING);
						String valor = valorCell.getStringCellValue().trim();
						filaLeida.put(clave, valor);																		
					}break;	
					
				  }							
			   }	
			}	catch(Exception e) {
				e.printStackTrace();//Muestra cualquier error que ocurra al leer el archivo 
			}
		return filaLeida;
		}
		
	
	
	private static int obtenerIndiceColumna(Row encabezado,String nombreColumna) {
		for(int i=0; i<encabezado.getLastCellNum(); i++) {
			Cell cell = encabezado.getCell(i);
			if(cell !=null && cell.getStringCellValue().trim().equalsIgnoreCase(nombreColumna)) {
				return i;
				}
			}
		return-1;
		}
	
	//Este metodo busca el primer registro disponible y lo cambia por usado
	
	public static void marcarPrimerDisponibleComoUsado(String rutaArchivo) {
		
		try(FileInputStream fis = new FileInputStream(new File(rutaArchivo));
				Workbook workbook = new XSSFWorkbook(fis)) {
				
					Sheet sheet = workbook.getSheetAt(0);
					Row encabezado = sheet.getRow(0);
					int colEstado = -1;
					
					// Buscar la columna estado
					for (int i= 0; i< encabezado.getLastCellNum(); i ++) {
						Cell cell = encabezado.getCell(i);
						if(cell!= null && cell.getStringCellValue().trim().equalsIgnoreCase("Estado")) {
							colEstado=i;
							break;
						}
					}
					
					if(colEstado == -1)return;
					//Buscar la primera fila con estado = Disponible
					for (int i =1; i <=sheet.getLastRowNum(); i ++) {
						Row fila = sheet.getRow(i);
						if(fila == null)continue;
						
						Cell estadoCell= fila.getCell(colEstado);
						if (estadoCell== null) continue;
						
						estadoCell.setCellType(CellType.STRING);
						String estado = estadoCell.getStringCellValue().trim();
						
						if("Disponible".equalsIgnoreCase(estado)) {
							estadoCell.setCellValue("Usado");
							
							try(FileOutputStream fos = new FileOutputStream(new File(rutaArchivo))){
								workbook.write(fos);
							}
							break;
						}
					}
					
				}	catch(Exception e) {
					e.printStackTrace();
				}
	
	}
	
	public static void recorrerCombo(WebDriver driver , int numeroCombo) {
		Actions actions = new Actions(driver);
		for (int i=1; i <= numeroCombo;i++) {
			actions.sendKeys(Keys.ARROW_DOWN).perform();
		}
		actions.sendKeys(Keys.ENTER).perform();
	}
	
	}

	

