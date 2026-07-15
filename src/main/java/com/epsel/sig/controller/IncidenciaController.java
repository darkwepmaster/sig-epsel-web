package com.epsel.sig.controller;

import com.epsel.sig.dao.IncidenciaDAO;
import com.epsel.sig.model.Incidencia;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class IncidenciaController {

    private final IncidenciaDAO incidenciaDAO = new IncidenciaDAO();

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/registro")
    public String mostrarRegistro() {
        return "registro_incidencia";
    }

    @PostMapping("/registro")
    public String procesarRegistro(
            @RequestParam("nroSuministro") String nroSuministro,
            @RequestParam("tipoAveria") String tipoAveria,
            @RequestParam("referenciaUbicacion") String referenciaUbicacion,
            Model model) {
        
        Incidencia incidencia = new Incidencia();
        incidencia.setNroSuministro(nroSuministro);
        incidencia.setTipoAveria(tipoAveria);
        incidencia.setReferenciaUbicacion(referenciaUbicacion);
        incidencia.setEstado("Pendiente de validación");
        
        boolean exito = incidenciaDAO.registrarIncidencia(incidencia);
        
        if (exito) {
            model.addAttribute("mensaje", "Incidencia registrada con éxito. Ticket generado.");
            model.addAttribute("tipo", "success");
        } else {
            model.addAttribute("mensaje", "Error al registrar la incidencia. Intente nuevamente.");
            model.addAttribute("tipo", "error");
        }
        return "registro_incidencia";
    }

    @GetMapping("/supervisor")
    public String dashboardSupervisor(Model model) {
        List<Incidencia> incidencias = incidenciaDAO.listarIncidencias();
        model.addAttribute("incidencias", incidencias);
        return "dashboard_supervisor";
    }

    @GetMapping("/ordenes")
    public String ordenesTrabajo() {
        return "ordenesTrabajo";
    }

    @GetMapping("/cierre")
    public String cierreReclamo() {
        return "cierreReclamo";
    }

    @GetMapping("/menu")
    public String menuPrincipal() {
        return "menu";
    }

    @GetMapping("/trazabilidad")
    public String consultarTrazabilidad() {
        return "trazabilidad";
    }
}
