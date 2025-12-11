import java.util.Scanner;

public class EjScanner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);





        System.out.println("Ingrese sus datos:");
        System.out.println(("\n--------------------------------"));
        System.out.println("Introduzca el nombre:");
        String nombre = sc.nextLine();
        System.out.println("Introduzca el apellido:");
        String apellido = sc.nextLine();
        System.out.println("Introduzca el edad:");
        int edad = sc.nextInt();
        System.out.println("Introduzca el peso:");
        double peso = sc.nextDouble();

        System.out.println("Nombre: " + nombre);
        System.out.println("Apellido: " + apellido);
        System.out.println("edad: "+ edad );
        System.out.println("peso: "+ peso);
    }
}
