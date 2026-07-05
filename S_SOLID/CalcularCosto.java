/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejemplo_Practico;

/**
 *
 * @author PC
 */
public class CalcularCosto {
    public double calcular(Vehiculo vehiculo){

        return vehiculo.getHorasReparacion()
                * vehiculo.getCostoHora();
    }
}
