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

            while (true) {

                DatagramPacket recibido = new DatagramPacket(
                        buffer, buffer.length);

                socket.receive(recibido);

                String mensaje = new String(
                        recibido.getData(), 0,
                        recibido.getLength(), StandardCharsets.UTF_8);

                System.out.println("palabras recibidas: " + mensaje);

                // buscamos la palabra mas larga
                String resultado = buscarPalabraMasLarga(mensaje);

                System.out.println("palabra mas larga: " + resultado);
                System.out.println("longitud: " + resultado.length());
            }

        } catch (IOException e) {
            System.out.println("error en el servidor: " + e.getMessage());
        }
    }

    private static String buscarPalabraMasLarga(String mensaje) {

        // separamos las palabras por espacios
        String[] palabras = mensaje.trim().split("\\s+");

        String masLarga = "";

        // comparamos la longitud de cada palabra
        for (String palabra : palabras) {

            if (palabra.length() > masLarga.length()) {
                masLarga = palabra;
            }
        }

        return masLarga;
    }
}