/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package seleccion.de.vehiculos;

import java.util.Scanner;

/**
 *
 * @author EVGA
 * objetivo
 * estructura de seleccion
 * 1. estructura o formato
 *      a. palabras claves ---> if..... else
 *      b .bloque
 *      c. terminaciones--> no se termina con ";"
 *      d.condiciones---> valores a comparar
 * 2. tipos de seleccion
 *      a. simple
 *      b. doble
 * 3. condiciones
 *      a. tipos de condiciones
 * i.   > mayor
 * ii.  < menor
 * iii. <= menor o igual
 * iv. == igual (dos signos igual juntos)
 * vi. 
 *      b. tipos de comparaciones
 */
public class SeleccionDeVehiculos {

    /**
     * @param args the command line arguments
     * Desarrolar un algoritmo que me permita determinar los siguientes elementos
     * de un vehiculo:
     * a. si el tamaño del tanque de combustible agarra mas de 30 litros (dato numerico)
     * b. El tipo de combustible si es o no diesel(dato tipo caracter)
     * c. si es energeticamente eficiente y ecologico su combustible (dato cadena)
     */
    public static void main(String[] args) {
        //
        Scanner entrada = new Scanner (System.in);
        int cantidadlitros=0;
        char respuestatipo = 'a';
        String respuestacadena = "john doe";
        
        System.out.println("me dijieron que eres duenio de un vehiculo \"verde\"");
        System.out.println("tienes que echarle biodiesel");
        System.out.println("cuantos litros agarra");
        cantidadlitros = entrada.nextInt();
        if(cantidadlitros >= 30){
            // condicion verdadero
            System.out.println("es un vehiculo con");
            System.out.println("grandes capacidades");
            System.out.println("seguro la factura es alta");            
        }
        System.out.println("");
        entrada.nextLine();
        System.out.println("tu vehiculo es diesel? (x = si, y = no)");
        respuestatipo = entrada.nextLine().charAt(0);
                
          if(respuestatipo =='x'){
              System.out.println("si es diesel verde");
              System.out.println("diesel combinado con ethanol");
              System.out.println("se saca del maiz");
        }
        else
        {
              System.out.println("uyyy... eres anticlimatico");
              System.out.println("calentamiento global");
              
          }
          System.out.println("");
          System.out.println("tu carro es energeticamente eficiente");
          respuestacadena = entrada.nextLine();
          System.out.printf("respuesta ingresada: %s",respuestacadena);
          
          System.out.println("\nseguro que es asi?");
          respuestacadena = entrada.nextLine().toUpperCase();
          System.out.printf("respuesta ingresada: %s",respuestacadena);
          
          System.out.println("\n100% seguro?");
          respuestacadena = entrada.next().toLowerCase();
          System.out.printf("respuesta ingresada: %s", respuestacadena);
          System.out.println("");
          
          if (respuestacadena.equals("si")){
              System.out.println("excelente");
              System.out.println("amigable con el ambiiente");
          }
          else{
              System.out.println("uy, busca que se puede hacer");
          }
    }
    
}
