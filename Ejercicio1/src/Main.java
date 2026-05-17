import java.util.*;

/*
1. Solicitar al usuario que ingrese un número entero (usa Scanner).
2. Dividir 100 entre ese número capturando ArithmeticException (división por cero).
3. Si el usuario ingresa un texto en vez de número, capturar NumberFormatException.
4. Usar finally para mostrar el mensaje: 'Programa finalizado correctamente'.
5. Utilizar múltiples bloques catch en el mismo try.
💡 Salida esperada: si se ingresa 0 → 'No se puede dividir por cero'. Si se ingresa 'abc' → 'Debe
ingresar un número válido'. Si se ingresa 4 → 'Resultado: 25.0'
* */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Ingrese un numero entero");
            String entrada = sc.nextLine();
            int num = Integer.parseInt(entrada);
            double division=100.0/num;
            System.out.println("Resultado: "+ division);
        } catch (ArithmeticException e) {
            System.out.println("No se puede dividir entre 0");
        }catch (NumberFormatException e){
            System.out.println("Debe ingresar un numero valido");
        }finally {
            System.out.printf("Programa finalizado correctamente");
            sc.close();
        }
    }

}