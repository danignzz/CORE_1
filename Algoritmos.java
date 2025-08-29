
public class Algoritmos {
    public static boolean esPar(int numero) {
        return numero % 2 == 0;
    }

    public static boolean esPrimo(int numero) {
        if (numero <= 1)
            return false;
        if (numero == 2)
            return true;
        if (numero % 2 == 0)
            return false;

        int limite = (int) Math.sqrt(numero);
        for (int i = 3; i <= limite; i += 2) {
            if (numero % i == 0)
                return false;
        }
        return true;
    }

    public static String stringEnReversa(String s) {
        if (s == null)
            return null;
        StringBuilder sb = new StringBuilder();
        for (int i = s.length() - 1; i >= 0; i--) {
            sb.append(s.charAt(i));
        }
        return sb.toString();
    }

    public static boolean esPalindromo(String s) {
        if (s == null)
            return false;
        return s.equals(stringEnReversa(s));
    }

    public static void secuenciaFizzBuzz(int numeroF) {
        for (int i = 1; i <= numeroF; i++) {
            if (i % 3 == 0) {
                System.out.println("Fizz");
            } else if (i % 3 == 0) {
                System.out.print("Fizz");
            }

            else if (i % 5 == 0) {
                System.out.print("Buzz");
            } else {
                System.out.print(i);
            }
        }
    }

}
