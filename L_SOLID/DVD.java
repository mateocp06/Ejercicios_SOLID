/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio;

/**
 *
 * @author PC
 */
public class DVD extends MaterialBiblioteca implements IPrestamo, IGuardarBD{
    @Override
    public double calcularMulta() {
        return cantidad * 1.00;
    }

    @Override
    public void guardarBD() {
        System.out.println("Información guardada en la Base de Datos");
    }

    @Override
    public void mostrarDatos() {

        System.out.println("---Reporte DVD---");
        System.out.println("Título: " + titulo +
                "\nCategoría: " + categoria +
                "\nCantidad Prestada: " + cantidad +
                "\nMulta: $" + calcularMulta());
    }
}
