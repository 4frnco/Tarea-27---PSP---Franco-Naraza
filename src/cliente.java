import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class cliente {

    private static final String HOST = "localhost";
    private static final int PUERTO = 6666;
    private static final int TAM_BUFFER = 1024;

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // pedimos las palabras al usuario
        System.out.print("introduce varias palabras separadas por espacios: ");
        String palabras = teclado.nextLine().trim();

        if (palabras.isEmpty()) {
            System.out.println("debes introducir alguna palabra");
            teclado.close();
            return;
        }

        try (DatagramSocket socket = new DatagramSocket()) {

            InetAddress servidor = InetAddress.getByName(HOST);

            byte[] datos = palabras.getBytes(StandardCharsets.UTF_8);

            DatagramPacket envio = new DatagramPacket(
                    datos, datos.length, servidor, PUERTO);

            socket.send(envio);

            System.out.println("palabras enviadas: " + palabras);

            // preparamos el datagrama para recibir la respuesta
            byte[] buffer = new byte[TAM_BUFFER];

            DatagramPacket recibido = new DatagramPacket(
                    buffer, buffer.length);

            socket.receive(recibido);

            // convertimos la respuesta a texto
            String respuesta = new String(
                    recibido.getData(), 0,
                    recibido.getLength(), StandardCharsets.UTF_8);

            System.out.println("respuesta del servidor: " + respuesta);

        } catch (IOException e) {
            System.out.println("error en el cliente: " + e.getMessage());
        }

        teclado.close();
    }
}