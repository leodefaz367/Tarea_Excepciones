public class Main {
    public static void main() {
        System.out.println("====== CONVERSIÓN IMPLÍCITA ======");

        byte valorByte = 10;
        short valorShort = valorByte;
        int valorInt = valorShort;
        long valorLong = valorInt;
        float valorFloat = valorLong;
        double valorDouble = valorFloat;

        System.out.println("byte: " + valorByte);
        System.out.println("short: " + valorShort);
        System.out.println("int: " + valorInt);
        System.out.println("long: " + valorLong);
        System.out.println("float: " + valorFloat);
        System.out.println("double: " + valorDouble);

        System.out.println("===== CASTING EXPLÍCITO =====");

        double numero = 45.89;

        float numeroFloat = (float) numero;
        int numeroInt = (int) numero;
        short numeroShort = (short) numero;
        byte numeroByte = (byte) numero;

        System.out.println("double original : " + numero);
        System.out.println("float: " + numeroFloat);
        System.out.println("int: " + numeroInt);
        System.out.println("short: " + numeroShort);
        System.out.println("byte: " + numeroByte);

        System.out.println("===== CONVERSIÓN CON STRINGS =====");

        String textoEntero = "2024";
        String textoDouble = "98.6";
        String textoBoolean = "false";

        int anio = Integer.parseInt(textoEntero);
        double temperatura = Double.parseDouble(textoDouble);
        boolean activo = Boolean.parseBoolean(textoBoolean);

        System.out.println("int     : " + anio);
        System.out.println("double  : " + temperatura);
        System.out.println("boolean : " + activo);


        String str1 = String.valueOf(anio);
        String str2 = Double.toString(temperatura);
        String str3 = activo + "";

        System.out.println("Conversión de vuelta a String:");
        System.out.println("String.valueOf() : " + str1);
        System.out.println("Double.toString(): " + str2);
        System.out.println("Concatenación    : " + str3);

        System.out.println("===== CASTING =====");

        Perro miPerro = new Perro();

        Animal animal = miPerro;

        if (animal instanceof Perro) {
            Perro perroRecuperado = (Perro) animal; 
            perroRecuperado.ladrar();
        } else {
            System.out.println("El objeto no es un Perro.");
        }
    }
}