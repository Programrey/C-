package Logica;
public class Alumno 
{
    int id;
    String nombre;
    String apellido;
    
    public Alumno()
    {

    }
    public Alumno (int id, String nombre , String apellido)
    {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
    }
//
    public int getid()
    {
        return id;
    }
    public void setid(int id)
    {
        this.id = id;
    }

    public String getnombre()
    {
        return nombre;
    }
    public void setnombre(String nombre)
    {
        this.nombre = nombre;
    }
    
    public String getapellido()
    {
        return apellido;
    }
    public void setapellido(String apellido)
    {
        this.apellido=apellido;
    }
//
    public void mostrarNombre()
    {
        System.out.println("Hola, soy un alumno y se decir ni name");
    }
    public void saberAprobado(double calificacion)
    {
        if (calificacion >= 6)
        {
            System.out.println("aprobe");
        }
        else
        {
            System.out.println("no aprobe");
        }
    }
    
}
