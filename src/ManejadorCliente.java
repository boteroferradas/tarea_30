import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Random;

public class ManejadorCliente implements Runnable {
    private final Socket socket;
    private final RecordGlobal recordGlobal;

    public ManejadorCliente(Socket socket, RecordGlobal recordGlobal) {
        this.socket = socket;
        this.recordGlobal = recordGlobal;
    }

    @Override
    public void run() {
        Random random = new Random();
        int randomNum = random.nextInt(1, 101);
        int intentos = 0;
        String nombreJugador = null;

        try (socket;
             BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
             PrintWriter salida = new PrintWriter(socket.getOutputStream(), true, StandardCharsets.UTF_8)
        ) {
            while (true) {
                String texto = entrada.readLine();
                if (texto == null) {
                    break;
                }

                texto = texto.trim();

                if (texto.equalsIgnoreCase("adios")) {
                    salida.println("OK Hasta luego");
                    break;
                }

                if (nombreJugador == null) {
                    if (texto.toUpperCase().startsWith("HOLA ") && texto.length() > 5) {
                        nombreJugador = texto.substring(5).trim();
                        if (nombreJugador.isEmpty()) {
                            nombreJugador = null;
                            salida.println("ERR Identifícate con HOLA");
                        } else {
                            salida.println("OK Hola, " + nombreJugador);
                        }
                    } else {
                        salida.println("ERR Identifícate con HOLA");
                    }
                    continue;
                }

                if (texto.equalsIgnoreCase("RECORD")) {
                    salida.println(recordGlobal.obtenerMensajeRecord());

                } else if (esNumero(texto)) {
                    int numero = Integer.parseInt(texto);
                    intentos++;

                    if (numero > randomNum) {
                        salida.println("MAYOR en " + intentos);
                    } else if (numero < randomNum) {
                        salida.println("MENOR en " + intentos);
                    } else {
                        salida.println("ACIERTO en " + intentos);
                        recordGlobal.comprobarYActualizar(intentos, nombreJugador);
                        randomNum = random.nextInt(1, 101);
                        intentos = 0;
                    }
                } else {
                    salida.println("ERR Comando no válido");
                }
            }
        } catch (IOException ignored) {
        }
    }

    private boolean esNumero(String str) {
        if (str == null || str.isBlank()) {
            return false;
        }
        try {
            Integer.parseInt(str.trim());
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}