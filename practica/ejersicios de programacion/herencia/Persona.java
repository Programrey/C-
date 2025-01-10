package herencia;

public class Persona 
{
    int id;
    String dni;
    String nombre;
    String apellido;
    String domicilio;
    String telefono;
    
    public Persona()
    {
    }

    public Persona (int id, String dni ,String nombre , String apellido, String domicio , String telefono)
    {
        this.id = id;
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.domicilio = domicio;
        this.telefono = telefono;
    }
    public int getid()
    {
        return id;
    }
    public void setid( int id)
    {
        this.id=id;
    }
    public String getdni()
    {
        return dni;
    }
    public void getdni(String dni)
    {
        this.dni=dni;
    }
    public String getnombre()
    {
        return nombre;
    }
    public void setnombre(String nombre)
    {
        this.nombre = nombre;
    }
    public String getapellido ()
    {
        return apellido;
    }
    public void setapellido (String apellido)
    {
        this.apellido = apellido;
    }
    public String getdomicilio ()
    {
        return domicilio;
    }
    public void setdomicio(String domicio)
    {
        this.domicilio = domicio;
    }
    public String gettelefono()
    {
        return telefono;
    }
    public void settelefono (String telefono)
    {
        this.telefono = telefono;
    } 

}
