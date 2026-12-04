import java.util.Scanner;

public class Parqueadero {

    
    static String[][] parqueadero = new String[5][5];
    
    static String[] placas = new String[25];
    static String[] tiposVehiculo = new String[25];
    static int totalRegistrados = 0;

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        inicializarParqueadero();
        int opcion;

        do {
            System.out.println("\n=== SISTEMA DE GESTION DE PARQUEADERO ===");
            System.out.println("1. Registrar vehiculo y asignar espacio");
            System.out.println("2. Mostrar mapa del parqueadero");
            System.out.println("3. Consultar espacios libres y ocupados");
            System.out.println("4. Salir y ver resumen");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine(); 

            switch (opcion) {
                case 1:
                    registrarYAsignar();
                    break;
                case 2:
                    mostrarMapa();
                    break;
                case 3:
                    consultarEspacios();
                    break;
                case 4:
                    contarVehiculosPorTipo();
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opcion no valida. Intente de nuevo.");
            }
        } while (opcion != 4);
    }


    public static void inicializarParqueadero() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                parqueadero[i][j] = "L";
            }
        }
    }


    public static void registrarYAsignar() {
        if (totalRegistrados >= 25) {
            System.out.println("¡El parqueadero esta completamente lleno!");
            return;
        }

        System.out.print("Ingrese la placa del vehiculo: ");
        String placa = sc.nextLine().toUpperCase();

        String tipo;
        do {
            System.out.print("Ingrese tipo de vehiculo ('A' para Automovil, 'M' para Motocicleta): ");
            tipo = sc.nextLine().toUpperCase();
        } while (!tipo.equals("A") && !tipo.equals("M"));

        int fila, columna;
        while (true) {
            System.out.print("Ingrese fila (0 a 4): ");
            fila = sc.nextInt();
            System.out.print("Ingrese columna (0 a 4): ");
            columna = sc.nextInt();
            sc.nextLine(); 

            if (fila >= 0 && fila < 5 && columna >= 0 && columna < 5) {
                if (parqueadero[fila][columna].equals("L")) {
                    parqueadero[fila][columna] = tipo;
                    placas[totalRegistrados] = placa;
                    tiposVehiculo[totalRegistrados] = tipo;
                    totalRegistrados++;
                    System.out.println("Vehiculo registrado y asignado exitosamente en [" + fila + "][" + columna + "].");
                    break;
                } else {
                    System.out.println("Ese espacio ya esta ocupado. Elija otro.");
                }
            } else {
                System.out.println("Coordenadas fuera de rango (0-4). Intente de nuevo.");
            }
        }
    }

    
    public static void mostrarMapa() {
        System.out.println("Funcion en desarrollo por Estudiante 2...");
    }

    
    public static void consultarEspacios() {
        System.out.println("Funcion en desarrollo por Estudiante 2...");
    }

    
    public static void contarVehiculosPorTipo() {
        System.out.println("Funcion de cierre pendiente...");
    }
}
