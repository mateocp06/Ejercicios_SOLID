/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Ejemplo_Practico;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author PC
 */
public class SOLID {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        Vehiculo vehiculo = null;
        GenerarReportes reporte = new GenerarReportes();
        GuardarVehiculo guardar = new GuardarVehiculo();
        ArrayList<Vehiculo> vehiculos = new ArrayList<>();
        int op;
        do {
            System.out.println("------ GARAGE ESPE ------");
            System.out.println("1. Registrar Vehiculo");
            System.out.println("2. Mostrar Vehiculos");
            System.out.println("3. Generar PDF");
            System.out.println("4. Salir");
            System.out.print("Ingrese la opcion: ");
            op = sc.nextInt();
            sc.nextLine();
            switch(op){
                case 1 ->{
                    vehiculo = new Vehiculo();
                    System.out.print("Propietario: ");
                    vehiculo.setPropietario(sc.nextLine());
                    System.out.print("Marca: ");
                    vehiculo.setMarca(sc.nextLine());
                    System.out.print("Horas de reparacion: ");
                    vehiculo.setHorasReparacion(sc.nextDouble());
                    sc.nextLine();
                    System.out.print("Costo por hora: ");
                    vehiculo.setCostoHora(sc.nextDouble());
                    sc.nextLine();
                    vehiculos.add(vehiculo);
                    guardar.guardar(vehiculo);
                }
                case 2 ->{
                    for(Vehiculo v : vehiculos){
                        reporte.mostrarVehiculo(v);
                    }
                }
                case 3 ->{
                    reporte.generarPDF(vehiculos);
                }
                case 4 ->{
                    System.out.println("Gracias por usar el sistema.");
                }
                default ->{
                    System.out.println("Opcion incorrecta.");
                }
            }
        }while(op!=4);
        sc.close();
    }
}
