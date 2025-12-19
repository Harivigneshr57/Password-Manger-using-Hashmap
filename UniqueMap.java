package HashMap;

import java.util.Objects;

public class UniqueMap<K, V> {

    int capacity = 16;
    double loadFactor = 0.75;
    int size = 0;
    Node<K, V>[] pairs;

    UniqueMap() {
        pairs = new Node[capacity];
    }

    public int size() {
        return size;
    }

    public int position(K key) {
        return Math.abs(Objects.hash(key)) % capacity;
    }

    void expand() {
        Node<K, V>[] backup = pairs;
        capacity = capacity * 2;
        pairs = new Node[capacity];
        size = 0;
        for (Node<K, V> b : backup) {
            while (b != null) {
                push(b.key, b.value);
                b = b.next;
            }
        }
    }

    V push(K key, V value) {
        if ((double) size() / capacity >= loadFactor) {
            expand();
        }

        int pos = position(key);
        Node<K,V> b = pairs[pos];
        while (b != null) {
            if (Objects.equals(key,b.key)) {
                b.value = value;
                return value;
            }
            b = b.next;
        }

        Node<K, V> data = new Node<>(key, value);

        data.next = pairs[pos];
        pairs[pos] = data;
        size++;
        return value;
    }

    void pushAll(UniqueMap<K,V> arr){
        for(Node<K,V> pair : arr.pairs){
            while (pair!=null){
                push(pair.key,pair.value);
                pair = pair.next;
            }
        }
    }

    V getValue(K key) {
        Node<K,V> p = pairs[position(key)];
        while (p != null) {
            if (Objects.equals(key,p.key)) {
                return p.value;
            }
            p = p.next;
        }
        return null;
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    public V delete(K key) {
        Node<K,V> pre = null;
        int pos = position(key);
        Node<K,V> p = pairs[pos];
        while (p!=null){
            if (Objects.equals(key,p.key)) {
                if (pre != null) {
                    pre.next = p.next;
                } else {
                    pairs[pos] = p.next;
                }
                size--;
                return p.value;
            }
            pre = p;
            p = p.next;
        }
        return null;
    }

    public boolean delete(K key,V value){
        Node<K,V> pair = pairs[position(key)];
        while (pair!=null){
            if (Objects.equals(key,pair.key)&&Objects.equals(value,pair.value)) {
                delete(key);
                return true;
            }
            pair = pair.next;
        }
        return false;
    }

    public boolean containsKey(K key){
        int pos = position(key);
        Node<K,V> pair = pairs[pos];
        while (pair!=null) {
            if (Objects.equals(key,pair.key)) {
                return true;
            }
            pair = pair.next;
        }
        return false;
    }

    public boolean containsValue(V value){
        for(Node<K,V> pair : pairs){
            while (pair!=null){
                if (Objects.equals(value,pair.value)) {
                    return true;
                }
                pair = pair.next;
            }
        }
        return false;
    }

    void deleteAll(){
        pairs = new Node[capacity];
    }

    V pushIfAbsent(K key,V value){
        boolean check = containsKey(key);
        if(check){
            return null;
        }
        else {
            push(key,value);
            return value;
        }
    }

    public V replace(K key,V value){
        boolean check = containsKey(key);
        if(!check){
            return null;
        }
        return push(key,value);
    }

    public boolean replace(K key,V oldvalue,V newvalue){
        V res = replace(key,newvalue);
        if(res == null){
            return false;
        }
        return true;
    }

    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        boolean check = true;
        for(Node<K,V> pair:pairs){
            while (pair!=null){
                if(check){
                    sb.append(pair.key).append("=").append(pair.value);
                    check = false;
                }else {
                    sb.append(",").append(pair.key).append("=").append(pair.value);
                }
                pair = pair.next;
            }
        }
        sb.append("}");
        return sb.toString();
    }

    public UniqueSet<K> keySet(){
        UniqueSet<K> us = new UniqueSet<>();
        for(Node<K,V> pair:pairs){
            while (pair!=null){
                us.push(pair.key);
            }
        }
        return us;
    }

    public UniqueSet<Node<K,V>> entrySet() {
        UniqueSet<Node<K, V>> entry = new UniqueSet<>();
        for (Node<K, V> pair : pairs) {
            while (pair != null) {
                entry.push(new Node<>(pair.key, pair.value));
                pair = pair.next;
            }
        }
        return entry;
    }



    class Node<K, V> {

        K key;
        V value;
        Node<K, V> next = null;

        Node(K key, V value) {
            this.key = key;
            this.value = value;
        }

        public String toString() {
            return "Site : "+ key + "\n" + value;
        }
    }

}


