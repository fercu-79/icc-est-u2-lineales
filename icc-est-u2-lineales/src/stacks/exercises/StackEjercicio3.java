package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;


public class StackEjercicio3 {
    
    // Logica de procesamiento
    // Implementa un metodo para esta logica
    public static class ExtractorElementos{
        
        // Retira hasta k elementos de la pila y los devuelve en orden de extraccioón
        public int[] extraerUltimos(Deque<Integer> pila, int k) {
            if(pila == null || k <= 0 || pila.isEmpty()){
                return new int[0];
            }

            // Si k supera el tamaño de la pila, retirar los disponibles
            int cantidadExtraer = Math.min(k, pila.size());
            int[] extraidos = new int[cantidadExtraer];

            for(int i = 0; i < cantidadExtraer; i++){
                extraidos[i] = pila.pop();
            }
            return extraidos;
        }
    }

    // Instrucciones para imprimir resultados
    public void run(){
        System.out.println("--- 3.03 -> Extracción de los últimos k elementos");
        ExtractorElementos extractor = new ExtractorElementos();
        
        // Caso 1
        Deque<Integer> pila1 = new ArrayDeque<>();
        pila1.push(1);
        pila1.push(2);
        pila1.push(3);

        int k1 = 2;
        int[] res1 = extractor.extraerUltimos(pila1, k1);

        System.out.println("Caso 1 :\tRetorno = " + Arrays.toString(res1)
            + " | Tamaño final :\t" + pila1.size());
        
        // Caso 2
        Deque<Integer> pila2 = new ArrayDeque<>();
        pila2.push(1);

        int k2 = 5;
        int[] res2 = extractor.extraerUltimos(pila2, k2);

        System.out.println("Caso 2 :\tRetorno = " + Arrays.toString(res2)
            + " | Tamaño final :\t" + pila2.size());

        // Caso 3
        Deque<Integer> pila3 = new ArrayDeque<>();
        pila3.push(1);

        int k3 = 0;
        int[] res3 = extractor.extraerUltimos(pila3, k3);

        System.out.println("Caso 3 :\tRetorno = " + Arrays.toString(res3)
            + " | Tamaño final :\t" + pila3.size());
        
        // Caso 4 (extra)
        Deque<Integer> pila4 = new ArrayDeque<>();
        pila4.push(10);
        pila4.push(20);
        pila4.push(30);
        pila4.push(40);

        int k4 = 3;
        int[] res4 = extractor.extraerUltimos(pila4, k4);

        System.out.println("Caso 4 (extra) :\tRetorno = " + Arrays.toString(res4)
            + " | Tamaño final :\t" + pila4.size());

        
    }
}
