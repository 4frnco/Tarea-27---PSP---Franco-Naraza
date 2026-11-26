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

                // convertimos los datos recibidos a texto
                String mensaje = new String(
                        recibido.getData(), 0,
                        recibido.getLength(), StandardCharsets.UTF_8);

                System.out.println("\ncliente: " + recibido.getAddress()
                        + ":" + recibido.getPort());

                System.out.println("palabras recibidas: " + mensaje);

                String respuesta;

                // comprobamos que el mensaje contiene palabras
                if (mensaje.trim().isEmpty()) {

                    respuesta = "no se han recibido palabras";

                } else {

                    String resultado = buscarPalabraMasLarga(mensaje);

                    respuesta = "palabra mas larga: " + resultado
                            + " | longitud: " + resultado.length();
                }

                byte[] datos = respuesta.getBytes(StandardCharsets.UTF_8);

                // enviamos la respuesta a la direccion y puerto del remitente
                DatagramPacket envio = new DatagramPacket(
                        datos, datos.length,
                        recibido.getAddress(), recibido.getPort());

                socket.send(envio);

                System.out.println("respuesta enviada: " + respuesta);
            }

        } catch (IOException e) {
            System.out.println("error en el servidor: " + e.getMessage());
        }
    }

    private static String buscarPalabraMasLarga(String mensaje) {

        // separamos las palabras por espacios
        String[] palabras = mensaje.trim().split("\\s+");

        String masLarga = "";

        // comparamos las longitudes de las palabras
        for (String palabra : palabras) {

            if (palabra.length() > masLarga.length()) {
                masLarga = palabra;
            }
        }

        return masLarga;
    }
}