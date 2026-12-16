package ec.udla.ci;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SaludoServiceTest {

    private final SaludoService service = new SaludoService();

    @Test
    void saludaConNombre() {
        assertEquals("Hola, Ana", service.saludar("Ana"));
    }

    @Test
    void saludaSinNombre() {
        assertEquals("Hola, estudiante", service.saludar(""));
    }
}
