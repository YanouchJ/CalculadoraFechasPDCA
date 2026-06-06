import org.junit.jupiter.api.Test;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraFechasTest {

    @Test
    public void testSumarDias() {

        CalculadoraFechas calc = new CalculadoraFechas();

        LocalDate fecha =
                LocalDate.of(2026, 6, 1);

        LocalDate resultado =
                calc.sumarDias(fecha, 10);

        assertEquals(
                LocalDate.of(2026, 6, 11),
                resultado
        );
    }

    @Test
    public void testRestarDias() {

        CalculadoraFechas calc =
                new CalculadoraFechas();

        LocalDate fecha =
                LocalDate.of(2026, 6, 15);

        LocalDate resultado =
                calc.restarDias(fecha, 5);

        assertEquals(
                LocalDate.of(2026, 6, 10),
                resultado
        );
    }

    @Test
    public void testDiasEntre() {

        CalculadoraFechas calc =
                new CalculadoraFechas();

        long resultado =
                calc.diasEntre(
                        LocalDate.of(2026,6,1),
                        LocalDate.of(2026,6,11)
                );

        assertEquals(10, resultado);
    }

    @Test
    public void testEsAnterior() {

        CalculadoraFechas calc =
                new CalculadoraFechas();

        boolean resultado =
                calc.esAnterior(
                        LocalDate.of(2026,6,1),
                        LocalDate.of(2026,6,11)
                );

        assertTrue(resultado);
    }
}