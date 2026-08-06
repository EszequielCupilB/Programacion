/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cuentaderestaurante;

import java.util.Scanner;





/**
 *
 * Objetivo
 * 1. Conocer las diferentes tipos de ciclos de repetcion
 * 2. Analizar los componentes de todo ciclo de repeticion
 * 3. Construir un algoritmo con un ciclo de repeticion
 * @author EVGA
 */
public class Cuentaderestaurante {

    /**
     * @param args the command line arguments
     * Desarrolar un algoritmo que simule la cuenta de un restaurante
     * que se tiene que pagar en un grupo de amigos (7) dividido
     * en partes iguales.
     */
    /*
    cilo de repeticion
    1. While
    2. Do-while
    3. For
    4. Foreach
    
    Componentes de ciclos de repeticion
    1. variable de control -> valor de inicio
    2. condicion -> limite de repeticion
    todo ciclo de ejecuta y repite siempre y cuando la condicion se mantenga
    verdadera, si se vuelve falsa no ingresa
    3. modificador de la variable de control
    */
    public static void main(String[] args) {
        // TODO code application logic here
       Scanner sc = new Scanner(System.in);
       double promediopago = 0;
       int gastoindividual = 0;
       
       int numpersona = 1; // variable de control
       int gastoacumulado = 0;
       
      //condicion -> variable de control con limite       
       while(numpersona<8){
       // intrucciones a repetir
           System.out.printf("persona %d. cuanto consumiste?",numpersona);
           gastoindividual = sc.nextInt();
           
           gastoacumulado += gastoindividual;
           System.out.printf("P: %d \tgasto ind: %d\tgasto acum: %d",numpersona,gastoindividual,gastoacumulado);
           System.out.println("");
           //modificador
           //opcion #1
           //numpersona +=; //numpersona = numpersona + 1;
           
           //opcion #2   
           numpersona++;
       }//fin de while
       numpersona--;
        System.out.printf("\ntotal personas: %d", numpersona);
       promediopago = gastoacumulado/ numpersona;
       
        System.out.printf("\ngasto promedio x persona: %.2f",promediopago);
       
    }//fin main
    
}//fin clase
