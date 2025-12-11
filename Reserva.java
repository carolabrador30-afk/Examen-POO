import java.util.ArrayList;

public class Reserva {

    public String obtenerDetalles(String Código, String Película, double costoBaseBase) {
        return "Código: " + codigo + " - Película: " + nombrePelicula + " - Costo Base: $" + costoBase;
    }
    protected String codigo;
    protected String nombrePelicula;
    protected double costoBase;
    protected int duracionMinutos;   

    public Reserva(String codigo, String nombrePelicula, double costoBase, int duracionMinutos) {
        this.codigo = codigo;
        this.nombrePelicula = nombrePelicula;
        this.costoBase = costoBase;
        this.duracionMinutos = duracionMinutos;

    }

    public double calcularCostoTotal() {
        return costoBase;
        
    }
    public String getCodigo() {
        return codigo;
    }

    public String getNombrePelicula() {
        return nombrePelicula;
    }

    public void setNombrePelicula(String nombrePelicula) {
        this.nombrePelicula = nombrePelicula;
    }

    public double getCostoBase() {
        return costoBase;
    }

    public void setCostoBase(double costoBase) {
        this.costoBase = costoBase;
    }

    public String obtenerDetalles() {
    return costoBase + " - " + codigo + " - $" + nombrePelicula + " - $" + costoBase;
    }

}
