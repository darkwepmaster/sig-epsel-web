package com.epsel.sig;

import com.epsel.sig.dao.Conexion;
import java.sql.Connection;
public class Main {
    public static void main(String[] args) {

            Connection conexion = Conexion.getConexion();

            if (conexion != null) {

                System.out.println("====================================");
                System.out.println("   CONEXIÓN EXITOSA A MYSQL");
                System.out.println("   Base de datos: BD_SGID_EPSEL");
                System.out.println("====================================");

                Conexion.cerrarConexion(conexion);

            } else {

                System.out.println("====================================");
                System.out.println(" ERROR AL CONECTAR CON LA BASE");
                System.out.println("====================================");

            }

        }
}