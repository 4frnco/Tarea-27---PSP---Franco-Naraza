import java.io.IOException;
import java.net.DatagramSocket;

public class servidor {

    private static final int PUERTO = 6666;

    public static void main(String[] args) {

        // creamos el socket del servidor
        try (DatagramSocket socket = new DatagramSocket(PUERTO)) {

            System.out.println("servidor UDP iniciado");
            System.out.println("puerto del servidor: " + PUERTO);

        } catch (IOException e) {
            System.out.println("error en el servidor: " + e.getMessage());
        }
    }
}