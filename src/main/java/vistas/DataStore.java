package vistas;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

public class DataStore {

    public static class Cita {
        public String codigo;
        public String paciente;
        public String telefono;
        public String email;
        public String motivo;
        public LocalDate fecha;
        public LocalTime hora;
        public String estado; // Confirmada, Cancelada, Atendida, Reprogramada

        public Cita(String codigo, String paciente, String telefono, String email, String motivo,
                    LocalDate fecha, LocalTime hora, String estado) {
            this.codigo = codigo;
            this.paciente = paciente;
            this.telefono = telefono;
            this.email = email;
            this.motivo = motivo;
            this.fecha = fecha;
            this.hora = hora;
            this.estado = estado;
        }
    }

    // Citas ocupadas por fecha/hora (HU-11)
    public static final Map<LocalDate, Set<LocalTime>> citasOcupadas = new HashMap<>();
    public static final Map<String, Cita> citasPorCodigo = new HashMap<>();
    public static final List<String> notificaciones = new ArrayList<>();

    //  Horas activas del sistema (HU-06)
    public static final Set<LocalTime> horasActivas = new LinkedHashSet<>(Arrays.asList(
            LocalTime.of(8,0),
            LocalTime.of(9,0),
            LocalTime.of(10,0),
            LocalTime.of(11,0)
    ));

    private static int secuenciaCita = 100;

    public static String nuevoCodigo() {
        secuenciaCita++;
        return "#CITA-" + LocalDate.now().getYear() + "-" + String.format("%05d", secuenciaCita);
    }

    public static boolean estaOcupado(LocalDate fecha, LocalTime hora) {
        return citasOcupadas.containsKey(fecha) && citasOcupadas.get(fecha).contains(hora);
    }

    public static void ocupar(LocalDate fecha, LocalTime hora) {
        citasOcupadas.computeIfAbsent(fecha, k -> new HashSet<>()).add(hora);
    }

    public static void liberar(LocalDate fecha, LocalTime hora) {
        if (citasOcupadas.containsKey(fecha)) {
            citasOcupadas.get(fecha).remove(hora);
        }
    }

    public static List<Cita> obtenerTodasLasCitas() {
        List<Cita> list = new ArrayList<>(citasPorCodigo.values());
        // orden por fecha/hora
        list.sort(Comparator.comparing((Cita c) -> c.fecha).thenComparing(c -> c.hora));
        return list;
    }

    public static List<Cita> obtenerCitasPorRango(LocalDate desde, LocalDate hasta) {
        List<Cita> res = new ArrayList<>();
        for (Cita c : citasPorCodigo.values()) {
            if ((c.fecha.isEqual(desde) || c.fecha.isAfter(desde)) &&
                (c.fecha.isEqual(hasta) || c.fecha.isBefore(hasta))) {
                res.add(c);
            }
        }
        res.sort(Comparator.comparing((Cita c) -> c.fecha).thenComparing(c -> c.hora));
        return res;
    }
}
