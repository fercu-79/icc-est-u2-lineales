package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;


public class StackEjercicio5 {

    // Logica de procesamiento
    // Implementa un metodo que convierta entero no negativo a binario
    public static class ConvertidorBinario{

        // Pila LIFO
        private final Deque<Integer> pila = new ArrayDeque<>();

        // Conversión
        public String convertirABinario(int numero) {
            // Limpia la pila antes de cada conversion
            pila.clear();

            if(numero < 0 ) {
                return "Número inválido (debe ser no negativo)";
            }

            if(numero == 0) {
                return "0";
            }

            int actual = numero;
            while (actual > 0) {
                int residuo = actual % 2;
                pila.push(residuo);
                actual = actual / 2;
            }
            String binario = "";
            while (!pila.isEmpty()) {
                binario = binario + pila.pop();
            }

            return  binario;
        }
        
        // Tamaño actual de la pila
        public int size() {
            return pila.size();
        }

    }

    // Instrucciones para imprimir resultados
    public void run(){
        
        System.out.println("--- 3.05 -> Conversión decimal a binario");

        // Caso 1
        ConvertidorBinario conv1 = new ConvertidorBinario();
        int n1 = 13;
        String b1 = conv1.convertirABinario(n1);

        System.out.println("Caso 1 :\t" + n1 + " ->\t" + b1
            + " | Tamaño final :\t" + conv1.size());

        // Caso 2
        ConvertidorBinario conv2 = new ConvertidorBinario();
        int n2 = 8;
        String b2 = conv2.convertirABinario(n2);

        System.out.println("Caso 2 :\t" + n2 + " ->\t" + b2
            + " | Tamaño final :\t" + conv2.size());

        // Caso 3 
        ConvertidorBinario conv3 = new ConvertidorBinario();
        int n3 = 0;
        String b3 = conv3.convertirABinario(n3);

        System.out.println("Caso 3 :\t" + n3 + " ->\t" + b3
            + " | Tamaño final :\t" + conv3.size());
        
        // Caso 4 (extra)
        ConvertidorBinario conv4 = new ConvertidorBinario();
        int n4 = 25;
        String b4 = conv4.convertirABinario(n4);

        System.out.println("Caso 4 :\t" + n4 + " ->\t" + b4
            + " | Tamaño final :\t" + conv4.size());
        
    }
    
}
