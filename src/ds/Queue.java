package ds;

/* Aday üretiminde "Open" kuyruğu olarak kullandığım kendi FIFO kuyruğum (java.util yok).
İçinde (kelime, distance) çiftleri tutuyor.
Bağlı liste ile yazdım, head ve tail tuttuğum için enqueue ve dequeue O(1).
*/
public class Queue{

    public static class Item{
        private final String word;
        private final int distance;

        public Item(String word, int distance){
            this.word = word;
            this.distance = distance;
        }

        public String getWord(){
            return word;
        }

        public int getDistance(){
            return distance;
        }
    }

    private static class Node{
        Item item;
        Node next;

        Node(Item item){
            this.item = item;
        }
    }

    private Node head;  // sıradaki çıkacak eleman
    private Node tail;  // en son giren eleman
    private int size;

    public Queue(){
        head = null;
        tail = null;
        size = 0;
    }

    public void enqueue(String word, int distance){
        Node node = new Node(new Item(word, distance));

        if(tail == null){  // kuyruk boştu, yeni eleman hem baş hem son olur
            head = node;
        }
        else{
            tail.next = node;
        }
        tail = node;
        size = size + 1;
    }

    public Item dequeue(){
        Item item;

        if(head == null){  
            throw new IllegalStateException("Queue is empty");
        }
        item = head.item;
        head = head.next;
        if(head == null){  // son eleman da çıktı, kuyruk boşaldı
            tail = null;
        }
        size = size - 1;
        return item;
    }

    public boolean isEmpty(){
        if(size == 0){
            return true;
        }
        else{
            return false;
        }
    }

    public int size(){
        return size;
    }
}
