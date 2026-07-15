package com.epsel.sig.dao;

import com.epsel.sig.model.Abonado;
import com.epsel.sig.model.Area;
import com.epsel.sig.model.Cuadrilla;
import com.epsel.sig.model.Empleado;
import com.epsel.sig.model.OrdenTrabajo;
import com.epsel.sig.model.Reclamo;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

public final class DataStore {
    public static final Map<String, Abonado> ABONADOS = new LinkedHashMap<>();
    public static final Map<String, Area> AREAS = new LinkedHashMap<>();
    public static final Map<String, Cuadrilla> CUADRILLAS = new LinkedHashMap<>();
    public static final Map<String, Empleado> EMPLEADOS = new LinkedHashMap<>();
    public static final Map<String, Reclamo> RECLAMOS = new LinkedHashMap<>();
    public static final Map<String, OrdenTrabajo> ORDENES = new LinkedHashMap<>();

    private static int ticketSequence = 45;
    private static int ordenSequence = 8;

    private DataStore() {
    }

    static {
        seed();
    }

    public static synchronized String nextTicket() {
        return "TK-" + LocalDateTime.now().toLocalDate().toString().replace("-", "") + "-" + String.format("%03d", ticketSequence++);
    }

    public static synchronized String nextOrden() {
        return "OT-" + String.format("%04d", ordenSequence++);
    }

    private static void seed() {
        AREAS.put("AR-01", new Area("AR-01", "Plataforma Comercial", "Registro y atención inicial del abonado"));
        AREAS.put("AR-02", new Area("AR-02", "Catastro Comercial", "Validación de suministros y cobertura"));
        AREAS.put("AR-03", new Area("AR-03", "Operaciones y Mantenimiento", "Supervisión de cuadrillas y OTs"));
        AREAS.put("AR-04", new Area("AR-04", "Cuadrilla Técnica", "Trabajo operativo en campo"));

        ABONADOS.put("10203040", new Abonado("10203040", "44889911", "Juan", "Pérez Salazar",
                "Calle Grau 320, Chiclayo", "979111222", "juan.perez@mail.com", "Chiclayo Centro",
                "-6.7714,-79.8409", "Activo"));
        ABONADOS.put("10203041", new Abonado("10203041", "40556677", "María", "Gómez Vera",
                "Av. Sáenz Peña 123, Chiclayo", "978333444", "maria.gomez@mail.com", "Chiclayo Centro",
                "-6.7731,-79.8422", "Activo"));
        ABONADOS.put("10203042", new Abonado("10203042", "43332211", "Carlos", "Rojas Díaz",
                "Av. Salaverry 880, José Leonardo Ortiz", "977555666", "carlos.rojas@mail.com",
                "José Leonardo Ortiz", "-6.7632,-79.8365", "Activo"));
        ABONADOS.put("10203043", new Abonado("10203043", "46667788", "Ana", "Torres Mío",
                "Calle Los Ficus 245, La Victoria", "976777888", "ana.torres@mail.com", "La Victoria",
                "-6.7994,-79.8364", "Activo"));

        CUADRILLAS.put("CUAD-01", new Cuadrilla("CUAD-01", "Operarios Saneamiento", "Chiclayo Centro",
                "Mañana", "En campo", 75, "EPL-210", "TR-003"));
        CUADRILLAS.put("CUAD-02", new Cuadrilla("CUAD-02", "Mantenimiento Redes", "José Leonardo Ortiz",
                "Mañana", "Asignada", 40, "EPL-225", "TR-004"));
        CUADRILLAS.put("CUAD-03", new Cuadrilla("CUAD-03", "Emergencias Agua", "La Victoria",
                "Tarde", "Disponible", 100, "EPL-318", "TR-005"));
        CUADRILLAS.put("CUAD-04", new Cuadrilla("CUAD-04", "Soporte Alcantarillado", "Chiclayo Norte",
                "Tarde", "Disponible", 10, "EPL-402", "TR-006"));

        EMPLEADOS.put("supervisor@epsel.com.pe", new Empleado("TR-001", "40223311", "Rosa", "Castillo",
                "Supervisor de Operaciones", "Supervisor", "supervisor@epsel.com.pe", "123456", "AR-03", ""));
        EMPLEADOS.put("operador@epsel.com.pe", new Empleado("TR-002", "41889920", "Luis", "Mendoza",
                "Operador de Plataforma Comercial", "Operador", "operador@epsel.com.pe", "123456", "AR-01", ""));
        EMPLEADOS.put("cuadrilla@epsel.com.pe", new Empleado("TR-003", "45550123", "Jhon", "Suarez",
                "Técnico de Campo", "Cuadrilla", "cuadrilla@epsel.com.pe", "123456", "AR-04", "CUAD-01"));

        Reclamo r1 = new Reclamo("TK-20260713-042", "10203040", LocalDateTime.now().minusHours(6),
                "Colapso de desagüe", "Buzón colapsado con retorno de aguas residuales",
                "Frente al mercado central", "OT Asignada - En ejecución", "Urgente");
        r1.agregarEvento("Pendiente de validación", "Ticket EN1 generado en plataforma", "Operador");
        r1.agregarEvento("Procedente - Pendiente de OT", "Fuga en red matriz confirmada", "Supervisor");
        r1.agregarEvento("OT Asignada - En ejecución", "OT-0006 asignada a CUAD-01", "Supervisor");
        RECLAMOS.put(r1.getNumTicket(), r1);

        OrdenTrabajo ot1 = new OrdenTrabajo("OT-0006", r1.getNumTicket(), "CUAD-01", LocalDateTime.now().minusHours(5),
                "Urgente", "OT Asignada - En ejecución", "Desatoro de buzón y limpieza de colector",
                "-6.7714,-79.8409");
        ORDENES.put(ot1.getNumOT(), ot1);

        Reclamo r2 = new Reclamo("TK-20260713-043", "10203041", LocalDateTime.now().minusHours(4),
                "Rotura de tubería", "Rotura visible en vía pública", "Av. Sáenz Peña cdra. 1",
                "Trabajo Concluido - Pendiente de Acta", "Alta");
        r2.agregarEvento("Pendiente de validación", "Ticket EN1 generado", "Abonado");
        r2.agregarEvento("Procedente - Pendiente de OT", "Factibilidad confirmada", "Supervisor");
        r2.agregarEvento("OT Asignada - En ejecución", "OT-0007 asignada a CUAD-02", "Supervisor");
        r2.agregarEvento("Trabajo Concluido - Pendiente de Acta", "Se reemplazó tubería PVC de 6 pulgadas", "Cuadrilla");
        RECLAMOS.put(r2.getNumTicket(), r2);

        OrdenTrabajo ot2 = new OrdenTrabajo("OT-0007", r2.getNumTicket(), "CUAD-02", LocalDateTime.now().minusHours(3),
                "Alta", "Trabajo Concluido - Pendiente de Acta", "Reparación ejecutada, falta acta EN5",
                "-6.7731,-79.8422");
        ORDENES.put(ot2.getNumOT(), ot2);

        Reclamo r3 = new Reclamo("TK-20260713-044", "10203043", LocalDateTime.now().minusHours(2),
                "Fuga de agua", "Filtración constante en vereda", "Altura parque principal",
                "Pendiente de validación", "Alta");
        r3.agregarEvento("Pendiente de validación", "Ticket EN1 generado y enviado a bandeja", "Operador");
        RECLAMOS.put(r3.getNumTicket(), r3);
    }
}
