import java.io.IOException;
import java.net.DatagramSocket;

public class cliente {

    private static final String HOST = "localhost";
    private static final int PUERTO = 6666;

    public static void main(String[] args) {

        // creamos el socket del cliente
        try (DatagramSocket socket = new DatagramSocket()) {

            System.out.println("cliente UDP iniciado");
            System.out.println("direccion del servidor: " + HOST);
            System.out.println("puerto del servidor: " + PUERTO);

        } catch (IOException e) {
            System.out.println("error en el cliente: " + e.getMessage());
        }
    }
}