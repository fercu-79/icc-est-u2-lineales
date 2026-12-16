package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio2 {

    // Logica de procesamiento
    // Implementa un metodo para esta logica
    public static class InversorTexto{
        
        // Pila LIFO
        private final Deque<Character> pila = new ArrayDeque<>();
        
        // Verifica que el texto no sea nulo y que sus caracteres sean ASCII
        public boolean esEntradaValida(String text) {
            if(text == null){
                return false;
            }
            for(int i = 0; i < text.length(); i++){
                char c = text.charAt(i);
                if(c > 127) {
                    return false;
                }
            }
            return true;
        }

        // Apila cada carácter en el texto en la pila
        public void apilarCaracteres(String text){
            for(int i = 0; i < text.length(); i++){
                pila.push(text.charAt(i));
            }

        }

        // Invierte una cadena no nula
        public String reverse(String text) {
            if(!esEntradaValida(text)){
                return "Entrada inválida (debe ser no nula y ASCII)";            
            }

            apilarCaracteres(text);

            // StrinBuilder -> Clase de java que permite armar y modificar 
            // textos poco a poco dentro de un mismo objeto mutable.
            StringBuilder resultado = new StringBuilder();
            while(!pila.isEmpty()) {
                // Utilizo .append(), ya que al utilizar StringBuilder 
                // no puedo ir agregando con un "+".
                resultado.append(pila.pop());
            }
            // Convertir el StringBuilder en un String
            return resultado.toString();
        }

        // Elementos que quedan en la pila
        public int size() {
            return pila.size();
        }

    }

    // Instrucciones para imprimir resultados
    public void run(){
        System.out.println("--- 3.02 -> Inversión de Caracteres");
        
        // Caso 1
        InversorTexto registro1 = new InversorTexto();
        String t1 = "Java";
        String r1 = registro1.reverse(t1);

        System.out.println("Caso 1 :\t" + t1 + " -> \t" + r1
            + " | Tamaño final :\t" + registro1.size());
        
        // Caso 2
        InversorTexto registro2 = new InversorTexto();
        String t2 = "a b";
        String r2 = registro2.reverse(t2);

        System.out.println("Caso 2 :\t" + t2 + " -> \t" + r2
            + " | Tamaño final :\t" + registro2.size());

        // Caso 3
        InversorTexto registro3 = new InversorTexto();
        String t3 = "";
        String r3 = registro3.reverse(t3);

        System.out.println("Caso 3 :\t" + t3 + " -> \t" + r3
            + " | Tamaño final :\t" + registro3.size());
        
        // Caso 4 (extra)
        InversorTexto registro4 = new InversorTexto();
        String t4 = "Pilas2026";
        String r4 = registro3.reverse(t4);

        System.out.println("Caso 4 (extra) :\t" + t4 + " -> \t" + r4
            + " | Tamaño final :\t" + registro4.size());

        
    }
    
}
