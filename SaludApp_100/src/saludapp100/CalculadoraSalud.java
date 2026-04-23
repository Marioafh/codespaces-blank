package saludapp100;

import java.awt.Color;

// Clase de utilidades con calculos y colores para los indicadores de salud
public class CalculadoraSalud {

    // Regresa el color segun el valor del IMC
    public static Color getColorIMC(double imc) {
        if (imc < 18.5) {
            return new Color(70, 130, 220);    // azul - bajo peso
        } else if (imc < 25.0) {
            return new Color(40, 180, 80);     // verde - normal
        } else if (imc < 30.0) {
            return new Color(230, 180, 0);     // amarillo - sobrepeso
        } else if (imc < 35.0) {
            return new Color(230, 110, 0);     // naranja - obesidad I
        } else {
            return new Color(200, 40, 40);     // rojo - obesidad II/III
        }
    }

    // Regresa el color segun el porcentaje de grasa corporal
    public static Color getColorGrasa(double grasa, String genero) {
        if (genero.equals("Masculino")) {
            if (grasa < 6.0) {
                return new Color(70, 130, 220);  // azul - muy bajo
            } else if (grasa < 18.0) {
                return new Color(40, 180, 80);   // verde - atletico/en forma
            } else if (grasa < 25.0) {
                return new Color(230, 180, 0);   // amarillo - aceptable
            } else {
                return new Color(200, 40, 40);   // rojo - exceso
            }
        } else {
            if (grasa < 14.0) {
                return new Color(70, 130, 220);
            } else if (grasa < 25.0) {
                return new Color(40, 180, 80);
            } else if (grasa < 32.0) {
                return new Color(230, 180, 0);
            } else {
                return new Color(200, 40, 40);
            }
        }
    }

    // Peso ideal segun la formula de Lorentz
    public static double calcularPesoIdeal(double alturaCm, String genero) {
        if (genero.equals("Masculino")) {
            return alturaCm - 100.0 - ((alturaCm - 150.0) / 4.0);
        } else {
            return alturaCm - 100.0 - ((alturaCm - 150.0) / 2.5);
        }
    }

    // Metabolismo basal (calorias en reposo) segun Harris-Benedict revisado
    public static double calcularMetabolismoBasal(double peso, double altura, int edad, String genero) {
        if (genero.equals("Masculino")) {
            return 88.362 + (13.397 * peso) + (4.799 * altura) - (5.677 * edad);
        } else {
            return 447.593 + (9.247 * peso) + (3.098 * altura) - (4.330 * edad);
        }
    }

    // Rango de IMC saludable para una altura dada
    public static String getRangoIMCSaludable(double alturaCm) {
        double alturaM = alturaCm / 100.0;
        double pesoMin = 18.5 * alturaM * alturaM;
        double pesoMax = 24.9 * alturaM * alturaM;
        return String.format("%.1f kg  a  %.1f kg", pesoMin, pesoMax);
    }
}
