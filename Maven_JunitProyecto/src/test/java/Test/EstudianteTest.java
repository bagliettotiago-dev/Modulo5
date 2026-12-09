package Test;

import app.Estudiante;
import app.excepciones.NotaInvalidaException;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class EstudianteTest {

    private Estudiante estudiante;

    @BeforeAll
    static void inicioDePruebas() {
        System.out.println(" INICIO DE LOS TESTS DE ESTUDIANTE");
    }

    @BeforeEach
    void cargarDatosValidos() {
        estudiante = new Estudiante(12345678, "Juan", "juan@email.com", 1.0);
    }

    @AfterEach
    void limpiarDatos() {
        estudiante = null;
        System.out.println("Finalizó una prueba. Se reiniciarán los datos para la siguiente.");
    }

    @AfterAll
    static void cierreDePruebas() {
        System.out.println("CIERRE DE LOS TESTS DE ESTUDIANTE");
    }

    @ParameterizedTest
    @ValueSource(doubles = {1.0, 2.0, 3.0, 4.0, 5.0, 6.0, 7.0, 8.0, 9.0, 10.0})
    void asignarTodasLasNotasValidas(Double nota) {
        estudiante.setNota(nota);
        assertEquals(nota, estudiante.getNota(),
                "La nota obtenida debe coincidir con la nota asignada.");
    }

    @Test
    void asignarNotaFueraDelRangoLanzaExcepcion() {
        assertAll(
                () -> assertThrows(NotaInvalidaException.class,
                        () -> estudiante.setNota(0.0)),
                () -> assertThrows(NotaInvalidaException.class,
                        () -> estudiante.setNota(11.0))
        );
    }

    @Test
    void crearEstudianteTieneNombreYNotaInicialEsperados() {
        Estudiante nuevoEstudiante =
                new Estudiante(87654321, "María", "maria@email.com", 1.0);

        assertAll(
                () -> assertEquals("María", nuevoEstudiante.getNombre()),
                () -> assertEquals(1.0, nuevoEstudiante.getNota())
        );
    }
}
