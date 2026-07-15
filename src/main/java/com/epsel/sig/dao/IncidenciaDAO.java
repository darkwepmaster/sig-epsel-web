package com.epsel.sig.dao;

import com.epsel.sig.config.Conexion;
import com.epsel.sig.model.Incidencia;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class IncidenciaDAO {
    
    public void inicializarTabla() {
        String sql = "CREATE TABLE IF NOT EXISTS incidencias (" +
                     "id INT AUTO_INCREMENT PRIMARY KEY," +
                     "nro_suministro VARCHAR(20)," +
                     "tipo_averia VARCHAR(100)," +
                     "referencia_ubicacion VARCHAR(255)," +
                     "estado VARCHAR(50)," +
                     "fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                     ")";
        try {
            Connection con = Conexion.getConnection();
            if (con == null) return;
            PreparedStatement ps = con.prepareStatement(sql);
            ps.executeUpdate();
            ps.close();
            con.close();
        } catch (Exception e) {
            System.out.println("No se pudo inicializar la tabla: " + e.getMessage());
        }
    }

    public boolean registrarIncidencia(Incidencia incidencia) {
        inicializarTabla();
        String sql = "INSERT INTO incidencias (nro_suministro, tipo_averia, referencia_ubicacion, estado) VALUES (?, ?, ?, ?)";
        try {
            Connection con = Conexion.getConnection();
            if (con == null) return false;
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, incidencia.getNroSuministro());
            ps.setString(2, incidencia.getTipoAveria());
            ps.setString(3, incidencia.getReferenciaUbicacion());
            ps.setString(4, incidencia.getEstado());
            int filas = ps.executeUpdate();
            ps.close();
            con.close();
            return filas > 0;
        } catch (Exception e) {
            System.out.println("No se pudo registrar: " + e.getMessage());
            return false;
        }
    }

    public List<Incidencia> listarIncidencias() {
        inicializarTabla();
        List<Incidencia> lista = new ArrayList<>();
        String sql = "SELECT * FROM incidencias ORDER BY id DESC";
        try {
            Connection con = Conexion.getConnection();
            if (con == null) return lista;
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                Incidencia i = new Incidencia();
                i.setId(rs.getInt("id"));
                i.setNroSuministro(rs.getString("nro_suministro"));
                i.setTipoAveria(rs.getString("tipo_averia"));
                i.setReferenciaUbicacion(rs.getString("referencia_ubicacion"));
                i.setEstado(rs.getString("estado"));
                i.setFechaRegistro(rs.getString("fecha_registro"));
                lista.add(i);
            }
            rs.close();
            ps.close();
            con.close();
        } catch (Exception e) {
            System.out.println("No se pudo listar: " + e.getMessage());
        }
        return lista;
    }
}
