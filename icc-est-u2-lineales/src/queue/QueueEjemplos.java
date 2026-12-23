package queue;

import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.Deque;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

import models.Persona;

public class QueueEjemplos {

    public QueueEjemplos() {
        System.out.println("EJEMPLOS QUEUE");
        System.out.println("-------------------");
        runEjemplo1();
        System.out.println("-------------------");
        runEjemplo2();
        System.out.println("-------------------");
        runEjemplo3();
        System.out.println("-------------------");
        runEjemplo4();
    }

    private void runEjemplo4() {
        Queue<Persona> colaFifo = new ArrayDeque<>();
        Queue<Persona> colaPriority = new PriorityQueue<>(
            Comparator.comparingInt(Persona::edad)
                    .thenComparing(Persona::nombre).reversed());

        Persona[] personas = {
            new Persona(1, "Carlos", 25),
            new Persona(2, "Ana", 18),
            new Persona(3, "David", 21),
            new Persona(4, "Juan", 25)

        };

        for(Persona persona : personas){
            colaFifo.offer(persona);
            colaPriority.offer(persona);
        }

        System.out.println("FIFO");
        // Sacar todos los items de las colas hasta que sean vacías
        while(!colaFifo.isEmpty()) {
            System.out.print(colaFifo.poll() + " - ");
        }

        System.out.println("\nPriority ");
        System.out.println(colaPriority.peek());
        // De menor a mayor
        //while(!colaPriority.isEmpty()) {
        //    System.out.print(colaPriority.poll() + " - ");
        //}

    }

    // Creación de colas
    // FIFO (Firts In, Firts Out)
    private void runEjemplo1() {
        // Cola tipo linkedlist
        Queue<Integer> colaLinkedList = new LinkedList<>();

        // Cola tipo array
        Queue<Integer> colaArrayDeque = new ArrayDeque<>();

        // Agregar un item
        colaLinkedList.offer(10);
        colaLinkedList.offer(20);
        colaLinkedList.offer(30);

        colaArrayDeque.offer(10);
        colaArrayDeque.offer(20);
        colaArrayDeque.offer(30);

        // Saca el primero que esta en la cola -> como el pop, es decir que lo elimina
        colaLinkedList.poll();
        colaArrayDeque.poll();

        // Nos mostrarara
        System.out.println(colaLinkedList.peek());
        System.out.println(colaArrayDeque.peek());
         
    }

    private void runEjemplo2() {
         // Cola tipo array
        Deque<Integer> colaArrayDeque = new ArrayDeque<>();
        colaArrayDeque.offerLast(8);
        colaArrayDeque.pop();
    }

    private void runEjemplo3() {
        Queue<Integer> colaFifo = new ArrayDeque<>();
        Queue<Integer> colaPriority = new PriorityQueue<>();
        for(int n : new int[] {8, 2, 5}){
            colaFifo.offer(n);
            colaPriority.offer(n);
        }

        // Sacar todos los items de las colas hasta que sean vacías
        System.out.println("FIFO");
        while(!colaFifo.isEmpty()) {
            System.out.print(colaFifo.poll() + " - ");
        }

        // De menor a mayor
        System.out.println("\n Priority");
        while(!colaPriority.isEmpty()) {
            System.out.print(colaPriority.poll() + " - ");
        }
        System.out.println();
    }
    
}
// Notas
// Deque = interfaz padre, por lo tanto tiene todos los metodos
// Queue = contrato con metodos solo con las colas -> poll, offer
// Stack = contrada de metodos solo con las pilas -> pop, push
