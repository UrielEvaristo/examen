public class Personaje {
    protected String nombre;
    protected int edad;
    protected String raza;
    protected int nivel;
    public static int totalPersonajes = 0;

    public Personaje(String nombre, int edad, String raza, int nivel) {
        this.nombre = nombre;
        this.edad = edad;
        this.raza = raza;
        this.nivel = nivel;
        totalPersonajes++; 
    }

    public void mostrarInfo() {
        System.out.println("Info: " + nombre + " | Edad: " + edad + " | Raza: " + raza + " | Nivel: " + nivel);
    }

    public void saludar() {
        System.out.println(" soy " + nombre + " y estoy listo para la aventura");
    }
}