package vistas;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.time.LocalTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Suite de pruebas (U3L2):
 * - HU-01 Agendar cita
 * - HU-11 Evitar solapamientos
 * - HU-06 Gestionar horarios (bloqueo por hora desactivada)
 */
class CitasServiceTest {

    @BeforeEach
    void setup() {
        DataStore.citasOcupadas.clear();
        DataStore.citasPorCodigo.clear();
        DataStore.notificaciones.clear();

        // Base de horas activas para pruebas (HU-06)
        DataStore.horasActivas.clear();
        DataStore.horasActivas.add(LocalTime.of(8, 0));
        DataStore.horasActivas.add(LocalTime.of(9, 0));
        DataStore.horasActivas.add(LocalTime.of(10, 0));
        DataStore.horasActivas.add(LocalTime.of(11, 0));
    }

    @Test
    void HU01_debe_agendar_cita_correctamente() {
        LocalDate fecha = LocalDate.now().plusDays(1);
        LocalTime hora = LocalTime.of(9, 0);

        DataStore.Cita cita = CitasService.agendar(
                "Ana",
                "099",
                "ana@mail.com",
                "Consulta",
                fecha,
                hora
        );

        assertNotNull(cita, "La cita debe crearse");
        assertEquals("Confirmada", cita.estado, "El estado debe ser Confirmada");
        assertTrue(DataStore.estaOcupado(fecha, hora), "El horario debe quedar ocupado");
    }

    @Test
    void HU11_no_debe_permitir_solapamiento_misma_fecha_hora() {
        LocalDate fecha = LocalDate.now().plusDays(1);
        LocalTime hora = LocalTime.of(10, 0);

        assertNotNull(CitasService.agendar("A", "1", "a@a.com", "Motivo A", fecha, hora));
        assertNull(CitasService.agendar("B", "2", "b@b.com", "Motivo B", fecha, hora),
                "No debe permitir dos citas en el mismo horario");
    }

    @Test
    void HU06_no_debe_agendar_en_hora_eliminada() {
        LocalDate fecha = LocalDate.now().plusDays(1);
        LocalTime hora = LocalTime.of(11, 0);

        assertTrue(HorariosService.eliminar(hora), "Debe eliminar la hora del catálogo");
        assertNull(CitasService.agendar("Ana", "099", "ana@mail.com", "Control", fecha, hora),
                "No debe agendar en una hora desactivada");
    }
}
