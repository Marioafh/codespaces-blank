package saludapp100;

import java.text.SimpleDateFormat;
import java.util.Date;

// Clase que guarda todos los datos de salud de una persona en un momento dado
public class RegistroSalud {

    public String nombre;
    public int edad;
    public double peso;     // kilogramos
    public double altura;   // centimetros
    public String genero;   // "Masculino" o "Femenino"

    // Medidas para calcular grasa corporal (Metodo de la Marina de EE.UU.)
    public double cintura;  // centimetros - a nivel del ombligo
    public double cuello;   // centimetros - debajo de la laringe
    public double cadera;   // centimetros - solo para mujeres, parte mas ancha

    // Resultados calculados
    public double imc;
    public double porcentajeGrasa;
    public String fecha;

    public RegistroSalud(String nombre, int edad, double peso, double altura,
            String genero, double cintura, double cuello, double cadera) {
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
        this.altura = altura;
        this.genero = genero;
        this.cintura = cintura;
        this.cuello = cuello;
        this.cadera = cadera;

        calcularIMC();
        calcularGrasaCorporal();

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        this.fecha = sdf.format(new Date());
    }

    private void calcularIMC() {
        double alturaMetros = altura / 100.0;
        this.imc = peso / (alturaMetros * alturaMetros);
    }

    // Metodo de la Marina de EE.UU. para estimar grasa corporal
    // Es mas preciso que el IMC porque toma en cuenta la distribucion del cuerpo
    private void calcularGrasaCorporal() {
        if (genero.equals("Masculino")) {
            // Para hombres: se usa cintura y cuello
            double log1 = Math.log10(cintura - cuello);
            double log2 = Math.log10(altura);
            this.porcentajeGrasa = (495.0 / (1.0324 - 0.19077 * log1 + 0.15456 * log2)) - 450.0;
        } else {
            // Para mujeres: se usa cintura, cadera y cuello
            double log1 = Math.log10(cintura + cadera - cuello);
            double log2 = Math.log10(altura);
            this.porcentajeGrasa = (495.0 / (1.29579 - 0.35004 * log1 + 0.22100 * log2)) - 450.0;
        }

        // Limitar a valores razonables
        if (porcentajeGrasa < 2.0) {
            porcentajeGrasa = 2.0;
        }
        if (porcentajeGrasa > 75.0) {
            porcentajeGrasa = 75.0;
        }
    }

    public String getEstadoIMC() {
        if (imc < 18.5) {
            return "Bajo peso";
        } else if (imc < 25.0) {
            return "Peso normal";
        } else if (imc < 30.0) {
            return "Sobrepeso";
        } else if (imc < 35.0) {
            return "Obesidad Tipo I";
        } else if (imc < 40.0) {
            return "Obesidad Tipo II";
        } else {
            return "Obesidad Tipo III";
        }
    }

    public String getEstadoGrasa() {
        if (genero.equals("Masculino")) {
            if (porcentajeGrasa < 6.0) {
                return "Muy bajo (Atleta elite)";
            } else if (porcentajeGrasa < 14.0) {
                return "Atletico";
            } else if (porcentajeGrasa < 18.0) {
                return "En buena forma";
            } else if (porcentajeGrasa < 25.0) {
                return "Aceptable";
            } else {
                return "Exceso de grasa";
            }
        } else {
            if (porcentajeGrasa < 14.0) {
                return "Muy bajo";
            } else if (porcentajeGrasa < 21.0) {
                return "Atletica";
            } else if (porcentajeGrasa < 25.0) {
                return "En buena forma";
            } else if (porcentajeGrasa < 32.0) {
                return "Aceptable";
            } else {
                return "Exceso de grasa";
            }
        }
    }

    @Override
    public String toString() {
        return "[" + fecha + "]  " + nombre
                + "  |  IMC: " + String.format("%.1f", imc)
                + "  |  Grasa: " + String.format("%.1f", porcentajeGrasa) + "%";
    }
}
