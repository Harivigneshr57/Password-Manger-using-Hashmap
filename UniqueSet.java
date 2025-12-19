package HashMap;

import java.util.Iterator;
import java.util.Objects;

public class UniqueSet<K> implements Iterable<K> {
    K Key;
    Node<K>[] keys;
    int capacity = 16;
    int size = 0;
    double loadfactor = 0.75;

    UniqueSet() {
        keys = new Node[16];
    }

    public int position(K key) {
        return Objects.hash(key) % capacity;
    }

    void expand() {
        Node<K>[] backup = keys;
        capacity = capacity * 2;
        keys = new Node[capacity];
        size = 0;
        for (Node<K> b : backup) {
            while (b != null) {
                push(b.key);
                b = b.next;
            }
        }
    }

    public int size() {
        return size;
    }

    @Override
    public Iterator<K> iterator() {
        return new Iterator<K>() {
            int index = 0;
            Node<K> current = null;
            @Override
            public boolean hasNext() {
                while (current==null&&index< keys.length){
                    current = keys[index];
                    index++;
                }
                return current!=null;
            }

            @Override
            public K next() {
                K key = current.key;
                current = current.next;
                return key;
            }
        };
    }

    public K push(K key) {
        if ((double) size() >= loadfactor) {
            expand();
        }
        int pos = position(key);
        Node<K> p = new Node<>(key);
        p.next = keys[pos];
        keys[pos] = p;
        size++;
        return key;
    }

    public K remove(K key){
        int pos = position(key);
        Node<K> p = keys[pos];
        Node<K> pre = null;
        while (p!=null){
            if(Objects.equals(p.key,key)){
                if(pre!=null){
                    pre.next = p.next;
                } else {
                    keys[pos] = p.next;
                }
                size--;
                return p.key;
            }
            pre = p;
            p = p.next;
        }
        return null;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        boolean check = true;
        sb.append("[");
        for (Node<K> k : keys){
            while (k!=null){
                if(check){
                    sb.append(k.key);
                    check = false;
                }
                else {
                    sb.append(", ").append(k.key);
                }
                k = k.next;
            }
        }
        return sb.toString();
    }

    class Node<K> {
        K key;
        Node<K> next;

        Node(K key) {
            this.key = key;
            next = null;
        }

        @Override
        public String toString() {
            return key+"";
        }
    }
}
