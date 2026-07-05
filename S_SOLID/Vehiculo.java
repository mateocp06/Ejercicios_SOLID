/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejemplo_Practico;

/**
 *
 * @author PC
 */
public class Vehiculo {
    private String propietario;
    private String marca;
    private double horasReparacion;
    private double costoHora;

    public Vehiculo() {
    }

    public Vehiculo(String propietario, String marca,
            double horasReparacion, double costoHora) {

        this.propietario = propietario;
        this.marca = marca;
        this.horasReparacion = horasReparacion;
        this.costoHora = costoHora;

    }

    public String getPropietario() {
        return propietario;
    }

    public void setPropietario(String propietario) {
        this.propietario = propietario;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double getHorasReparacion() {
        return horasReparacion;
    }

    public void setHorasReparacion(double horasReparacion) {
        this.horasReparacion = horasReparacion;
    }

    public double getCostoHora() {
        return costoHora;
    }

    public void setCostoHora(double costoHora) {
        this.costoHora = costoHora;
    }
}
