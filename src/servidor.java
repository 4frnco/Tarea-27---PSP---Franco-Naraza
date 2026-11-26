import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.charset.StandardCharsets;

public class servidor {

    private static final int PUERTO = 6666;
    private static final int TAM_BUFFER = 1024;

    public static void main(String[] args) {

        try (DatagramSocket socket = new DatagramSocket(PUERTO)) {

            System.out.println("servidor UDP escuchando en el puerto " + PUERTO);

            byte[] buffer = new byte[TAM_BUFFER];

            // esperamos los mensajes de los clientes
            while (true) {

                DatagramPacket recibido = new DatagramPacket(
                        buffer, buffer.length);

                socket.receive(recibido);

                // convertimos los bytes recibidos a texto
                String mensaje = new String(
                        recibido.getData(), 0,
                        recibido.getLength(), StandardCharsets.UTF_8);

                System.out.println("palabras recibidas: " + mensaje);
            }

        } catch (IOException e) {
            System.out.println("error en el servidor: " + e.getMessage());
        }
    }
}