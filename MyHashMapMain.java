import java.util.ArrayList;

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
            if (temp.key.equals(key)) return temp;
            temp = temp.next;
        }
        return null;
    }

    public void append(MyMapNode<K, V> newNode) {
        if (head == null) {
            head = newNode;
        } else {
            MyMapNode<K, V> temp = head;
            while (temp.next != null) temp = temp.next;
            temp.next = newNode;
        }
    }

    public void remove(K key) {
        MyMapNode<K, V> temp = head;
        MyMapNode<K, V> prev = null;

        if (temp != null && temp.key.equals(key)) {
            head = temp.next; 
            return;
        }

        while (temp != null && !temp.key.equals(key)) {
            prev = temp;
            temp = temp.next;
        }

        if (temp == null) return;

        prev.next = temp.next;
    }
}

public class MyHashMapMain<K, V> {
    private final int numBuckets;
    ArrayList<MyLinkedList<K, V>> myBucketArray;

    public MyHashMapMain(int numBuckets) {
        this.numBuckets = numBuckets;
        this.myBucketArray = new ArrayList<>(numBuckets);
        for (int i = 0; i < numBuckets; i++) {
            this.myBucketArray.add(null);
        }
    }

    private int getBucketIndex(K key) {
        int hashCode = Math.abs(key.hashCode());
        return hashCode % numBuckets;
    }

    public void add(K key, V value) {
        int index = this.getBucketIndex(key);
        MyLinkedList<K, V> myLinkedList = this.myBucketArray.get(index);
        if (myLinkedList == null) {
            myLinkedList = new MyLinkedList<>();
            this.myBucketArray.set(index, myLinkedList);
        }
        MyMapNode<K, V> myMapNode = myLinkedList.search(key);
        if (myMapNode == null) {
            myMapNode = new MyMapNode<>(key, value);
            myLinkedList.append(myMapNode);
        } else {
            myMapNode.value = value;
        }
    }

    public V get(K key) {
        int index = this.getBucketIndex(key);
        MyLinkedList<K, V> myLinkedList = this.myBucketArray.get(index);
        if (myLinkedList == null) return null;
        MyMapNode<K, V> myMapNode = myLinkedList.search(key);
        return (myMapNode == null) ? null : myMapNode.value;
    }

    public void remove(K key) {
        int index = this.getBucketIndex(key);
        MyLinkedList<K, V> myLinkedList = this.myBucketArray.get(index);
        if (myLinkedList != null) {
            myLinkedList.remove(key);
        }
    }

    public void display() {
        for (int i = 0; i < myBucketArray.size(); i++) {
            MyLinkedList<K, V> list = myBucketArray.get(i);
            if (list == null) continue;
            MyMapNode<K, V> temp = list.head;
            while (temp != null) {
                System.out.println(temp.key + ": " + temp.value);
                temp = temp.next;
            }
        }
    }

    public static void main(String[] args) {
        String paragraph = "Paranoids are not paranoid because they are paranoid but " +
                "because they keep putting themselves deliberately into paranoid avoidable situations";
        
        MyHashMapMain<String, Integer> hashMap = new MyHashMapMain<>(10);
        String[] words = paragraph.toLowerCase().split(" ");

        for (String word : words) {
            Integer value = hashMap.get(word);
            if (value == null) value = 1;
            else value = value + 1;
            hashMap.add(word, value);
        }

        System.out.println("--- Frequency Before Removal ---");
        hashMap.display();

        System.out.println("\nRemoving word 'avoidable'...");
        hashMap.remove("avoidable");

        System.out.println("\n--- Frequency After Removal ---");
        hashMap.display();
    }
}