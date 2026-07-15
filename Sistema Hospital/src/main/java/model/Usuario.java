package model;

public class Usuario {

    private int id;
    private String usuario;
    private String clave;
    private String rol;


    public Usuario(int id,String usuario,String clave,String rol){

        this.id=id;
        this.usuario=usuario;
        this.clave=clave;
        this.rol=rol;

    }


    public String getUsuario(){
        return usuario;
    }


    public String getClave(){
        return clave;
    }


    public String getRol(){
        return rol;
    }
}