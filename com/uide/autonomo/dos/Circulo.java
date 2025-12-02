
/**
 * Clase que representa un círculo y permite calcular su área y perímetro.
 * @author Sebastian Chavez
 */
package com.uide.autonomo.dos;


/**
 * Clase para modelar un círculo.
 */
public class Circulo {
    /**
     * Radio del círculo.
     */
    private int radio;

    /**
     * Constructor de la clase Circulo.
     * @param radio radio del círculo
     */
    public Circulo(int radio) {
        this.radio = radio;
    }

    /**
     * Calcula el área del círculo.
     * @return área del círculo
     */
    public double calcularArea() {
        // El área de un círculo es PI * radio^2
        return Math.PI * radio * radio;
    }

    /**
     * Calcula el perímetro (circunferencia) del círculo.
     * @return perímetro del círculo
     */
    public double calcularPerimetro() {
        // El perímetro de un círculo es 2 * PI * radio
        return 2 * Math.PI * radio;
    }
}
