package taller;

/**
 * Clase que representa a un cliente.
 */
public class CornejoFloresBillyJoshuaClient {
    private final String id; // Identificador del cliente
    private final String name; // Nombre del cliente
    private final String surname; // Apellido del cliente

    /**
     * Constructor de la clase Client.
     * @param id Identificador del cliente.
     * @param name Nombre del cliente.
     * @param surname Apellido del cliente.
     */
    public CornejoFloresBillyJoshuaClient(String id, String name, String surname) {
        this.id = id;
        this.name = name;
        this.surname = surname;
    }

    /**
     * Método toString para representar la información del cliente en forma de cadena de texto.
     * @return Una cadena que representa al cliente.
     */
    @Override
    public String toString() {
        return "Client{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                '}';
    }
}
