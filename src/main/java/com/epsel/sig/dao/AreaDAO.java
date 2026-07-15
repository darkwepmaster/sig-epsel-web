package com.epsel.sig.dao;
import com.epsel.sig.model.Area;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AreaDAO {
    Connection cn = Conexion.getConexion();


    public boolean agregar(Area a){

        String sql="INSERT INTO Area(nombreArea,descripcion) VALUES(?,?)";

        try{

            PreparedStatement ps=cn.prepareStatement(sql);

            ps.setString(1,a.getNombreArea());

            ps.executeUpdate();

            return true;

        }catch(SQLException ex){
            return false;
        }
    }


    public List<Area> listar(){

        List<Area> lista=new ArrayList<>();

        String sql="SELECT * FROM Area";

        try{

            PreparedStatement ps=cn.prepareStatement(sql);
            ResultSet rs=ps.executeQuery();

            while(rs.next()){

                Area a=new Area();

                a.setNombreArea(rs.getString("nombreArea"));

                lista.add(a);
            }

        }catch(SQLException ex){}

        return lista;
    }


    public boolean actualizar(Area a){

        String sql="UPDATE Area SET nombreArea=?,descripcion=? WHERE idArea=?";

        try{

            PreparedStatement ps=cn.prepareStatement(sql);

            ps.setString(1,a.getNombreArea());

            ps.executeUpdate();

            return true;

        }catch(SQLException ex){
            return false;
        }
    }


    public boolean eliminar(int id){

        String sql="DELETE FROM Area WHERE idArea=?";

        try{

            PreparedStatement ps=cn.prepareStatement(sql);

            ps.setInt(1,id);

            ps.executeUpdate();

            return true;

        }catch(SQLException ex){
            return false;
        }
    }
}
