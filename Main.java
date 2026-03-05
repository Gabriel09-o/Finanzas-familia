import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    // Feature ingresos
    //Feature gastos
    // Feature saldo
    // Feature menu
    // Feature listar ingresos y gastos
    // Feature roles familiares

    static ArrayList<Double> ingresos = new ArrayList<>();
    static ArrayList<Double> gastos = new ArrayList<>();

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int opcion;

        do { 
            
            System.out.println("\n===== SISTEMA FINANZAS FAMILIARES =====");
            System.out.println("1. Registrar ingreso");
            System.out.println("2. Registrar gasto");
            System.out.println("3. Ver ingresos");
            System.out.println("4. Ver gastos");
            System.out.println("5. Ver saldo");
            System.out.println("0. Salir");

            opcion = sc.nextInt();

            switch (opcion){

                case 1:
                    System.out.println("Ingrese valor del ingreso:");
                    double ingreso = sc.nextDouble();
                    ingresos.add(ingreso);
                    System.out.println("Ingreso registrado");
                    break;

                case 2:
                    System.out.println("Ingrese valor del gasto:");
                    double gasto = sc.nextDouble();
                    gastos.add(gasto);
                    System.out.println("Gasto registrado");
                    break;

                case 3:
                    System.out.println("Lista de ingresos:");
                    for (double i : ingresos) {
                        System.out.println(i);
                    }
                    break;

                case 4:
                    System.out.println("Lista de gastos:");
                    for (double g : gastos) {
                        System.out.println(g);
                    }
                    break;

                case 5:
                    double totalIngresos = 0;
                    double totalGastos = 0;

                    for (double i : ingresos) {
                        totalIngresos += i;
                    }

                    for (double g : gastos) {
                        totalGastos += g;
                    }

                    double saldo = totalIngresos - totalGastos;

                    System.out.println("Saldo actual: " + saldo);
                    break;

                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opcion invalida");

            }

        } while (opcion != 0);
    }
}