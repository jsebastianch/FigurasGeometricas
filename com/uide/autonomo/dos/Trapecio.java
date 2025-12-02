
/**
 * Clase que representa un trapecio y permite calcular su área y perímetro.
 * @author Sebastian Chavez
 */
package com.uide.autonomo.dos;


/**
 * Clase para modelar un trapecio.
 */
public class Trapecio {
    /**
     * Base mayor del trapecio.
     */
    private double baseMayor;
    /**
     * Base menor del trapecio.
     */
    private double baseMenor;
    /**
     * Altura del trapecio.
     */
    private double altura;
    /**
     * Lado no paralelo 1.
     */
    private double lado1;
    /**
     * Lado no paralelo 2.
     */
    private double lado2;

    /**
     * Constructor de la clase Trapecio.
     * @param baseMayor base mayor
     * @param baseMenor base menor
     * @param altura altura
     * @param lado1 lado no paralelo 1
     * @param lado2 lado no paralelo 2
     */
    public Trapecio(double baseMayor, double baseMenor, double altura, double lado1, double lado2) {
        this.baseMayor = baseMayor;
        this.baseMenor = baseMenor;
        this.altura = altura;
        this.lado1 = lado1;
        this.lado2 = lado2;
    }

    /**
     * Calcula el área del trapecio.
     * @return área del trapecio
     */
    public double calcularArea() {
        // El área de un trapecio es ((baseMayor + baseMenor) / 2) * altura
        return ((baseMayor + baseMenor) / 2.0) * altura;
    }

    /**
     * Calcula el perímetro del trapecio.
     * @return perímetro del trapecio
     */
    public double calcularPerimetro() {
        // El perímetro de un trapecio es la suma de todos sus lados
        return baseMayor + baseMenor + lado1 + lado2;
    }
}
