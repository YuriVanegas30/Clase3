import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("¿Cuál es tu nombre? ");
        String nombre = sc.nextLine();
        
        System.out.print("¿Cuántos años tienes? ");
        int edad = sc.nextInt();
        
        System.out.println("Hola, " + nombre + "!");
        System.out.println("En 5 años tendrás " + (edad + 5) + " años.");
        
        sc.close();
    }
}