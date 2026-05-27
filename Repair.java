package taller;

/**
 * Clase que representa una ficha de reparación de un vehículo en un taller.
 * Esta clase gestiona los detalles de las reparaciones asignadas a vehículos específicos.
 */
public class CornejoFloresBillyJoshuaRepair {
    // Atributos privados para almacenar la información de la reparación.
    private String plate; // Matrícula del vehículo a reparar
    private String idMechanic; // Identificador del mecánico asignado a la reparación
    private String state; // Estado de la reparación: abierta, en curso, acabada

    /**
     * Constructor de la clase Repair.
     * Inicializa una nueva ficha de reparación con los detalles especificados.
     *
     * @param plate Matrícula del vehículo a reparar.
     * @param idMechanic Identificador del mecánico asignado a la reparación.
     * @param state Estado inicial de la reparación.
     */
    public CornejoFloresBillyJoshuaRepair(String plate, String idMechanic, String state) {
        this.plate = plate;
        this.idMechanic = idMechanic;
        this.state = state;
    }

    // Métodos getters y setters con anotaciones para suprimir advertencias de método no utilizado.

    /**
     * Obtiene la matrícula del vehículo a reparar.
     * Este método está actualmente no utilizado pero se mantiene para futura expansión.
     *
     * @return La matrícula del vehículo.
     */
    @SuppressWarnings("unused")
    public String getPlate() {
        return plate;
    }

    /**
     * Establece la matrícula del vehículo a reparar.
     * Este método está actualmente no utilizado pero se mantiene para futura expansión.
     *
     * @param plate La nueva matrícula del vehículo.
     */
    @SuppressWarnings("unused")
    public void setPlate(String plate) {
        this.plate = plate;
    }

    /**
     * Obtiene el identificador del mecánico asignado a la reparación.
     * Este método está actualmente no utilizado pero se mantiene para futura expansión.
     *
     * @return El identificador del mecánico.
     */
    @SuppressWarnings("unused")
    public String getIdMechanic() {
        return idMechanic;
    }

    /**
     * Establece el identificador del mecánico asignado a la reparación.
     * Este método está actualmente no utilizado pero se mantiene para futura expansión.
     *
     * @param idMechanic El nuevo identificador del mecánico asignado.
     */
    @SuppressWarnings("unused")
    public void setIdMechanic(String idMechanic) {
        this.idMechanic = idMechanic;
    }

    /**
     * Obtiene el estado actual de la reparación.
     * Este método está actualmente no utilizado pero se mantiene para futura expansión.
     *
     * @return El estado de la reparación.
     */
    @SuppressWarnings("unused")
    public String getState() {
        return state;
    }

    /**
     * Establece un nuevo estado para la reparación.
     * Este método está actualmente no utilizado pero se mantiene para futura expansión.
     *
     * @param state El nuevo estado de la reparación.
     */
    @SuppressWarnings("unused")
    public void setState(String state) {
        this.state = state;
    }

    /**
     * Método toString para representar la información de la reparación en forma de cadena de texto.
     * Proporciona una representación clara de los detalles de la reparación para propósitos de depuración y registro.
     *
     * @return Una cadena que representa la ficha de reparación.
     */
    @Override
    public String toString() {
        return "Repair{" +
                "plate='" + plate + '\'' +
                ", idMechanic='" + idMechanic + '\'' +
                ", state='" + state + '\'' +
                '}';
    }
}
