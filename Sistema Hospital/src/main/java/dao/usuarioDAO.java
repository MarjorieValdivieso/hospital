package dao;

import java.sql.*;

public class UsuarioDAO {


    public boolean login(String usuario,String clave){

        try{

            Connection con = Conexion.conectar();


            String sql =
                    "SELECT * FROM usuarios WHERE usuario=? AND clave=?";


            PreparedStatement ps =
                    con.prepareStatement(sql);


            ps.setString(1,usuario);
            ps.setString(2,clave);


            ResultSet rs = ps.executeQuery();


            return rs.next();


        }catch(Exception e){

            System.out.println(e.getMessage());
            return false;
        }
    }
}