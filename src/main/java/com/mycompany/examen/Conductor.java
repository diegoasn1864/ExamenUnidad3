/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.examen;


public class Conductor implements Imprimible {
    private String numeroDeLicencia;
    private String nombre;
    private String domicilio;
    private String telefono;
    private int tipoCon;

    public Conductor(String numeroDeLicencia, String nombre, String domicilio,
                     String telefono, int tipoCon) {
        this.numeroDeLicencia = numeroDeLicencia;
        this.nombre = nombre;
        this.domicilio = domicilio;
        this.telefono = telefono;
        this.tipoCon = tipoCon;
    }

    @Override
    public void imprimir() {
        System.out.println("Licencia: " + numeroDeLicencia);
        System.out.println("Nombre: " + nombre);
        System.out.println("Domicilio: " + domicilio);
        System.out.println("Teléfono: " + telefono);
        System.out.println("Tipo de conductor: " + tipoCon);
    }
}