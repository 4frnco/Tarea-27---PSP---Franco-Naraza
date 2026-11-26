import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class cliente {

    private static final String HOST = "localhost";
    private static final int PUERTO = 6666;
    private static final int TAM_BUFFER = 1024;
    private static final int TIEMPO_ESPERA = 2000;
    private static final int MAX_REINTENTOS = 3;

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // pedimos las palabras al usuario
        System.out.print("introduce varias palabras separadas por espacios: ");
        String palabras = teclado.nextLine().trim();

        // comprobamos que la entrada no este vacia
        if (palabras.isEmpty()) {
            System.out.println("debes introducir alguna palabra");
            teclado.close();
            return;
        }

        byte[] datos = palabras.getBytes(StandardCharsets.UTF_8);

        // comprobamos que el mensaje cabe en el buffer del servidor
        if (datos.length > TAM_BUFFER) {
            System.out.println("el mensaje es demasiado largo");
            teclado.close();
            return;
        }

        try (DatagramSocket socket = new DatagramSocket()) {

            InetAddress servidor = InetAddress.getByName(HOST);

            // establecemos un tiempo de espera de dos segundos
            socket.setSoTimeout(TIEMPO_ESPERA);

            DatagramPacket envio = new DatagramPacket(
                    datos, datos.length, servidor, PUERTO);

            boolean respondido = false;

            // realizamos el envio inicial y hasta tres reintentos
            for (int intento = 0; intento <= MAX_REINTENTOS; intento++) {

                if (intento == 0) {
                    System.out.println("enviando palabras: " + palabras);
                } else {
                    System.out.println("reintento " + intento
                            + " de " + MAX_REINTENTOS);
                }

                socket.send(envio);

                byte[] buffer = new byte[TAM_BUFFER * 2];

                DatagramPacket recibido = new DatagramPacket(
                        buffer, buffer.length);

                try {

                    // esperamos la respuesta del servidor
                    socket.receive(recibido);

                    String respuesta = new String(
                            recibido.getData(), 0,
                            recibido.getLength(), StandardCharsets.UTF_8);

                    System.out.println("respuesta del servidor: " + respuesta);

                    respondido = true;
                    break;

                } catch (SocketTimeoutException e) {
                    System.out.println("no se ha recibido respuesta en 2 segundos");
                }
            }

            // comprobamos si se han agotado los reintentos
            if (!respondido) {
                System.out.println("Servidor no disponible");
            }

        } catch (IOException e) {
            System.out.println("error en el cliente: " + e.getMessage());
        }

        teclado.close();
    }
}