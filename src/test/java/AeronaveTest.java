
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class AeronaveTest {
    @Test
    void deveCalcularExpressaoComFormula() {
        Aeronave aeronave = new Aeronave();
        aeronave.setConsumoHorario(40.0);
        aeronave.setTempoVoo(3.0);
        aeronave.setReserva(30.0);
        assertEquals(150.0, aeronave.calcularCombustivel());
    }
}