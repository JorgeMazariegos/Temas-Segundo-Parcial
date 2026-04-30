/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HashTables;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        HashTable<String, String> miTabla = new HashTable<>();
        Scanner scanner = new Scanner(System.in);
        int opcion;

        System.out.println("SISTEMA DE PRUEBA: TABLA HASH (Capacidad: 10)");

        do {
            System.out.println("\n1. Insertar usuario (DPI, Nombre)");
            System.out.println("2. Buscar por DPI");
            System.out.println("3. Visualizar estructura (Tabla)");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese DPI: ");
                    String dpi = scanner.nextLine();
                    System.out.print("Ingrese Nombre completo: ");
                    String nombre = scanner.nextLine();
                    miTabla.put(dpi, nombre);
                    System.out.println("¡Datos insertados con éxito!");
                    break;

                case 2:
                    System.out.print("Ingrese DPI a buscar: ");
                    String buscarDpi = scanner.nextLine();
                    String resultado = miTabla.get(buscarDpi);
                    if (resultado != null) {
                        System.out.println("Usuario encontrado: " + resultado);
                    } else {
                        System.out.println("Error: Usuario no encontrado.");
                    }
                    break;

                case 3:
                    miTabla.display();
                    break;
            }
        } while (opcion != 4);

        System.out.println("Programa finalizado.");
        scanner.close();
    }
}