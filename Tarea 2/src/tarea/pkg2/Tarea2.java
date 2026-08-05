/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea.pkg2;

import java.util.Scanner;

/**
 *
 * @author EVGA
 */
public class Tarea2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la base del rectangulo: ");
        int base = sc.nextInt();

        System.out.print("Ingrese la altura del rectangulo: ");
        int altura = sc.nextInt();

        int area = base * altura;
        int perimetro = 2 * (base + altura);

        System.out.println("El area del rectangulo es: " + area);
        System.out.println("El perimetro del rectangulo es: " + perimetro);
        System.out.println("");

        System.out.print("Ingrese el radio del circulo: ");
        double radio = sc.nextDouble();

        double areacirculo = Math.PI * Math.pow(radio, 2);
        double circunferencia = 2 * Math.PI * radio;

        System.out.println("El area del circulo es: " + area);
        System.out.println("La circunferencia del circulo es: " + circunferencia);
        System.out.println("");

        System.out.print("Ingrese el capital inicial: ");
        double capital = sc.nextDouble();
        System.out.print("Ingrese la tasa de interes anual (%): ");
        int tasa = sc.nextInt();
        System.out.print("Ingrese el tiempo en anios: ");
        int tiempo = sc.nextInt();

        double interes = (capital * tasa * tiempo) / 100;

        System.out.println("El interes generado es: " + interes);
        
    }//fin  tarea trabajo 1
    
}//fin 
