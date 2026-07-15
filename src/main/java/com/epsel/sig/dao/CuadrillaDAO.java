package com.epsel.sig.dao;
import com.epsel.sig.model.Cuadrilla;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class CuadrillaDAO {

    Connection con;

    public CuadrillaDAO() {
        con = Conexion.getConexion();
    }


    // LISTAR CUADRILLAS
    public List<Cuadrilla> listar() {

        List<Cuadrilla> lista = new ArrayList<>();

        String sql = "SELECT * FROM cuadrilla";

        try {

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                Cuadrilla c = new Cuadrilla();

                c.setNombre(rs.getString("nombre_cuadrilla"));

                lista.add(c);
            }

        } catch(Exception e) {
            System.out.println("Error al listar cuadrillas: " + e);
        }

        return lista;
    }


    // BUSCAR POR ID
    public Cuadrilla buscarPorId(String id) {

        Cuadrilla c = null;

        String sql = "SELECT * FROM cuadrilla WHERE id_cuadrilla=?";


        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, id);

            ResultSet rs = ps.executeQuery();


            if (rs.next()) {

                c = new Cuadrilla();

                c.setNombre(rs.getString("nombre_cuadrilla"));

            }


        } catch (Exception e) {

            System.out.println("Error al buscar cuadrilla: " + e);

        }


        return c;
    }}
