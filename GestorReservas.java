import java.util.ArrayList;

public class GestorReservas {
    public ArrayList<Reserva> getLista() {
        return lista;
}
    
    private ArrayList<Reserva> lista;
    public GestorReservas () {
        lista = new ArrayList<>();
    }
    public void agregarReserva(Reserva reserva) {
        lista.add(reserva);

    }
    public void mostrarReservas() {
        for (Reserva reserva : lista) {
            System.out.println(reserva.obtenerDetalles() + " - Costo Total: $" + reserva.calcularCostoTotal());
        }
    }
    public double calcularCostoTotalTodasReservas() {
        double costoTotal = 0;
        for (Reserva reserva : lista) {
            costoTotal += reserva.calcularCostoTotal();
        }
        return costoTotal;
    }
}
    

