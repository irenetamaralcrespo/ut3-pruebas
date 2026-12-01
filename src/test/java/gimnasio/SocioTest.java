package gimnasio;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class SocioTest {
    //Reto voluntario
    @ParameterizedTest(name = "el número [{0}] no vale")
    @ValueSource(strings = {"", " "})
    void numeroNoValidoLanzaExcepcion(String numero){
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> new Socio(numero, "Carmen", true));

        assertTrue(ex.getMessage().contains("número"));
    }
}