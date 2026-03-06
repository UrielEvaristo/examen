import java.util.Scanner;
public class examen{
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
char genero, continuar;
int edad;
int contador = 0;
// Contadores por género
int hombres = 0, mujeres = 0;
// Contadores por edad
int ninos = 0, adolescentes = 0, adultoJoven = 0, adultos = 0, terceraEdad = 0;
do {
contador++;
System.out.println("\nRegistro número " + contador);
System.out.print("Ingrese el genero (h/m): ");
genero = sc.next().charAt(0);
if (genero != 'h' && genero != 'm') {
System.out.println("Genero invalido");
contador--;
continue;
}
System.out.print("Ingrese la edad: ");
edad = sc.nextInt();
if (edad <= 0) {
System.out.println("Edad invalida");
contador--;
continue;
}
// Contar género
if (genero == 'h') {
hombres++;
} else {
mujeres++;
}
// Clasificación por edad
if (edad >= 1 && edad <= 15) {
ninos++;
} else if (edad <= 20) {
adolescentes++;
} else if (edad <= 30) {
adultoJoven++;
} else if (edad <= 60) {
adultos++;
} else {
terceraEdad++;
}
System.out.print("¿Desea ingresar otro registro?(s/n): ");
continuar = sc.next().charAt(0);
} while (continuar == 's'){
// Resultados
System.out.println("\n--- RESUMEN ---");
System.out.println("Total de registros: " + contador);
System.out.println("Hombres: " + hombres);
System.out.println("Mujeres: " + mujeres);
System.out.println("Niños (1-15): " + ninos);
System.out.println("Adolescentes (16-20): " + adolescentes);
System.out.println("Adulto joven (21-30): " + adultoJoven);
System.out.println("Adultos (31-60): " + adultos);
System.out.println("Tercera edad (60+): " + terceraEdad);
}
}
}