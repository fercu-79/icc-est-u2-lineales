package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.NoSuchElementException;

import stacks.exercises.StackEjercicio7.EliminadorValor;

public class StackEjercicio9 {


    // Logica de procesamiento
    // Implementa un metodo para esta logica
    public static class PilaConMinimo {
        private final Deque<Integer> datos = new ArrayDeque<>();
        private final Deque<Integer> mininos = new ArrayDeque<>();

        // Inserta un entero y actualiza la pila de mínimos
        public void push(int valor) {
            datos.push(valor);
            if(mininos.isEmpty() || valor <= mininos.peek()) {
                mininos.push(valor);
            }
        }

        // Retira y retorna el tope
        public int pop() {
            if(datos.isEmpty()) {
                // Forma estándar de rechazar consultas y extracciones vacías
                throw new NoSuchElementException("La pila está vacía");
            }
            int retirado = datos.pop();
            if(!mininos.isEmpty() && retirado == mininos.peek()) {
                mininos.pop();
            }
            return retirado;
        }

        // Consulta el tope sin retirarlo
        public int peek() {
            if(datos.isEmpty()) {
                throw new NoSuchElementException("La pila está vacía");
            }
            return datos.peek();
        }

        // Consulta el minimo actual
        public int min() {
            if(mininos.isEmpty()) {
                throw new NoSuchElementException("La pila está vacía");
            }
            return  mininos.peek();
        }

        // Indica si la pila no tiene elementos
        public boolean isEmpty() {
            return datos.isEmpty();
        }

        // Retorna la cantidad actual de elementos
        public int size() {
            return datos.size();
        }
    }

   // Instrucciones para imprimir resultados
    public void run(){
        System.out.println("--- 3.09 -> Pila con consulta del mínimo");
        EliminadorValor eliminidor = new EliminadorValor();

        // Caso 1
        PilaConMinimo pila1 = new PilaConMinimo();
        pila1.push(5);
        pila1.push(2);
        pila1.push(2);

        int pop1 = pila1.pop();
        int min1 = pila1.min();

        System.out.println("Caso 1 :\tpop  = " + pop1
            + "; min = " + min1
            + " | Tamaño final :\t" + pila1.size());
        
        // Caso 2
        PilaConMinimo pila2 = new PilaConMinimo();
        pila2.push(4);
        pila2.push(1);

        int pop2 = pila2.pop();
        int min2 = pila2.min();

        System.out.println("Caso 2 :\tpop  = " + pop2
            + "; min = " + min2
            + " | Tamaño final :\t" + pila2.size());


        // Caso 3 (extra)
        PilaConMinimo pila3 = new PilaConMinimo();
        pila3.push(8);
        pila3.push(3);
        pila3.push(6);
        pila3.push(1);

        int minAntes = pila3.min();
        int pop3 = pila3.pop();
        int minDespues = pila3.min();

        System.out.println("Caso 3 (extra) :\tmin antes  = " + minAntes
            + "; pop = " + pop3
            + "; min después = " + minDespues
            + " | Tamaño final :\t" + pila3.size());
    }
}
