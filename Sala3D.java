public class Sala3D extends Reserva {
    
    private double valorLentes3D;
    
    public Sala3D(String codigo, String nombrePelicula, double costoBase, int duracionMinutos, double valorLentes3D) {
        super(codigo, nombrePelicula, costoBase, duracionMinutos);
        this.valorLentes3D = valorLentes3D;
    
    }

    @Override
    public double calcularCostoTotal() {
        double costoTotal = super.calcularCostoTotal();
        costoTotal += valorLentes3D;
        return costoTotal;
    }

    @Override
    public String obtenerDetalles() {
        String detallesBase = super.obtenerDetalles();
        return detallesBase + " - Costo Lentes 3D: $" + valorLentes3D;
    }
}

