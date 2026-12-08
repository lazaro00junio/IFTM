import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class BibliotecaUtil {
    public static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private BibliotecaUtil() {
    }

    public static String formatarData(LocalDate data) {
        if (data == null) {
            return "Pendente";
        }
        return data.format(FORMATTER);
    }

    public static long calcularDiasAtraso(LocalDate dataPrevista, LocalDate dataReferencia) {
        if (dataPrevista == null || dataReferencia == null) {
            return 0;
        }
        long dias = ChronoUnit.DAYS.between(dataPrevista, dataReferencia);
        return Math.max(0, dias);
    }

    public static boolean validarTexto(String texto) {
        return texto != null && !texto.trim().isEmpty();
    }
}