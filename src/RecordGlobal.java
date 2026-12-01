public class RecordGlobal {
    private int mejorIntentos = Integer.MAX_VALUE;
    private String mejorJugador = null;

    public synchronized void comprobarYActualizar(int intentos, String jugador) {
        if (intentos < mejorIntentos) {
            mejorIntentos = intentos;
            mejorJugador = jugador;
        }
    }

    public synchronized String obtenerMensajeRecord() {
        if (mejorJugador == null) {
            return "OK Todavía no hay récord";
        }
        return "OK Récord: " + mejorIntentos + " intentos (" + mejorJugador + ")";
    }
}