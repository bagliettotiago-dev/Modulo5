package app;

public abstract class Persona {
    private final Integer DNI;
    protected String nombre;
    private String contacto;

    public Persona(Integer DNI, String nombre, String contacto) {
        this.DNI = DNI;
        this.nombre = nombre;
        this.contacto = contacto;
    }

    public abstract void actualizarInfo(String info);

    public Integer getDNI() {
        return DNI;
    }

    public String getNombre() {
        return nombre;
    }

    public String getContacto() {
        return contacto;
    }

    @Override
    public String toString() {
        return "Persona{" +
                "DNI=" + DNI +
                ", nombre='" + nombre + '\'' +
                ", contacto='" + contacto + '\'' +
                '}';
    }
}
