package grupo4.uth.gestiontransporte.modelo;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

import java.io.IOException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class LocalDateAdapter extends TypeAdapter<LocalDate> {

    // Usamos ISO_LOCAL_DATE porque LocalDate no tiene zona horaria ni offset
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

    // También puedes usar este si quieres que siempre se envíe/reciba en zona de Honduras
    private static final ZoneId ZONE_HONDURAS = ZoneId.of("America/Tegucigalpa");

    @Override
    public void write(JsonWriter out, LocalDate value) throws IOException {
        if (value == null) {
            out.nullValue();
        } else {
            // LocalDate no tiene zona, así que simplemente formateamos como "2025-11-18"
            out.value(FORMATTER.format(value));
            // Si por alguna razón tu backend espera la fecha con zona (raro), puedes hacer:
            // ZonedDateTime zoned = value.atStartOfDay(ZONE_HONDURAS);
            // out.value(DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(zoned));
        }
    }

    @Override
    public LocalDate read(JsonReader in) throws IOException {
        if (in.peek() == com.google.gson.stream.JsonToken.NULL) {
            in.nextNull();
            return null;
        }

        String dateStr = in.nextString();

        // Acepta formatos como: "2025-11-18" o "2025-11-18T00:00:00" (toma solo la fecha)
        try {
            return LocalDate.parse(dateStr, FORMATTER);
        } catch (Exception e) {
            // En caso de que venga con hora (ej: 2025-11-18T00:00:00-06:00), tomamos solo la fecha
            ZonedDateTime zoned = ZonedDateTime.parse(dateStr);
            return zoned.withZoneSameInstant(ZONE_HONDURAS).toLocalDate();
        }
    }
}

















