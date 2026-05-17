import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Ingrese la moneda USD o EUR");
            String monedaOrigen = scanner.nextLine().toUpperCase();

            System.out.print("Ingrese la moneda de destino USD o EUR");
            String monedaDestino = scanner.nextLine().toUpperCase();

            System.out.print("Ingrese la cantidad a convertir: ");
            String cantidadTexto = scanner.nextLine();

            double cantidad;
            try {
                cantidad = Double.parseDouble(cantidadTexto);
            } catch (NumberFormatException e) {
                System.out.println("Error: La cantidad ingresada no es un número válido");
                return;
            }

            double resultado = convertir(monedaOrigen, monedaDestino, cantidad);

            System.out.println(
                    String.format("%.2f %s equivalen a %.2f %s",
                            cantidad, monedaOrigen, resultado, monedaDestino)
            );

        } catch (MonedaNoSoportadaException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }

    public static double convertir(String monedaOrigen,
                                   String monedaDestino,
                                   double cantidad)
            throws MonedaNoSoportadaException {

        if (!esMonedaSoportada(monedaOrigen)) {
            throw new MonedaNoSoportadaException(
                    "La moneda de origen '" + monedaOrigen + "' no está soportada."
            );
        }

        if (!esMonedaSoportada(monedaDestino)) {
            throw new MonedaNoSoportadaException(
                    "La moneda de destino '" + monedaDestino + "' no está soportada."
            );
        }

        if (monedaOrigen.equals(monedaDestino)) {
            return cantidad;
        }

        if (monedaOrigen.equals("USD") && monedaDestino.equals("EUR")) {
            return cantidad * 0.92;
        }

        if (monedaOrigen.equals("EUR") && monedaDestino.equals("USD")) {
            return cantidad * 1.09;
        }

        throw new MonedaNoSoportadaException(
                "No se puede realizar la conversión solicitada."
        );
    }

    public static boolean esMonedaSoportada(String moneda) {
        return moneda.equals("USD") || moneda.equals("EUR");
    }
}


class MonedaNoSoportadaException extends Exception {

    public MonedaNoSoportadaException(String mensaje) {
        super(mensaje);
    }
}