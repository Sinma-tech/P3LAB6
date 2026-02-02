package vistas;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Servicio CRUD para HU-06 (Gestionar horarios de atención).
 * Mantiene consistencia con DataStore.horasActivas.
 */
public class HorariosService {

    public static List<LocalTime> listar() {
        List<LocalTime> list = new ArrayList<>(DataStore.horasActivas);
        Collections.sort(list);
        return list;
    }

    public static boolean crear(LocalTime hora) {
        if (hora == null) return false;
        return DataStore.horasActivas.add(hora);
    }

    public static boolean eliminar(LocalTime hora) {
        if (hora == null) return false;
        return DataStore.horasActivas.remove(hora);
    }

    public static boolean editar(LocalTime anterior, LocalTime nueva) {
        if (anterior == null || nueva == null) return false;
        if (!DataStore.horasActivas.contains(anterior)) return false;
        if (anterior.equals(nueva)) return true;
        if (DataStore.horasActivas.contains(nueva)) return false;

        DataStore.horasActivas.remove(anterior);
        DataStore.horasActivas.add(nueva);
        return true;
    }
}
