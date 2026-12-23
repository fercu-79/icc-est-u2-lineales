package queue.exercices;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/**
 * QueueExercises3
 */
public class QueueExercises3 {

    public QueueExercises3() {
        ArrayList<Integer[]> listas = new ArrayList<>();

        listas.add(new Integer[] {10, 20, 30, 40});
        listas.add(new Integer[] {1, 2, 3});
        listas.add(new Integer[] {});

        // Pruebas
        Queue<Integer> queue1 = new ArrayDeque<>(List.of(listas.get(0)));
        System.out.println("Original" + queue1);
        rotar(queue1, 2);
        System.out.println("ROTADA" + queue1);

        Queue<Integer> queue2 = new ArrayDeque<>(List.of(listas.get(1)));
        System.out.println("Original" + queue2);
        rotar(queue2, 4);
        System.out.println("ROTADA" + queue2);

        Queue<Integer> queue3 = new ArrayDeque<>(List.of(listas.get(2)));
        System.out.println("Original" + queue3);
        rotar(queue3, 5);
        System.out.println("ROTADA" + queue3);
    }

    private void rotar(Queue<Integer> queue1, int i) {
        
        if(i < 0){
            return;
        }
        
        if( queue1.isEmpty()){
            return;
        }
        // Optimizar mi codigo.
        i = i % queue1.size();
        for(int  j = 0; j < i; j++){
            queue1.offer(queue1.poll());
        }
    }
    

}
