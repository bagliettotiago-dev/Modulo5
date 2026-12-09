package app;

public class Main {
    public static void main(String[] args) {
        Estudiante estudiante1 = new Estudiante(12345678, "Juan", "aa", 10.0);
        Estudiante estudiante3 = new Estudiante(123, "Juan", "aa", 8.0);

        try {
            Estudiante estudiante2 = new Estudiante(null, "Juan", "aa", 7.0);
            estudiante1.setNota(-1.0);
        } catch (RuntimeException e) {
            System.out.println(e);
        }

        RegistroNotas registroNotas = new RegistroNotas();
        registroNotas.agregarEstudiante(estudiante1);
        registroNotas.agregarEstudiante(estudiante3);
        registroNotas.guardarNotas();
        registroNotas.ordenarEstudiantesPorNota();
        registroNotas.eliminarPorDNI(12345678);
        registroNotas.guardarNotas();
        System.out.println(registroNotas.leerArchivo());
    }
}
