package gimnasio;

/**
 * Envía avisos a los socios (por correo, por SMS, por la app...).
 *
 * En las pruebas no queremos mandar avisos de verdad: usaremos un doble.
 */
public interface Notificador {

    void avisar(Socio socio, String mensaje);
}
