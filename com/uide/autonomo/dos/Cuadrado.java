
/**
 * Clase que representa un cuadrado y permite calcular su área y perímetro.
 * @author Sebastian Chavez
 */
package com.uide.autonomo.dos;


/**
 * Clase para modelar un cuadrado.
 */
public class Cuadrado {
    /**
     * Lado del cuadrado.
     */
    private int lado;

    /**
     * Constructor de la clase Cuadrado.
     * @param lado longitud del lado del cuadrado
     */
    public Cuadrado(int lado) {
        this.lado = lado;
    }

    /**
     * Calcula el área del cuadrado.
     * @return área del cuadrado
     */
    public double calcularArea() {
        // El área de un cuadrado es lado * lado
        return lado * lado;
    }

    /**
     * Calcula el perímetro del cuadrado.
     * @return perímetro del cuadrado
     */
    public double calcularPerimetro() {
        // El perímetro de un cuadrado es 4 veces el lado
        return 4 * lado;
    }
}
