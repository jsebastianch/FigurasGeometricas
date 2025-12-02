
/**
 * Clase que representa un rectángulo y permite calcular su área y perímetro.
 * @author Sebastian Chavez
 */
package com.uide.autonomo.dos;


/**
 * Clase para modelar un rectángulo.
 */
public class Rectangulo {
    /**
     * Base del rectángulo.
     */
    private int base;
    /**
     * Altura del rectángulo.
     */
    private int altura;

    /**
     * Constructor de la clase Rectangulo.
     * @param base base del rectángulo
     * @param altura altura del rectángulo
     */
    public Rectangulo(int base, int altura) {
        this.base = base;
        this.altura = altura;
    }

    /**
     * Calcula el área del rectángulo.
     * @return área del rectángulo
     */
    public double calcularArea() {
        // El área de un rectángulo es base * altura
        return base * altura;
    }

    /**
     * Calcula el perímetro del rectángulo.
     * @return perímetro del rectángulo
     */
    public double calcularPerimetro() {
        // El perímetro de un rectángulo es 2 * (base + altura)
        return 2 * (base + altura);
    }
}
