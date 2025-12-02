
/**
 * Clase que representa un triángulo rectángulo y permite calcular su área, perímetro, hipotenusa y tipo.
 * @author Sebastian Chavez
 */
package com.uide.autonomo.dos;


/**
 * Clase para modelar un triángulo rectángulo.
 */
public class TrianguloRectangulo {
    /**
     * Base del triángulo.
     */
    private int base;
    /**
     * Altura del triángulo.
     */
    private int altura;

    /**
     * Constructor de la clase TrianguloRectangulo.
     * @param base base del triángulo
     * @param altura altura del triángulo
     */
    public TrianguloRectangulo(int base, int altura) {
        this.base = base;
        this.altura = altura;
    }

    /**
     * Calcula el área del triángulo rectángulo.
     * @return área del triángulo
     */
    public double calcularArea() {
        // El área de un triángulo rectángulo es (base * altura) / 2
        return (base * altura) / 2.0;
    }

    /**
     * Calcula el perímetro del triángulo rectángulo.
     * @return perímetro del triángulo
     */
    public double calcularPerimetro() {
        // El perímetro es la suma de los tres lados
        return base + altura + calcularHipotenusa();
    }

    /**
     * Calcula la hipotenusa usando el teorema de Pitágoras.
     * @return hipotenusa del triángulo
     */
    public double calcularHipotenusa() {
        // Hipotenusa = sqrt(base^2 + altura^2)
        return Math.sqrt((base * base) + (altura * altura));
    }

    /**
     * Determina el tipo de triángulo rectángulo según sus lados.
     */
    public void determinarTipoTriangulo() {
        if (base == altura)
            System.out.println("Es un triángulo isósceles rectángulo.");
        else
            System.out.println("Es un triángulo rectángulo escaleno.");
    }
}
