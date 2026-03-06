public class Main {
    public static void main(String[] args) {
      
        PedirDatos input = new PedirDatos();
        int opcion = 0;

        do {
           
            System.out.println("1. Crear Mago");
            System.out.println("2. Crear Guerrero");
            System.out.println("3. Mostrar total de personajes");
            System.out.println("4. Salir");
            opcion = input.pedirEntero("Elige una opcion");

    

            if (opcion == 1) {
        
                String nombre = input.pedirCadna("Nombre: ");
                int edad = input.pedirEntero("Edad: ");
                String raza = input.pedirCadna("Raza: ");
                int nivel = input.pedirEntero("Nivel: ");
                String tipoMagia = input.pedirCadna("Tipo de Magia: ");
                int mana = input.pedirEntero("Mana: ");

        
                Mago mago = new Mago(nombre, edad, raza, nivel, tipoMagia, mana);
                
          
              
                mago.mostrarInfo();
                mago.saludar();
                mago.lanzarHechizo();
                mago.mostrarMana();

            } else if (opcion == 2) {
        
               
                String nombre = input.pedirCadna("Nombre: ");
                int edad = input.pedirEntero("Edad: ");
                String raza = input.pedirCadna("Raza: ");
                int nivel = input.pedirEntero("Nivel: ");
                String arma = input.pedirCadna("Arma: ");
                int fuerza = input.pedirEntero("Fuerza: ");

         
                Guerrero guerrero = new Guerrero(nombre, edad, raza, nivel, arma, fuerza);
                
         
              
                guerrero.mostrarInfo();
                guerrero.saludar();
                guerrero.atacar();
                guerrero.entrenarFuerza();
                guerrero.mostrarFuerza();

            } else if (opcion == 3) {
            
                System.out.println("Total de personajes creados: " + Personaje.totalPersonajes);
                
            } else if (opcion != 4) {
                System.out.println("opcion no valida");
            }

        } while (opcion != 4);
        
        System.out.println("Saliendo del programa...");
    }
}