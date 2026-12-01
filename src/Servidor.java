import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    private static final int PUERTO = 6666;

    public static void main(String[] args) {
        RecordGlobal recordGlobal = new RecordGlobal();
        System.out.println("Servidor escuchando en el puerto " + PUERTO + "...");

        try (ServerSocket servidor = new ServerSocket(PUERTO)) {
            while (true) {
                Socket cliente = servidor.accept();
                new Thread(new ManejadorCliente(cliente, recordGlobal)).start();
            }
        } catch (IOException e) {
            System.out.println("Servidor detenido.");
        }
    }
}