package dao;

import java.sql.*;

public class PacienteDAO {


    public void guardar(String nombre,String cedula,String telefono){

        try{

            Connection con = Conexion.conectar();


            String sql =
                    "INSERT INTO pacientes(nombre,cedula,telefono) VALUES(?,?,?)";


            PreparedStatement ps =
                    con.prepareStatement(sql);


            ps.setString(1,nombre);
            ps.setString(2,cedula);
            ps.setString(3,telefono);


            ps.executeUpdate();


        }catch(Exception e){

            System.out.println(e.getMessage());

        }

    }
}