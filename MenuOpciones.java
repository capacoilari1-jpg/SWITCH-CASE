import java.util.Scanner;

public class MenuOpciones {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== MENU DE OPCIONES =====");
        System.out.println("1. Registrar");
        System.out.println("2. Buscar");
        System.out.println("3. Eliminar");
        System.out.println("4. Salir");

        System.out.print("Seleccione una opción: ");
        int opcion = sc.nextInt();

        switch (opcion) {

            case 1:
                System.out.println("Usted está registrando");
                break;

            case 2:
                System.out.println("Usted está buscando");
                break;

            case 3:
                System.out.println("Usted está eliminando");
                break;

            case 4:
                System.out.println("Usted está saliendo");
                break;

            default:
                System.out.println("Opción no válida");
        }

        sc.close();
    }
}