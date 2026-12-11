package gimnasio;

import java.util.ArrayList;
import java.util.List;

public class ClaseDirigida {

    private final String nombre;
    private final int aforo;
    private final List<Socio> inscritos = new ArrayList<>();

    public ClaseDirigida(String nombre, int aforo) {

        if(nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("La clase necesita un nombre");
        }
        if(aforo<=0){
            throw new IllegalArgumentException("El aforo debe ser mayor que cero");
        }

        this.nombre = nombre;
        this.aforo = aforo;
    }

    public String getNombre() {
        return nombre;
    }

    public int plazasLibres() {
        return aforo - inscritos.size();
    }

    public boolean estaLlena() {
        return inscritos.size() >= aforo;
    }

    public boolean estaInscrito(Socio socio) {
        return inscritos.contains(socio);
    }

    /**
     * Inscribe a un socio si queda sitio, no está ya inscrito y tiene la cuota al día.
     */
    public boolean inscribir(Socio socio) {
        if (estaLlena() || estaInscrito(socio) || !socio.tieneCuotaAlDia()) {
            return false;
        }
        inscritos.add(socio);
        return true;
    }

    public boolean cancelar(Socio socio) {
        return inscritos.remove(socio);
    }

    public String resumen() {
        return "Clase " + nombre + " con aforo " + aforo;
    }
}
