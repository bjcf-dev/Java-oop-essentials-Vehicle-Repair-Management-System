package taller;

/**
 * Clase que representa un vehículo.
 */
public class CornejoFloresBillyJoshuaVehicle {
    private final String plate; // Matrícula del vehículo
    private final String idClient; // Identificador del cliente propietario del vehículo
    private final String model; // Modelo del vehículo

    /**
     * Constructor de la clase Vehicle.
     * @param plate Matrícula del vehículo.
     * @param idClient Identificador del cliente propietario del vehículo.
     * @param model Modelo del vehículo.
     */
    public CornejoFloresBillyJoshuaVehicle(String plate, String idClient, String model) {
        this.plate = plate;
        this.idClient = idClient;
        this.model = model;
    }

    /**
     * Método toString para representar la información del vehículo en forma de cadena de texto.
     * @return Una cadena que representa al vehículo.
     */
    @Override
    public String toString() {
        return "Vehicle{" +
                "plate='" + plate + '\'' +
                ", idClient='" + idClient + '\'' +
                ", model='" + model + '\'' +
                '}';
    }
}
