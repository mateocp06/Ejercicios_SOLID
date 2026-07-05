/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Ejercicio;

import java.util.Scanner;

/**
 *
 * @author PC
 */
public class Ejercicio {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);

    Bebida bebida = null;
    IPrecio precio = null;
    int opcion2;
    int op;
    do {
        System.out.println("---MENU DE OPCIONES---");
        System.out.println("1. Registrar Compra");
        System.out.println("2. Mostrar Compra");
        System.out.println("3. Salir");
        System.out.print("Ingrese la Opcion: ");
        op = sc.nextInt();
        sc.nextLine();
        switch(op){
            case 1 ->{
                bebida = new Bebida();
                System.out.println("Ingrese la siguiente informacion:");
                System.out.print("Nombre del Cliente: ");
                bebida.setNombreCliente(sc.nextLine());
                System.out.print("Tamaño (Pequeño/Mediano/Grande): ");
                bebida.setTamaño(sc.nextLine());
                System.out.print("Cantidad: ");
                bebida.setCantidad(sc.nextInt());
                sc.nextLine();
                System.out.println("Tipo de Bebida:");
                System.out.println("1. Cafe Americano");
                System.out.println("2. Capuccino");
                System.out.println("3. Latte");
                System.out.print("Seleccione: ");
                opcion2 = sc.nextInt();
                sc.nextLine();
                switch(opcion2){
                    case 1 ->{
                        precio = new CafeAmericano();
                    }
                    case 2 ->{
                        precio = new Capuccino();
                    }
                    case 3 ->{
                        precio = new Latte();
                    }
                    default ->{
                        System.out.println("Opcion No Valida");
                    }
                }
            }
            case 2 ->{
                MostrarDatos mostrar = new MostrarDatos(precio);
                mostrar.reporte(bebida);
            }
            case 3 ->{
                System.out.println("Saliendo del Programa...");
            }
            default ->{
                System.out.println("Opcion Invalida");
            }
        }
    }while(op!=3);
    sc.close();
    }
}
