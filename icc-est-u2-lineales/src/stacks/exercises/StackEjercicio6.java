package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;


public class StackEjercicio6 {

    // Logica de procesamiento
    // Implementa un metodo que reciba una pila de enteros
    public static class CopiadorPila{

        // Crear un copia independiente con el mismo orden LIFO
        public Deque<Integer> copiarPila(Deque<Integer> original) {
            Deque<Integer> copia = new ArrayDeque<>();
            if(original == null) {
                return copia;
            }

            Deque<Integer> auxiliar = new ArrayDeque<>();

            // Invierte temporalmene los elementos de la pila original hacia la auxiliar
            while(!original.isEmpty()) {
                auxiliar.push(original.pop());
            }

            //Restaura la pila original y construye la copia en el mismo orden LIFO
            while(!auxiliar.isEmpty()) {
                int elemento = auxiliar.pop();
                original.push(elemento);
                copia.push(elemento);
            }
            return copia; 

        }


    }

    // Instrucciones para imprimir resultados
    public void run(){
        
        System.out.println("--- 3.06 -> Copia Independiente de una Pila");
        CopiadorPila copiador = new CopiadorPila();

        // Caso 1
        Deque<Integer> orig1 = new ArrayDeque<>();
        orig1.push(3);
        orig1.push(2);
        orig1.push(1);
        Deque<Integer> copia1 = copiador.copiarPila(orig1);

        System.out.println("Caso 1 :\tOriginal = " + orig1
            + " | Copia = " + copia1
            + " | Tamaño final :\t" + orig1.size());

        // Caso 2
        Deque<Integer> orig2 = new ArrayDeque<>();
        Deque<Integer> copia2 = copiador.copiarPila(orig2);

        System.out.println("Caso 2 :\tOriginal = " + orig2
            + " | Copia = " + copia2
            + " | Tamaño final :\t" + orig2.size());

        // Caso 3 
        Deque<Integer> orig3 = new ArrayDeque<>();
        orig3.push(5);
        orig3.push(5);
        Deque<Integer> copia3 = copiador.copiarPila(orig3);

        System.out.println("Caso 3 :\tOriginal = " + orig3
            + " | Copia = " + copia3
            + " | Tamaño final :\t" + orig3.size());
        
        // Caso 4 (extra)
        Deque<Integer> orig4 = new ArrayDeque<>();
        orig4.push(10);
        orig4.push(20);
        orig4.push(30);
        Deque<Integer> copia4 = copiador.copiarPila(orig4);
        if(!copia4.isEmpty()) {
            copia4.pop();
        }

        System.out.println("Caso 4 :\tOriginal = " + orig4
            + " | Copia = " + copia4
            + " | Tamaño final :\t" + orig4.size());
    }
}
