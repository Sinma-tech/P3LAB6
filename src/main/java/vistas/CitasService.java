package vistas;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class CitasService {

    // HU-02 / HU-06 / HU-11: disponibilidad = horas activas - ocupadas
    public static List<LocalTime> horasDisponibles(LocalDate fecha) {
        List<LocalTime> disp = new ArrayList<>();
        for (LocalTime h : DataStore.horasActivas) {
            if (!DataStore.estaOcupado(fecha, h)) disp.add(h);
        }
        return disp;
    }

    public static DataStore.Cita agendar(String paciente, String tel, String email, String motivo,
                                         LocalDate fecha, LocalTime hora) {

        // Si el personal desactivó esa hora (HU-06)
        if (!DataStore.horasActivas.contains(hora)) return null;

        // Si está ocupada (HU-11)
        if (DataStore.estaOcupado(fecha, hora)) return null;

        String codigo = DataStore.nuevoCodigo();
        DataStore.Cita c = new DataStore.Cita(codigo, paciente, tel, email, motivo, fecha, hora, "Confirmada");
        DataStore.citasPorCodigo.put(codigo, c);
        DataStore.ocupar(fecha, hora);

        DataStore.notificaciones.add("✓ Cita creada: " + codigo + " (" + fecha + " " + hora + ")");
        return c;
    }

    public static boolean cancelar(String codigo) {
        DataStore.Cita c = DataStore.citasPorCodigo.get(codigo);
        if (c == null) return false;
        if ("Cancelada".equalsIgnoreCase(c.estado)) return false;

        DataStore.liberar(c.fecha, c.hora);
        c.estado = "Cancelada";
        DataStore.notificaciones.add("✓ Cita cancelada: " + codigo + " (" + c.fecha + " " + c.hora + ")");
        return true;
    }

    public static boolean reprogramar(String codigo, LocalDate nuevaFecha, LocalTime nuevaHora) {
        DataStore.Cita c = DataStore.citasPorCodigo.get(codigo);
        if (c == null) return false;
        if ("Cancelada".equalsIgnoreCase(c.estado)) return false;

        if (!DataStore.horasActivas.contains(nuevaHora)) return false;
        if (DataStore.estaOcupado(nuevaFecha, nuevaHora)) return false;

        LocalDate fechaAnt = c.fecha;
        LocalTime horaAnt = c.hora;

        DataStore.liberar(c.fecha, c.hora);
        DataStore.ocupar(nuevaFecha, nuevaHora);

        c.fecha = nuevaFecha;
        c.hora = nuevaHora;
        c.estado = "Reprogramada";

        DataStore.notificaciones.add("✓ Cita reprogramada: " + codigo +
                " (de " + fechaAnt + " " + horaAnt + " a " + nuevaFecha + " " + nuevaHora + ")");
        return true;
    }

    public static boolean marcarAtendida(String codigo) {
        DataStore.Cita c = DataStore.citasPorCodigo.get(codigo);
        if (c == null) return false;
        if ("Cancelada".equalsIgnoreCase(c.estado)) return false;

        c.estado = "Atendida";
        DataStore.notificaciones.add("✓ Cita atendida: " + codigo);
        return true;
    }
}
