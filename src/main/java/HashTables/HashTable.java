/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HashTables;

import java.util.LinkedList;

public class HashTable<K, V> {
    
    // Clase interna para representar el nodo (par clave-valor)
    private static class Entry<K, V> {
        K key;
        V value;

        Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private LinkedList<Entry<K, V>>[] table;
    private int size;
    private final int CAPACITY = 10; // Capacidad pequeña para forzar colisiones y visualizarlas

    @SuppressWarnings("unchecked")
    public HashTable() {
        table = new LinkedList[CAPACITY];
        for (int i = 0; i < CAPACITY; i++) {
            table[i] = new LinkedList<>();
        }
    }

    // Función Hash simple
    private int hash(K key) {
        return Math.abs(key.hashCode()) % CAPACITY;
    }

    // Insertar o Actualizar
    public void put(K key, V value) {
        int index = hash(key);
        for (Entry<K, V> entry : table[index]) {
            if (entry.key.equals(key)) {
                entry.value = value; // Actualizar si la clave ya existe
                return;
            }
        }
        table[index].add(new Entry<>(key, value));
        size++;
    }

    // Obtener valor
    public V get(K key) {
        int index = hash(key);
        for (Entry<K, V> entry : table[index]) {
            if (entry.key.equals(key)) {
                return entry.value;
            }
        }
        return null;
    }

    // Visualizar la estructura completa
    public void display() {
        System.out.println("\n--- Estado Actual de la Tabla Hash ---");
        for (int i = 0; i < CAPACITY; i++) {
            System.out.print("Índice " + i + ": ");
            for (Entry<K, V> entry : table[i]) {
                System.out.print("[" + entry.key + " = " + entry.value + "] -> ");
            }
            System.out.println("null");
        }
        System.out.println("Total de elementos: " + size);
    }
}