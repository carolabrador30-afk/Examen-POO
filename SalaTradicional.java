public class SalaTradicional extends Reserva{

    private int duracionMinutos;

    public SalaTradicional(String codigo, String nombrePelicula, double costoBase, int duracionMinutos) {
        super(codigo, nombrePelicula, costoBase, duracionMinutos);
        this.duracionMinutos = duracionMinutos;
    }

    @Override
    public double calcularCostoTotal() {
        double costoTotal = super.calcularCostoTotal();
        if (duracionMinutos > 120) {
            costoTotal += duracionMinutos;
        }
        return costoTotal;
    }

    @Override
    public String obtenerDetalles() {
        String detallesBase = super.obtenerDetalles();
        return detallesBase + " - Costo duracionMinutos: $" + duracionMinutos;
    }
}