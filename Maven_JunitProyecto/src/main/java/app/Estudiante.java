package app;

import app.excepciones.NotaInvalidaException;
import java.util.Objects;

public class Estudiante extends Persona implements Comparable<Estudiante> {
    private Double nota;

    public Estudiante(Integer DNI, String nombre, String contacto, Double nota) {
        super(DNI, nombre, contacto);
        if (DNI == null) {
            throw new IllegalArgumentException("El dni es un dato obligatorio.");
        }
        setNota(nota);
    }

    @Override
    public void actualizarInfo(String info) {
        // Pendiente de implementación según las necesidades del sistema.
    }

    public Double getNota() {
        return nota;
    }

    public void setNota(Double nota) {
        if (nota == null || nota < 1 || nota > 10) {
            throw new NotaInvalidaException("Debe ingresar un número del 1 al 10.");
        }
        this.nota = nota;
    }

    @Override
    public int compareTo(Estudiante o) {
        return Double.compare(this.nota, o.nota);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Estudiante that = (Estudiante) o;
        return Objects.equals(this.getDNI(), that.getDNI());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(this.getDNI());
    }

    @Override
    public String toString() {
        return "Estudiante{" +
                "nota=" + nota +
                "} " + super.toString();
    }
}
