package lineales;

import java.util.Stack;

import models.Persona;

public class StackEjemplos {
    
    public StackEjemplos() {
        System.out.println("---------------------------------");
        runEjemplo1();
        System.out.println("---------------------------------");
        runEjemplo2();
        System.out.println("---------------------------------");
        runEjemplo3();
        System.out.println("---------------------------------");
        runEjemplo4();
    }
    private void runEjemplo1(){

        System.out.println("Ejemplo 1: Stack con arreglo");

        // declaramos un arreglo de enteros con tamaño 5
        int [] stack = new int [5];
        // declaramos una variable size que nos indica el tamaño del stack
        int size = 0;
        
        // el size++ indica que se incrementa el tamaño del stack después de asignar el valor
        stack[size++] = 10;
        stack[size++] = 20;
        stack[size++] = 30;


        // peek = cual es el ultimo elemento agregado al stack
        System.out.println("Top -> " + stack[size-1]);

        // pop = cual es el ultimo elemento agregado al stack y lo elimina
        int value = stack[--size];

        System.out.println("Pop -> " + value);
        System.out.println("New Top -> " + stack[size-1]);
        // tamaño del stack
        System.out.println("Tamaño -> " + size);
        // tamaño del arreglo
        System.out.println("Tamaño del arreglo -> " + stack.length);


    }


    private void runEjemplo2() {
        System.out.println("Ejemplo 2: Stack con clase generica de Java");

        // Intanciamos una clase Stack generica de Java, que nos permite almacenar elementos de cualquier tipo
        Stack<Integer> stack = new Stack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        System.out.println("Tamaño del stack -> " + stack.size());
        System.out.println("Tope -> " + stack.peek());
        System.out.println("Tamaño del stack -> " + stack.size());
        System.out.println("Pop -> " + stack.pop());
        System.out.println("Tamaño del stack -> " + stack.size());
        System.out.println("Pila -> " + stack);
    

    }

    private void runEjemplo3() {
        System.out.println("Ejemplo 3: Stack con objetos");

        Stack<Persona> stack = new Stack<>();

        stack.push(new Persona(1, "Juan", 28));
        stack.push(new Persona(2, "Maria", 22));
        stack.push(new Persona(3, "Ana", 24));
        stack.push(new Persona(4, "Pedro", 25));
        stack.push(new Persona(5, "Juan", 30));

        System.out.println("Pila -> " + stack);

        Persona p = stack.pop();
        stack.pop();
        System.out.println(stack.pop());

        Persona p2 = stack.peek();
        stack.push(p);
        System.out.println("Tamaño del stack -> " + stack.size());

    }


    private void runEjemplo4() {
        System.out.println("Ejemplo 4: Validador ");
        // (a+b) -> TRUE
        // (a+b} -> FALSE
        // [a+b) -> FALSE
        // {(a) + (a+b)} -> TRUE
        // {(a) + (a+b)] -> FALSE
        // ([a] + {a+b}) -> TRUE
        // ([a + {a+b}) -> FALSE

        String c = "() []";
        Stack<Character> stack = new Stack<>();

        for (char ch : c.toCharArray()) {
            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);
            } else if (ch == ')' || ch == ']' || ch == '}') {
                if (stack.isEmpty()) {
                    System.out.println("Valido -> FALSE");
                    return;
                }

                char apertura = stack.pop();
                if ((apertura == '(' && ch != ')')
                        || (apertura == '[' && ch != ']')
                        || (apertura == '{' && ch != '}')) {
                    System.out.println("Valido -> FALSE");
                    return;
                }
            }
        }

        System.out.println("Valido -> " + (stack.isEmpty() ? "TRUE" : "FALSE"));
    }
}


// Notas
// 1. Pesa mas la pila de los objetos enteros que la de los objetos de la clase Persona,
// ya que los enteros son primitivos y ocupan mas espacio en memoria que los objetos de la clase Persona, 
// que solo guarda la referencia a los objetos y no los objetos en si.