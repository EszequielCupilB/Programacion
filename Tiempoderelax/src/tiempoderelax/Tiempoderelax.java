/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tiempoderelax;

import java.util.Scanner;

/**
 *
 * @author EVGA
 * Objetivos
 * 1. Seleccion multiple
 * a.estructura
 * b.tipo de condicion
 * 2. formato de caneda (printf)
 */
public class Tiempoderelax {

    /**
     * Desarrolar algoritmo que me permita escoger un pais a visitar. 
     * Posterior a ello, debemos nosotros escoer las posibles ciudades
     * a recprrer, sin embargo, solo se puede una ciudad.
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // codigo aqui 
        Scanner sc = new Scanner(System.in);

        int seleccionMenu = 0;

        System.out.println("agencia de viajes");
        System.out.printf("|%20s| |%-20s| \n", "tanias travel", "buen viaje");
        System.out.println("---------------------------------------");
        System.out.println("1. Japon");
        System.out.println("2. Francia");
        System.out.println("3. Nueva Zelanda");
        System.out.println("4. Canada");
        System.out.print("respuesta");
        seleccionMenu = sc.nextInt();
        char seleccionsubmenu = '@';

        /*
        if/else -> rango devalores
        switch -> igualdad/todas las opciones estan mismo nivel
         */
        switch (seleccionMenu) {
            case 1:
                System.out.println("Nihon e yokoso");
                System.out.println("Bienvenido a Japon");
                System.out.println("-------------------");
                System.out.println("A. Osaka");
                System.out.println("B. Tokio");
                System.out.println("C. Kioto");
                System.out.print("respuesta");
                sc.nextLine();// Limpieza de buffer
                seleccionsubmenu = sc.nextLine().toUpperCase().charAt(0);
                switch (seleccionsubmenu) {
                    case 'A':
                        System.out.println("Super Nintendo Wordl Tour");
                        break;
                    case 'B':
                        System.out.println("Car meet");
                        break;
                    case 'C':
                        System.out.println("Pabellon dorado");
                        break;
                    default:
                        System.out.println("Cualquier ciudad");
                        System.out.println("Por que no esta la opcion");
                        System.out.println("que escogiste");
                        break;

                }// Fin de swtichsubmenu
                break;
            case 2:
                System.out.println("Bienvenue en France");
                System.out.println("Bienvenido a Francia");
                System.out.println("---------------------");
                System.out.println("1. Paris");
                System.out.println("2. Marsella");
                System.out.println("3. Lyon");
                sc.nextLine();
                seleccionsubmenu = sc.nextLine().charAt(0);
                switch (seleccionsubmenu){
                    case '1':
                        System.out.println("Torre Eiffel");
                        break;
                    case '2':
                        System.out.println("Palacio de Marsella");
                        break;
                    case '3':
                        System.out.println("El  estadio");
                        break;
                    default:
                        System.out.println("Lea ombre, no esta la opcion esa");
                        break;
                }//fin submenu francia
                
                break;
            case 3:
                System.out.println("Nau mai, haere mai");
                System.out.println("Bienvenido a Nueva Zelanda");
                System.out.println("---------------------------");
                System.out.println("A. Sky Tower");
                System.out.println("B. Hogbbiton");
                System.out.println("C. Mildfort Sound");
                System.out.println("Respuesta: ");
                sc.nextLine();
                seleccionsubmenu = sc.nextLine().toUpperCase().charAt(0);
                
                  if(seleccionsubmenu == 'A'){
                    System.out.printf("%s Sky Tower %s","\u001B[31m","\u001B[0m");
                    
                }else if(seleccionsubmenu =='B'){
                    System.out.printf("%s Hogbbiton %s","\u001B[32m","\u001B[0m");
                    
                }else if(seleccionsubmenu =='C'){
                    System.out.printf("%s Hogbbiton %s","\u001B[34m","\u001B[0m");
                }
                else{
                    System.out.println("Usted no lee va?!!!");
                }//finsubmenu nueva zelanda  
                
                break;
            case 4:
                System.out.println("Welcome to Canada");
                System.out.println("Bienvenido a Canada");
                break;
        }// Fin de switch menu
       
    
    
    
    } //Fin main
    
       
    
    
}// Fin de clase
