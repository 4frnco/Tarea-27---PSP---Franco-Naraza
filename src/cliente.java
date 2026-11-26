import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class cliente {

    private static final String HOST = "localhost";
    private static final int PUERTO = 6666;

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

            // obtenemos la direccion del servidor
            InetAddress servidor = InetAddress.getByName(HOST);

            // convertimos las palabras a bytes
            byte[] datos = palabras.getBytes(StandardCharsets.UTF_8);

            // creamos y enviamos el datagrama
            DatagramPacket envio = new DatagramPacket(
                    datos, datos.length, servidor, PUERTO);

            socket.send(envio);

            System.out.println("palabras enviadas: " + palabras);

        } catch (IOException e) {
            System.out.println("error en el cliente: " + e.getMessage());
        }

        teclado.close();
    }
}