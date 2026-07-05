/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Ejercicio;

import java.util.ArrayList;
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
        int op;
        ArrayList<MaterialBiblioteca> materiales = new ArrayList<>();
        MaterialBiblioteca material = null;
        do{
            System.out.println("---MENU DE OPCIONES---");
            System.out.println("1. Ingresar Libro");
            System.out.println("2. Ingresar Revista");
            System.out.println("3. Ingresar DVD");
            System.out.println("4. Ingresar Diccionario");
            System.out.println("5. Mostrar Materiales");
            System.out.println("6. Salir");
            System.out.print("Ingrese la Opcion: ");
            op = sc.nextInt();
            sc.nextLine();
            switch(op){
                case 1 ->{
                    material = new Libro();
                    System.out.println("Ingrese la informacion del Libro:");
                    System.out.print("Titulo: ");
                    material.setTitulo(sc.nextLine());
                    System.out.print("Categoria: ");
                    material.setCategoria(sc.nextLine());
                    System.out.print("Cantidad Prestada: ");
                    material.setCantidad(sc.nextInt());
                    sc.nextLine();
                    materiales.add(material);
                }
                case 2 ->{
                    material = new Revista();
                    System.out.println("Ingrese la informacion de la Revista:");
                    System.out.print("Titulo: ");
                    material.setTitulo(sc.nextLine());
                    System.out.print("Categoria: ");
                    material.setCategoria(sc.nextLine());
                    System.out.print("Cantidad Prestada: ");
                    material.setCantidad(sc.nextInt());
                    sc.nextLine();
                    materiales.add(material);
                }
                case 3 ->{
                    material = new DVD();
                    System.out.println("Ingrese la informacion del DVD:");
                    System.out.print("Titulo: ");
                    material.setTitulo(sc.nextLine());
                    System.out.print("Categoria: ");
                    material.setCategoria(sc.nextLine());
                    System.out.print("Cantidad Prestada: ");
                    material.setCantidad(sc.nextInt());
                    sc.nextLine();
                    materiales.add(material);
                }
                case 4 ->{
                    material = new Diccionario();
                    System.out.println("Ingrese la informacion del Diccionario:");
                    System.out.print("Titulo: ");
                    material.setTitulo(sc.nextLine());
                    System.out.print("Categoria: ");
                    material.setCategoria(sc.nextLine());
                    System.out.print("Cantidad Disponible: ");
                    material.setCantidad(sc.nextInt());
                    sc.nextLine();
                    materiales.add(material);
                }
                case 5 ->{
                    for(MaterialBiblioteca m : materiales){
                        m.mostrarDatos();
                    }
                }
                case 6 ->{
                    System.out.println("Saliendo del Programa...");
                }
                default ->{
                    System.out.println("Opcin no valida");
                }
            }
        }while(op!=6);
        sc.close();
    }
  
}
