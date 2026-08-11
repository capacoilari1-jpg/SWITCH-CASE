import java.util.Scanner;

public class Cajero2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double saldo = 1000;
        int opcion;

        while (true) {

            System.out.println("\n=CAJERO AUTOMÁTICO");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Depositar");
            System.out.println("3. Retirar");
            System.out.println("4. Salir");

            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    System.out.println("Su saldo es: S/ " + saldo);
                    break;

                case 2:
                    System.out.print("Ingrese el monto a depositar: ");
                    double deposito = sc.nextDouble();

                    saldo = saldo + deposito;

                    System.out.println("Depósito realizado.");
                    System.out.println("Su nuevo saldo es: S/ " + saldo);
                    break;

                case 3:
                    System.out.print("Ingrese el monto a retirar: ");
                    double retiro = sc.nextDouble();

                    if (retiro <= saldo) {
                        saldo = saldo - retiro;

                        System.out.println("Retiro realizado.");
                        System.out.println("Su nuevo saldo es: S/ " + saldo);
                    } else {
                        System.out.println("Saldo insuficiente.");
                    }
                    break;

                case 4:
                    System.out.println("Gracias por utilizar el cajero.");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

            if (opcion == 4) {
                break;
            }
        }

        sc.close();
    }
}