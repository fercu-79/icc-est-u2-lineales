package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio7 {

    // Logica de procesamiento
    // Implementa un metodo para esta logica
    public static class EliminadorValor {

        // Elimina todas las apariciones de un entero y retorna cuántas se eliminaron
        public int eliminarValor(Deque<Integer> pila, int objetivo) {
            if(pila == null || pila.isEmpty()) {
                return 0;
            }

            Deque<Integer> auxiliar = new ArrayDeque<>();
            int eliminados = 0;

            // Primera Transferencia : valores que deben conservarse y cuanta las coincidencias
            while(!pila.isEmpty()) {
                int actual = pila.pop();
                if(actual == objetivo) {
                    eliminados++;
                }else {
                    auxiliar.push(actual);
                }
            }

            // Segunda Transferencia : restaura el orden relativo en la pila original
            while(!auxiliar.isEmpty()) {
                pila.push(auxiliar.pop());
            }

            return eliminados;
        }
    }

    // Instrucciones para imprimir resultados
    public void run(){
        System.out.println("--- 3.07 -> Eliminación de un Valor");
        EliminadorValor eliminidor = new EliminadorValor();

        // Caso 1
        Deque<Integer> pila1 = new ArrayDeque<>();
        pila1.push(7);
        pila1.push(2);
        pila1.push(4);
        pila1.push(2);
        int cant1 = eliminidor.eliminarValor(pila1, 2);

        System.out.println("Caso 1 :\tPila = " + pila1
            + " | Eliminados = " + cant1
            + " | Tamaño final :\t" + pila1.size());

        // Caso 2
        Deque<Integer> pila2 = new ArrayDeque<>();
        pila2.push(3);
        pila2.push(1);

        int cant2 = eliminidor.eliminarValor(pila2, 8);

        System.out.println("Caso 2 :\tPila = " + pila2
            + " | Eliminados = " + cant2
            + " | Tamaño final :\t" + pila2.size());

        // Caso 3
        Deque<Integer> pila3 = new ArrayDeque<>();
        pila3.push(5);
        pila3.push(5);

        int cant3 = eliminidor.eliminarValor(pila3, 5);

        System.out.println("Caso 3 :\tPila = " + pila3
            + " | Eliminados = " + cant3
            + " | Tamaño final :\t" + pila3.size());
        
        // Caso 4 (extra)
        Deque<Integer> pila4 = new ArrayDeque<>();

        int cant4 = eliminidor.eliminarValor(pila4, 10);

        System.out.println("Caso 4 (extra) :\tPila = " + pila4
            + " | Eliminados = " + cant4
            + " | Tamaño final :\t" + pila4.size());
    }
    
}
