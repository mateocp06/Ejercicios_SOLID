/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio;

/**
 *
 * @author PC
 */
public class CafeAmericano implements IPrecio{
     @Override
    public double calcularPrecio(Bebida bebida) {
        return bebida.getCantidad() * 2.50;
    }
}
