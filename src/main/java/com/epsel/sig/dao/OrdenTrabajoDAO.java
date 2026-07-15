package com.epsel.sig.dao;
import com.epsel.sig.model.OrdenTrabajo;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrdenTrabajoDAO {
    Connection cn = Conexion.getConexion();


    // AGREGAR
    public boolean agregar(OrdenTrabajo ot){

        String sql = "INSERT INTO Orden_Trabajo(codigo_ot, fecha_emision, especificacion_tecnica, estado_ot, id_reclamo, id_cuadrilla) VALUES(?,?,?,?,?,?)";

        try{

            PreparedStatement ps = cn.prepareStatement(sql);


            ps.setString(6, ot.getIdCuadrilla());

            ps.executeUpdate();

            return true;

        }catch(SQLException e){

            return false;
        }
    }



    // LISTAR
    public List<OrdenTrabajo> listar(){

        List<OrdenTrabajo> lista = new ArrayList<>();

        String sql = "SELECT * FROM Orden_Trabajo";


        try{

            PreparedStatement ps = cn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();


            while(rs.next()){

                OrdenTrabajo ot = new OrdenTrabajo();


                ot.setIdCuadrilla(rs.getString("id_cuadrilla"));


                lista.add(ot);

            }


        }catch(SQLException e){

        }


        return lista;

    }




    // ACTUALIZAR
    public boolean actualizar(OrdenTrabajo ot){


        String sql = "UPDATE Orden_Trabajo SET codigo_ot=?, fecha_emision=?, especificacion_tecnica=?, estado_ot=?, id_reclamo=?, id_cuadrilla=? WHERE id_orden_trabajo=?";


        try{


            PreparedStatement ps = cn.prepareStatement(sql);


            ps.setString(6, ot.getIdCuadrilla());


            ps.executeUpdate();


            return true;


        }catch(SQLException e){

            return false;
        }

    }




    // ELIMINAR
    public boolean eliminar(int id){


        String sql="DELETE FROM Orden_Trabajo WHERE id_orden_trabajo=?";


        try{


            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setInt(1,id);

            ps.executeUpdate();


            return true;


        }catch(SQLException e){

            return false;
        }
    }
}
