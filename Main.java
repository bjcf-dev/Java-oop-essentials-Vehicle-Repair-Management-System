package taller;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

/**
 * Clase principal que gestiona el taller de reparación de vehículos.
 */
public class CornejoFloresBillyJoshuaMain {

    Scanner scanner = new Scanner(System.in);
    LinkedList<CornejoFloresBillyJoshuaClient> clients = new LinkedList<>();
    LinkedList<CornejoFloresBillyJoshuaVehicle> vehicles = new LinkedList<>();
    LinkedList<CornejoFloresBillyJoshuaMechanic> mechanics = new LinkedList<>();
    LinkedList<CornejoFloresBillyJoshuaRepair> repairs = new LinkedList<>();

    /**
     * Método principal que inicia la aplicación.
     *
     * @param args Argumentos de la línea de comandos (no utilizado).
     */
    public static void main(String[] args) {
        CornejoFloresBillyJoshuaMain main = new CornejoFloresBillyJoshuaMain();
        main.init();
        main.run();
    }

    /**
     * Inicializa los datos predefinidos.
     */
    public void init() {
        // Inicializar datos predefinidos en ArrayList y luego añadirlos a las listas LinkedList
        List<CornejoFloresBillyJoshuaClient> predefinedClients = new ArrayList<>();
        predefinedClients.add(new CornejoFloresBillyJoshuaClient("12345678A", "JOAN", "PRAT"));
        predefinedClients.add(new CornejoFloresBillyJoshuaClient("234567B9B", "JULIA", "SANZ"));
        predefinedClients.add(new CornejoFloresBillyJoshuaClient("34567891C", "MARC", "MACIA"));
        predefinedClients.add(new CornejoFloresBillyJoshuaClient("45678910D", "JOHN", "BECKER"));
        predefinedClients.add(new CornejoFloresBillyJoshuaClient("56789101E", "JUDE", "LAW"));
        clients.addAll(predefinedClients);

        List<CornejoFloresBillyJoshuaVehicle> predefinedVehicles = new ArrayList<>();
        predefinedVehicles.add(new CornejoFloresBillyJoshuaVehicle("1234ABC", "12345678A", "SEAT"));
        predefinedVehicles.add(new CornejoFloresBillyJoshuaVehicle("5678DEF", "234567B9B", "FIAT"));
        predefinedVehicles.add(new CornejoFloresBillyJoshuaVehicle("9101EFG", "234567B9B", "RENAULT"));
        predefinedVehicles.add(new CornejoFloresBillyJoshuaVehicle("1213HIJ", "234567B9B", "FORD"));
        predefinedVehicles.add(new CornejoFloresBillyJoshuaVehicle("1415KLM", "234567B9B", "MINI COOPER"));
        vehicles.addAll(predefinedVehicles);

        List<CornejoFloresBillyJoshuaMechanic> predefinedMechanics = new ArrayList<>();
        predefinedMechanics.add(new CornejoFloresBillyJoshuaMechanic("000001", "GUY", "RITCHIE"));
        predefinedMechanics.add(new CornejoFloresBillyJoshuaMechanic("000002", "BRIAN", "LOREAL"));
        predefinedMechanics.add(new CornejoFloresBillyJoshuaMechanic("000003", "JIMMY", "JAMES"));
        predefinedMechanics.add(new CornejoFloresBillyJoshuaMechanic("000004", "LEIA", "O'BRIEN"));
        predefinedMechanics.add(new CornejoFloresBillyJoshuaMechanic("000005", "ALICE", "BOND"));
        mechanics.addAll(predefinedMechanics);

        // Puedes agregar más datos predefinidos según sea necesario para otras listas

        System.out.println("Datos precargados inicializados.");
    }

    /**
     * Ejecuta el bucle principal de la aplicación.
     */
    public void run() {
        int menuItem;

        do {
            System.out.println("TALLER DE REPARACIÓN DE VEHÍCULOS");
            System.out.println("[1] Dar de alta cliente");
            System.out.println("[2] Dar de alta vehículo");
            System.out.println("[3] Dar de alta mecánico");
            System.out.println("[4] Crear ficha reparación");
            System.out.println("[5] Salir");
            System.out.println("[0] Mostrar datos");
            System.out.println("Selecciona una opción: ");

            if (scanner.hasNextInt()) {
                menuItem = scanner.nextInt();
                scanner.nextLine();

                switch (menuItem) {
                    case 1:
                        addClient();
                        break;
                    case 2:
                        addVehicle();
                        break;
                    case 3:
                        addMechanic();
                        break;
                    case 4:
                        addRepair();
                        break;
                    case 5:
                        System.out.println("Saliendo...");
                        break;
                    case 0:
                        showData();
                        break;

                    default:
                        System.out.println("Opción no válida");
                }
            } else {
                System.out.println("Opción no válida");
                scanner.nextLine();
                menuItem = -1; // Asignar un valor por defecto para evitar que el bucle se detenga
            }

            System.out.println();

        } while (menuItem != 5);
    }

    /**
     * Agrega un nuevo cliente al taller.
     */
    public void addClient() {
        System.out.println("DAR DE ALTA CLIENTE");
        // Implementa la lógica para dar de alta un cliente aquí
    }

    /**
     * Agrega un nuevo vehículo al taller.
     */
    public void addVehicle() {
        System.out.println("DAR DE ALTA VEHÍCULO");
        // Implementa la lógica para dar de alta un vehículo aquí
    }

    /**
     * Agrega un nuevo mecánico al taller.
     */
    public void addMechanic() {
        System.out.println("DAR DE ALTA MECÁNICO");
        // Implementa la lógica para dar de alta un mecánico aquí
    }

    /**
     * Crea una nueva ficha de reparación en el taller.
     */
    public void addRepair() {
        System.out.println("CREAR FICHA REPARACIÓN");
        // Implementa la lógica para crear una ficha de reparación aquí
    }

    /**
     * Muestra todos los datos almacenados en el taller.
     */
    public void showData() {
        System.out.println("...DATOS DE CLIENTES...");
        for (CornejoFloresBillyJoshuaClient client : clients) {
            System.out.println(client);
        }
        System.out.println("...DATOS DE MECÁNICOS...");
        for (CornejoFloresBillyJoshuaMechanic mechanic : mechanics) {
            System.out.println(mechanic);
        }
        System.out.println("...DATOS DE VEHÍCULOS...");
        for (CornejoFloresBillyJoshuaVehicle vehicle : vehicles) {
            System.out.println(vehicle);
        }
        System.out.println("...DATOS DE REPARACIONES...");
        for (CornejoFloresBillyJoshuaRepair repair : repairs) {
            System.out.println(repair);
        }
    }
}
