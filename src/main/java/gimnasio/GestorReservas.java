package gimnasio;

/**
 * Gestiona las reservas de una clase dirigida y avisa al socio del resultado.
 */
public class GestorReservas {

    private final ClaseDirigida clase;
    private final Notificador notificador;

    public GestorReservas(ClaseDirigida clase, Notificador notificador) {
        this.clase = clase;
        this.notificador = notificador;
    }

    /**
     * Intenta reservar una plaza. Si lo consigue, avisa al socio.
     *
     * @return true si la reserva se ha hecho
     */
    public boolean reservar(Socio socio) {
        boolean reservada = clase.inscribir(socio);
        if (reservada) {
            notificador.avisar(socio, "Plaza confirmada en " + clase.getNombre());
        }
        return reservada;
    }
}
