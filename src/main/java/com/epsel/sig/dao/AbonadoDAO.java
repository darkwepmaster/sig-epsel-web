package com.epsel.sig.dao;

import com.epsel.sig.model.Abonado;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class AbonadoDAO {
    public boolean insertar(Abonado abonado) {
        DataStore.ABONADOS.put(abonado.getNumSuministro(), abonado);
        return true;
    }

    public List<Abonado> listar() {
        return new ArrayList<>(DataStore.ABONADOS.values());
    }

    public Abonado buscar(String numSuministro) {
        return DataStore.ABONADOS.get(numSuministro);
    }

    public List<Abonado> buscarPorTexto(String texto) {
        String filtro = normalizar(texto);
        List<Abonado> resultado = new ArrayList<>();
        for (Abonado abonado : DataStore.ABONADOS.values()) {
            if (filtro.isBlank()
                    || normalizar(abonado.getNumSuministro()).contains(filtro)
                    || normalizar(abonado.getDni()).contains(filtro)
                    || normalizar(abonado.getNombreCompleto()).contains(filtro)
                    || normalizar(abonado.getDireccion()).contains(filtro)) {
                resultado.add(abonado);
            }
        }
        return resultado;
    }

    public boolean actualizar(Abonado abonado) {
        if (!DataStore.ABONADOS.containsKey(abonado.getNumSuministro())) {
            return false;
        }
        DataStore.ABONADOS.put(abonado.getNumSuministro(), abonado);
        return true;
    }

    public boolean eliminar(String numSuministro) {
        return DataStore.ABONADOS.remove(numSuministro) != null;
    }

    private String normalizar(String valor) {
        return valor == null ? "" : valor.trim().toLowerCase(Locale.ROOT);
    }
}
