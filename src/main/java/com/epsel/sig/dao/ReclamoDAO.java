package com.epsel.sig.dao;

import com.epsel.sig.model.Reclamo;

import java.util.ArrayList;
import java.util.List;

public class ReclamoDAO {
    public boolean agregar(Reclamo reclamo) {
        DataStore.RECLAMOS.put(reclamo.getNumTicket(), reclamo);
        return true;
    }

    public List<Reclamo> listar() {
        return new ArrayList<>(DataStore.RECLAMOS.values());
    }

    public List<Reclamo> listarPorEstado(String estado) {
        if (estado == null || estado.isBlank()) {
            return listar();
        }
        List<Reclamo> resultado = new ArrayList<>();
        for (Reclamo reclamo : DataStore.RECLAMOS.values()) {
            if (reclamo.getEstado().equalsIgnoreCase(estado)) {
                resultado.add(reclamo);
            }
        }
        return resultado;
    }

    public Reclamo buscar(String numTicket) {
        return DataStore.RECLAMOS.get(numTicket);
    }

    public Reclamo buscarPorTicketOSuministro(String valor) {
        if (valor == null) {
            return null;
        }
        Reclamo directo = DataStore.RECLAMOS.get(valor);
        if (directo != null) {
            return directo;
        }
        for (Reclamo reclamo : DataStore.RECLAMOS.values()) {
            if (valor.equalsIgnoreCase(reclamo.getNumSuministro())) {
                return reclamo;
            }
        }
        return null;
    }

    public boolean actualizar(Reclamo reclamo) {
        if (!DataStore.RECLAMOS.containsKey(reclamo.getNumTicket())) {
            return false;
        }
        DataStore.RECLAMOS.put(reclamo.getNumTicket(), reclamo);
        return true;
    }

    public boolean eliminar(String numTicket) {
        return DataStore.RECLAMOS.remove(numTicket) != null;
    }
}
