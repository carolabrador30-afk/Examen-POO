import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GestorReservas gestor = new GestorReservas();

        System.out.print("Ingrese el número de reservas a crear: ");
        int numeroReservas = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < numeroReservas; i++) {
            System.out.println("Reserva " + (i + 1) + ":");
            System.out.print("Ingrese el código de la reserva: ");
            String codigo = scanner.nextLine();

            System.out.print("Ingrese el nombre de la película: ");
            String nombrePelicula = scanner.nextLine();

            System.out.print("Ingrese el costo base de la reserva: ");
            double costoBase = scanner.nextDouble();

            System.out.print("Ingrese la duración en minutos de la película: ");
            int duracionMinutos = scanner.nextInt();
            scanner.nextLine();

            Reserva reserva = new Reserva(codigo, nombrePelicula, costoBase, duracionMinutos);
            gestor.agregarReserva(reserva);
        }

        System.out.println("\nDetalles de las reservas:");
        gestor.mostrarReservas();

        double costoTotalTodasReservas = gestor.calcularCostoTotalTodasReservas();
        System.out.println("\nCosto total de todas las reservas: $" + costoTotalTodasReservas);

        scanner.close();
    }
}
