/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.examen;

public class Automovil extends Vehiculo {
    private int numeroPuertos;
    private String combustible;

    public Automovil(String serie, String marca, String modelo, int anio, float precio,
                     int numeroPuertos, String combustible) {
        super(serie, marca, modelo, anio, precio);
        this.numeroPuertos = numeroPuertos;
        this.combustible = combustible;
    }

    @Override
    public float pagarImpAnual(int anio) {
        return super.pagarImpAnual(anio);
    }

    @Override
    public void imprimir() {
        super.imprimir();
        System.out.println("Número de puertas: " + numeroPuertos);
        System.out.println("Combustible: " + combustible);
    }
}