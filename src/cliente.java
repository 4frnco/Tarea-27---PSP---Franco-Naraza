import java.io.IOException;
import java.net.DatagramSocket;
import java.util.Scanner;

public class cliente {

    private static final String HOST = "localhost";
    private static final int PUERTO = 6666;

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

        try (DatagramSocket socket = new DatagramSocket()) {

            System.out.println("cliente UDP iniciado");
            System.out.println("direccion del servidor: " + HOST);
            System.out.println("puerto del servidor: " + PUERTO);
            System.out.println("palabras introducidas: " + palabras);

        } catch (IOException e) {
            System.out.println("error en el cliente: " + e.getMessage());
        }

        teclado.close();
    }
}