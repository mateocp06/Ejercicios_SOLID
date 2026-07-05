/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio;

/**
 *
 * @author PC
 */
public class MostrarDatos {
    // Atributo
    private IPrecio precio;

    // Constructores
    public MostrarDatos() {
    }

    public MostrarDatos(IPrecio precio) {
        this.precio = precio;
    }

    // Método
    public void reporte(Bebida bebida) {

        System.out.println("---REPORTE DE COMPRA---");
        System.out.println("Cliente: " + bebida.getNombreCliente() +
                "\nTamaño: " + bebida.getTamaño() +
                "\nCantidad: " + bebida.getCantidad() +
                "\nTotal a Pagar: $" + precio.calcularPrecio(bebida));

    }
}
