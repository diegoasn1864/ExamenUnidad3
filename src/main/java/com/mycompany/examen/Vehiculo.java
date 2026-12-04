
package com.mycompany.examen;


public class Vehiculo implements Imprimible, ImpuestoAnual {
    protected String serie;
    protected String marca;
    protected String modelo;
    protected int anio;
    protected float precio;

    public Vehiculo(String serie, String marca, String modelo, int anio, float precio) {
        this.serie = serie;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.precio = precio;
    }

    @Override
    public float pagarImpAnual(int anio) {
        return precio * TASA_BASE;
    }

    public int antiguedad(int anioActual) {
        return anioActual - anio;
    }

    @Override
    public void imprimir() {
        System.out.println("Serie: " + serie);
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Año: " + anio);
        System.out.println("Precio: " + precio);
    }
}