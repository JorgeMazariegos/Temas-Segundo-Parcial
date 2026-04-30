// Archivo: ArbolBPlus.java
package BTree;
import java.util.*;

public class ArbolBPlus extends ArbolBBase {
    class Nodo {
        ArrayList<Integer> llaves = new ArrayList<>();
        ArrayList<Nodo> hijos = new ArrayList<>();
        boolean esHoja;
        Nodo siguiente; // PUNTERO CLAVE: Conecta hojas para evitar recursión en rangos

        Nodo(boolean esHoja) { this.esHoja = esHoja; }
    }

    private Nodo raiz;

    public ArbolBPlus(int t) {
        this.T = t;
        this.raiz = new Nodo(true);
    }

    @Override
    public void insertar(int llave) {
        if (raiz.llaves.size() == 2 * T - 1) {
            Nodo s = new Nodo(false);
            s.hijos.add(raiz);
            dividir(s, 0, raiz);
            raiz = s;
        }
        insertarNoLleno(raiz, llave);
    }

    private void dividir(Nodo padre, int i, Nodo hijo) {
        Nodo nuevo = new Nodo(hijo.esHoja);
        int medio = T - 1;
        int llaveSubida = hijo.llaves.get(medio);

        // Copiar llaves a la mitad derecha
        for (int j = medio; j < hijo.llaves.size(); j++) {
            nuevo.llaves.add(hijo.llaves.get(j));
        }

        if (!hijo.esHoja) {
            // En nodos internos, la llave subida NO se queda abajo
            nuevo.llaves.remove(0);
            for (int j = medio + 1; j < hijo.hijos.size(); j++) {
                nuevo.hijos.add(hijo.hijos.get(j));
            }
            hijo.hijos.subList(medio + 1, hijo.hijos.size()).clear();
        } else {
            // ENLACE DE LISTA LIGADA: El nuevo nodo es el siguiente del actual
            nuevo.siguiente = hijo.siguiente;
            hijo.siguiente = nuevo;
        }

        hijo.llaves.subList(medio, hijo.llaves.size()).clear();
        padre.llaves.add(i, llaveSubida);
        padre.hijos.add(i + 1, nuevo);
    }

    private void insertarNoLleno(Nodo x, int k) {
        int i = x.llaves.size() - 1;
        if (x.esHoja) {
            while (i >= 0 && k < x.llaves.get(i)) i--;
            x.llaves.add(i + 1, k);
        } else {
            while (i >= 0 && k < x.llaves.get(i)) i--;
            i++;
            if (x.hijos.get(i).llaves.size() == 2 * T - 1) {
                dividir(x, i, x.hijos.get(i));
                if (k > x.llaves.get(i)) i++;
            }
            insertarNoLleno(x.hijos.get(i), k);
        }
    }

    @Override
    public List<Integer> buscarRango(int inicio, int fin) {
        List<Integer> resultado = new ArrayList<>();
        Nodo actual = raiz;
        
        // 1. Navegar verticalmente solo una vez hasta la hoja inicial
        while (!actual.esHoja) {
            int i = 0;
            while (i < actual.llaves.size() && inicio >= actual.llaves.get(i)) i++;
            actual = actual.hijos.get(i);
        }

        // 2. Navegar HORIZONTALMENTE usando el puntero 'siguiente'
        while (actual != null) {
            for (int llave : actual.llaves) {
                if (llave >= inicio && llave <= fin) resultado.add(llave);
                if (llave > fin) return resultado; // Salida rápida
            }
            actual = actual.siguiente; // Salto directo al siguiente bloque de datos
        }
        return resultado;
    }
}