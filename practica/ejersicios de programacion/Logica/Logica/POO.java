package Logica;
public class POO
{
    public static void main (String args [])
    {
        Alumno alu1 = new Alumno();
        Alumno alu2 = new Alumno(5,"Manuel", "Padilla");

        System.out.println("la id del alumno  es : "+ alu2.getid());
        System.out.println("el nombre es :" + alu2.getnombre());
        System.out.println("su apelldio es :"+ alu2.getapellido());

        System.out.println("-------------------------------------------------");
        alu1.setid(8);
        alu1.setapellido("Rojas");
        alu1.setnombre("reynaldo");
        System.out.println("---------------------------------");
        System.out.println("la id del alumno 2 es : "+ alu1.getid());
        System.out.println("el nombre 2 es :" + alu1.getnombre());
        System.out.println("su apelldio 2 es :"+ alu1.getapellido());

        alu2.setid(35);
System.out.println("------------------------------------");
        System.out.println("la id del alumno  es : "+ alu2.getid());
        System.out.println("el nombre es :" + alu2.getnombre());
        System.out.println("su apelldio es :"+ alu2.getapellido());
    }
}