package gimnasio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class ClaseDirigidaTest {
    private ClaseDirigida spinning, yoga;
    private Socio lucia, natalia, carlos, mercedes;

    @BeforeEach
    void prepararElGimnasio(){
        spinning = new ClaseDirigida("Spinning", 2);
        yoga = new ClaseDirigida("Yoga", 5);

        lucia = new Socio("S-001", "Lucía", true);
        natalia = new Socio("S-002", "Natalia", true);
        carlos = new Socio("S-003", "Carlos", true);
        mercedes = new Socio("S-004", "Mercedes", false);
    }

    //CP-01
    @Test
    @DisplayName("Un socio con la cuota al día entra si hay plaza")
    void socioConCuotaAlDiaEntra(){
        boolean inscrito = spinning.inscribir(lucia);

        assertTrue(inscrito);
        assertEquals(1, spinning.plazasLibres());
    }

    //CP-02
    @Test
    @DisplayName("El aforo no se puede superar")
    void noSePuedeInscribirUnaClaseLlena(){
        spinning.inscribir(lucia);
        spinning.inscribir(natalia);

        assertFalse(spinning.inscribir(carlos));
        assertEquals(0, spinning.plazasLibres());
    }

    //CP-03
    @Test
    @DisplayName("El mismo socio no puede inscribirse dos veces")
    void noSePuedeInscribirDosVeces(){
        yoga.inscribir(lucia);

        assertFalse(yoga.inscribir(lucia));
        assertEquals(4, yoga.plazasLibres());
    }

    //CP-04
    @Test
    @DisplayName("Un socio con la cuota pendiente no entra")
    void noSePuedeInscribirConCuotaPendiente(){
        assertFalse(yoga.inscribir(mercedes));
        assertEquals(5, yoga.plazasLibres());
    }

    //CP-EXTRA
    /*public ClaseDirigida(String nombre, int aforo) {
        if(aforo<=0){
            throw new IllegalArgumentException("El aforo debe ser mayor que cero");
        }

        this.nombre = nombre;
        this.aforo = aforo;
    }*/
    /*@Test
    @DisplayName("No se puede crear una clase con aforo 0")
    void noSePuedeCrearUnaClaseConAforoCero(){
        assertThrows(IllegalArgumentException.class, () -> new ClaseDirigida("Yoga", 0));
    }*/

    //CP-05
    @Test
    @DisplayName("Cada prueba parte de una clase vacía")
    void cadaPruebaParteDeCero(){
        assertEquals(2, spinning.plazasLibres());
    }
    //Lo que se hace en cada prueba se queda ahí. Como inscriber gente pasa en cada puebla individual y no pasa en @BeforeEach, esa inscripción solo se guarda en esa prueba, no se hereda a las otras. Por eso Spinning empieza siempre con 2 plazas libres en cada puebra.

    //CP-06
    @ParameterizedTest(name = "un aforo de {0} no vale")
    @ValueSource(ints = {0, -1, -5})
    @DisplayName("No se puede crear una clase con aforo no positivo")
    void aforoNoValidoLanzarExcepcion(int aforo){
        assertThrows(IllegalArgumentException.class, () -> new ClaseDirigida("Spinning", aforo));
    }

    //CP-07
    @ParameterizedTest(name = "aforo {0} con {1} inscritos deja {2} plazas")
    @CsvSource({
            "3, 0, 3",
            "3, 1, 2",
            "3, 3, 0",
            "5, 2, 3",
            "1, 1, 0",
            "5, 4, 1",
            "1, 0, 1"
    })
    @DisplayName("Las plazas libres son el aforo menos los inscritos")
    void plazasLibresSegunInscritos(int aforo, int inscritos, int plazasEsperadas){
        ClaseDirigida clase = new ClaseDirigida("Yoga", aforo);

        for (int i = 1; i<=inscritos; i++){
            clase.inscribir(new Socio("S-" + i, "Socio " + i, true));
        }

        assertEquals(plazasEsperadas, clase.plazasLibres());
    }

    //CP-08
    /*if(nombre == null || nombre.isBlank()){
        throw new IllegalArgumentException("La clase necesita un nombre");
    }
        if(aforo<=0){
        throw new IllegalArgumentException("El aforo debe ser mayor que cero");
    }*/
    @ParameterizedTest(name = "el nombre [{0}] no vale")
    @ValueSource(strings = {"", " "})
    void nombreNoValidoLanzaExcepcion(String nombre){
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> new ClaseDirigida(nombre, 10));

        assertEquals("La clase necesita un nombre", ex.getMessage());
    }

    //CP-09
    @Test
    @DisplayName("El mensaje del aforo dice qué regla se ha roto")
    void mensajeDelAforoNoValido(){
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> new ClaseDirigida("Spinning", 0));

        assertEquals("El aforo debe ser mayor que cero", ex.getMessage());
    }

    //CP-10
    @Test
    void conLosDosDatosMalAvisaDelNombre(){
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> new ClaseDirigida("", 0));

        assertTrue(ex.getMessage().contains("nombre"));
    }

    //CP-11
    @ParameterizedTest(name = "nombre [{0}] y aforo {1} -> mensaje sobre el {2}")
    @CsvSource({
            "Spinning, 0, aforo",
            "Spinning, -3, aforo",
            "'', 5, nombre",
            "' ', 5, nombre"
    })
    void cadaDatoNoValidoTieneSuMensaje(String nombre, int aforo, String fragmentoEsperado){
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> new ClaseDirigida(nombre, aforo));

        assertTrue(ex.getMessage().contains(fragmentoEsperado), "El mensaje tendría que hablar del " + fragmentoEsperado + ", y dice: " + ex.getMessage());
    }

    @Test
    void socioSinCuotaAlDiaNoEntra(){
        boolean inscrito = spinning.inscribir(mercedes);

        assertFalse(inscrito);
        assertEquals(2, spinning.plazasLibres());
    }
}
