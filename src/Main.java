import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Map<String, Integer> frecuencia = new HashMap<>();
        Scanner Teclado = new Scanner(System.in);

        System.out.println("Introduce un texto: ");
        String texto = Teclado.nextLine();

        String[] palabras = texto.toLowerCase().split("\\s+");

        for (String palabra : palabras) {
            if (frecuencia.containsKey(palabra)) {
                frecuencia.put(palabra, frecuencia.get(palabra) + 1);
            }else  {
                frecuencia.put(palabra, 1);
            }
        }
        System.out.println("Frecuencia de palabras: ");
        for (Map.Entry<String, Integer> entry : frecuencia.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
        Teclado.close();
    }
}