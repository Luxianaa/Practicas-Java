import java.util.Scanner;


public class HolaMundo {

    public static void main(String[] args) {
        System.out.println("Probando");
        Scanner sc= new Scanner(System.in); //crea un objeto scanner
        int edad = 20;
        double peso= 60.3;
        String nombre = "Luciana";
        boolean activo = true;
        System.out.println("Usted tiene" + edad + "\nse llama:"+ nombre + "\npesa"+ peso +"\nsu estado es"+ activo);

        //Operaciones
        int a = 2;
        int b = 5;
        System.out.println("el valor de a es :"+ a);
        System.out.println("el valor de b es :"+ b);
        System.out.println("La suma de a + b es :"+ (a + b ) );
        System.out.println("La resta de a - b es :"+ (a - b ) );
        System.out.println("La suma de a x b es :"+ (a  * b ) );
        System.out.println("La suma de a / b es :"+ (a / b ) );


    }
}
