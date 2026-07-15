package model;

public class Paciente {


    private int id;
    private String nombre;
    private String cedula;
    private String telefono;


    public Paciente(int id,String nombre,String cedula,String telefono){

        this.id=id;
        this.nombre=nombre;
        this.cedula=cedula;
        this.telefono=telefono;

    }


    public String getNombre(){
        return nombre;
    }


    public String getCedula(){
        return cedula;
    }


    public String getTelefono(){
        return telefono;
    }

}