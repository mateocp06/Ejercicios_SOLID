/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio;

/**
 *
 * @author PC
 */
public class Diccionario extends MaterialBiblioteca implements IGuardarBD{
    @Override
    public void guardarBD() {
        System.out.println("Información guardada en la Base de Datos");
    }

    @Override
    public void mostrarDatos() {

        System.out.println("---Reporte Diccionario---");
        System.out.println("Título: " + titulo +
                "\nCategoría: " + categoria +
                "\nCantidad Disponible: " + cantidad);
    }
}
