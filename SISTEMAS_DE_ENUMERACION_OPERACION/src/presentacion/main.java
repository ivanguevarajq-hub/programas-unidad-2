/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package presentacion;

import java.util.Scanner;
import entidades.Numero;
import logica.Suma;

/**
 *
 * @author fenix
 */
public class main {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        String opcion; 
        
        System.out.println("=========== CALCULADORA DE SISTEMAS NUMERICOS (PUNTO 2) ===========");
        System.out.println("Ingrese los numeros con su respectiva base al final (b, o/q, d, h)");

        do {
            Numero n1 = null;
            String texto1;

            do {
                System.out.print("Ingrese el primer numero: ");
                texto1 = sc.nextLine();
                n1 = Numero.numeroCasting(texto1);

                if (n1 == null) {
                    System.out.println("-> [ERROR] El numero '" + texto1 + "' es incorrecto o no coincide con su base. Intente de nuevo.\n");
                }
            } while (n1 == null);

            Numero n2 = null;
            String texto2;

            do {
                System.out.print("Ingrese el segundo numero: ");
                texto2 = sc.nextLine();
                n2 = Numero.numeroCasting(texto2);

                if (n2 == null) {
                    System.out.println("-> [ERROR] El numero '" + texto2 + "' es incorrecto o no coincide con su base. Intente de nuevo.\n");
                }
            } while (n2 == null);

            Suma suma = new Suma(n1, n2);

            System.out.println("\n--------- RESULTADOS DE LA SUMA ---------");
            System.out.println("En la base del 1er numero (" + n1.getBase() + "): " + suma.resultado1().toString());

            if (n1.getBase() != n2.getBase()) {
                System.out.println("En la base del 2do numero (" + n2.getBase() + "): " + suma.resultado2().toString());
            }

            System.out.println("\n------------------------------------------------------------");
            
            do {
                System.out.print("Desea realizar otra suma? (S para continuar, N para salir): ");
                opcion = sc.nextLine().toLowerCase(); 
                
                if (!opcion.equals("s") && !opcion.equals("n")) {
                    System.out.println("-> [ERROR] Opcion no valida. Por favor, ingrese unicamente 'S' o 'N'.\n");
                }
                
            } while (!opcion.equals("s") && !opcion.equals("n"));
            
            System.out.println(); 

        } while (!opcion.equals("n"));
        
    }
}
