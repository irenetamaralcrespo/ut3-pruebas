package gimnasio;

public class Socio {

    private final String numero;
    private final String nombre;
    private boolean cuotaAlDia;

    public Socio(String numero, String nombre, boolean cuotaAlDia) {
        if (numero == null || numero.isBlank()){
            throw new IllegalArgumentException("El socio necesita un número");
        }

        this.numero = numero;
        this.nombre = nombre;
        this.cuotaAlDia = cuotaAlDia;
    }

    public String getNumero() {
        return numero;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean tieneCuotaAlDia() {
        return cuotaAlDia;
    }

    public void pagarCuota() {
        this.cuotaAlDia = true;
    }

    public String describir(){
        return nombre + " (" + (cuotaAlDia? "al día" : "pendiente") + ")";
    }
}
