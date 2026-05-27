package taller;

/**
 * Clase que representa un mecánico en un taller.
 */
public class CornejoFloresBillyJoshuaMechanic {
    private final String id; // Código de empleado del mecánico
    private final String name; // Nombre del mecánico
    private final String surname; // Apellidos del mecánico
    private final String state; // Estado del mecánico: libre, ocupado

    /**
     * Constructor de la clase Mechanic.
     *
     * @param id      Código de empleado del mecánico.
     * @param name    Nombre del mecánico.
     * @param surname Apellidos del mecánico.
     */
    public CornejoFloresBillyJoshuaMechanic(String id, String name, String surname) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.state = "libre"; // Inicializamos el estado como "libre"
    }

    /**
     * Método toString para representar la información del mecánico en forma de cadena de texto.
     *
     * @return Una cadena que representa al mecánico.
     */
    @Override
    public String toString() {
        return "Mechanic{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", state='" + state + '\'' +
                '}';
    }
}
