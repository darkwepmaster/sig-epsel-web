package com.epsel.sig.dao;
import java.sql.*;
import com.epsel.sig.model.Empleado;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoDAO {
    Connection cn = Conexion.getConexion();

    public boolean agregar(Empleado e) {

        String sql = "INSERT INTO Empleado(nombre, apellido, dni, telefono, idArea) VALUES(?,?,?,?,?)";

        try {

            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(3, e.getDni());
            ps.setString(5, e.getIdArea());

            ps.executeUpdate();

            return true;

        } catch(SQLException ex) {
            return false;
        }
    }


    public List<Empleado> listar(){

        List<Empleado> lista = new ArrayList<>();

        String sql = "SELECT * FROM Empleado";

        try {

            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                Empleado e = new Empleado();

                e.setDni(rs.getString("dni"));
                e.setIdArea(rs.getString("idArea"));

                lista.add(e);
            }

        }catch(SQLException ex){}

        return lista;
    }


    public boolean actualizar(Empleado e){

        String sql="UPDATE Empleado SET nombre=?, apellido=?, dni=?, telefono=?, idArea=? WHERE idEmpleado=?";

        try{

            PreparedStatement ps=cn.prepareStatement(sql);


            ps.setString(3,e.getDni());
            ps.setString(5,e.getIdArea());

            ps.executeUpdate();

            return true;

        }catch(SQLException ex){
            return false;
        }
    }


    public boolean eliminar(int id){

        String sql="DELETE FROM Empleado WHERE idEmpleado=?";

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
