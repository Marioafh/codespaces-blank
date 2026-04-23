package saludapp50;

import java.text.SimpleDateFormat;
import java.util.Date;

// Clase que representa un registro de salud de una persona
// Hecha por: Estudiante - Version 0.5 (incompleta)
public class RegistroSalud {

    public String nombre;
    public int edad;
    public double peso;    // en kilogramos
    public double altura;  // en centimetros
    public String genero;  // "Masculino" o "Femenino"
    public double imc;
    public String fecha;

    // TODO: agregar presion arterial sistolica
    // TODO: agregar presion arterial diastolica
    // TODO: agregar frecuencia cardiaca
    // TODO: agregar porcentaje de grasa corporal

    public RegistroSalud(String nombre, int edad, double peso, double altura, String genero) {
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
        this.altura = altura;
        this.genero = genero;
        calcularIMC();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        this.fecha = sdf.format(new Date());
    }

    private void calcularIMC() {
        double alturaMetros = altura / 100.0;
        this.imc = peso / (alturaMetros * alturaMetros);
    }

    // TODO: agregar metodo calcularGrasaCorporal()

    public String getEstadoIMC() {
        if (imc < 18.5) {
            return "Bajo peso";
        } else if (imc < 25.0) {
            return "Peso normal";
        } else if (imc < 30.0) {
            return "Sobrepeso";
        } else {
            return "Obesidad";
        }
        // TODO: agregar categorias de Obesidad Tipo II y III
    }

    @Override
    public String toString() {
        return "[" + fecha + "] " + nombre + " - IMC: " + String.format("%.2f", imc)
                + " (" + getEstadoIMC() + ")";
    }
}
