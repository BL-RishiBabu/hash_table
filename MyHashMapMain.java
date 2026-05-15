class MyMapNode<K, V> {
    K key;
    V value;
    MyMapNode<K, V> next;

    public MyMapNode(K key, V value) {
        this.key = key;
        this.value = value;
        this.next = null;
    }
}

class MyLinkedList<K, V> {
    MyMapNode<K, V> head;

    public MyMapNode<K, V> search(K key) {
        MyMapNode<K, V> temp = head;
        while (temp != null) {
            if (temp.key.equals(key)) {
                return temp;
            }
            temp = temp.next;
        }
        return null;
    }

    public void append(MyMapNode<K, V> newNode) {
        if (head == null) {
            head = newNode;
        } else {
            MyMapNode<K, V> temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
    }

    public void display() {
        MyMapNode<K, V> temp = head;
        while (temp != null) {
            System.out.println(temp.key + ": " + temp.value);
            temp = temp.next;
        }
    }
}

public class MyHashMapMain {
    public static void main(String[] args) {
        String sentence = "To be or not to be";
        MyLinkedList<String, Integer> myLinkedList = new MyLinkedList<>();

        String[] words = sentence.toLowerCase().split(" ");

        for (String word : words) {
            MyMapNode<String, Integer> myMapNode = myLinkedList.search(word);
            
            if (myMapNode == null) {
                MyMapNode<String, Integer> newNode = new MyMapNode<>(word, 1);
                myLinkedList.append(newNode);
            } else {
                myMapNode.value = myMapNode.value + 1;
            }
        }

        System.out.println("Frequency of words in the sentence:");
        myLinkedList.display();
    }
}