import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class CalculadoraFechas {

    public LocalDate sumarDias(LocalDate fecha, int dias) {
        return fecha.plusDays(dias);
    }

    public LocalDate restarDias(LocalDate fecha, int dias) {
        return fecha.minusDays(dias);
    }

    public long diasEntre(LocalDate fecha1, LocalDate fecha2) {
        return ChronoUnit.DAYS.between(fecha1, fecha2);
    }

    public boolean esAnterior(LocalDate fecha1, LocalDate fecha2) {
        return fecha1.isBefore(fecha2);
    }
}