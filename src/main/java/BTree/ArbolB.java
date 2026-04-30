package BTree;
// Archivo: ArbolB.java
import java.util.*;

public class ArbolB extends ArbolBBase {
    class Nodo {
        int n;              // Número actual de llaves
        int[] llaves;       // Arreglo de llaves
        Nodo[] hijos;       // Arreglo de referencias a hijos
        boolean esHoja;     // Verdadero si es hoja

        Nodo(int T, boolean esHoja) {
            this.llaves = new int[2 * T - 1]; // Máximo de llaves: 2T-1
            this.hijos = new Nodo[2 * T];     // Máximo de hijos: 2T
            this.esHoja = esHoja;
        }
    }

    private Nodo raiz;

    public ArbolB(int t) {
        this.T = t;
        this.raiz = new Nodo(t, true);
    }

    @Override
    public void insertar(int k) {
        Nodo r = raiz;
        // Si la raíz está llena, el árbol crece en altura
        if (r.n == 2 * T - 1) {
            Nodo s = new Nodo(T, false);
            raiz = s;
            s.hijos[0] = r;
            dividirHijo(s, 0, r);
            insertarNoLleno(s, k);
        } else {
            insertarNoLleno(r, k);
        }
    }

    // Divide un hijo lleno para mantener las propiedades del Árbol B
    private void dividirHijo(Nodo x, int i, Nodo y) {
        Nodo z = new Nodo(T, y.esHoja);
        z.n = T - 1;
        // Mover las llaves superiores al nuevo nodo z
        for (int j = 0; j < T - 1; j++) z.llaves[j] = y.llaves[j + T];
        // Si no es hoja, mover también los hijos correspondientes
        if (!y.esHoja) {
            for (int j = 0; j < T; j++) z.hijos[j] = y.hijos[j + T];
        }
        y.n = T - 1; // Reducir el conteo de llaves del nodo original
        // Desplazar hijos en el padre para hacer espacio al nuevo nodo
        for (int j = x.n; j >= i + 1; j--) x.hijos[j + 1] = x.hijos[j];
        x.hijos[i + 1] = z;
        // Desplazar llaves en el padre para subir la llave media
        for (int j = x.n - 1; j >= i; j--) x.llaves[j + 1] = x.llaves[j];
        x.llaves[i] = y.llaves[T - 1];
        x.n++;
    }

    private void insertarNoLleno(Nodo x, int k) {
        int i = x.n - 1;
        if (x.esHoja) {
            // Insertar directamente en la hoja de forma ordenada
            while (i >= 0 && k < x.llaves[i]) {
                x.llaves[i + 1] = x.llaves[i];
                i--;
            }
            x.llaves[i + 1] = k;
            x.n++;
        } else {
            // Buscar en qué hijo debe descender la llave
            while (i >= 0 && k < x.llaves[i]) i--;
            i++;
            if (x.hijos[i].n == 2 * T - 1) {
                dividirHijo(x, i, x.hijos[i]);
                if (k > x.llaves[i]) i++;
            }
            insertarNoLleno(x.hijos[i], k);
        }
    }

    @Override
    public List<Integer> buscarRango(int inicio, int fin) {
        List<Integer> resultado = new ArrayList<>();
        buscarRangoRecursivo(raiz, inicio, fin, resultado);
        return resultado;
    }

    // El Árbol B debe saltar entre niveles para obtener un rango ordenado
    private void buscarRangoRecursivo(Nodo x, int inicio, int fin, List<Integer> res) {
        int i = 0;
        // Encontrar la primera llave que sea >= inicio
        while (i < x.n && inicio > x.llaves[i]) i++;
        
        // Bajar al hijo izquierdo antes de procesar la llave actual
        if (!x.esHoja) buscarRangoRecursivo(x.hijos[i], inicio, fin, res);

        // Procesar las llaves de este nodo que estén en el rango
        while (i < x.n && x.llaves[i] <= fin) {
            res.add(x.llaves[i]);
            i++;
            // Tras cada llave, hay que bajar al hijo derecho
            if (!x.esHoja) buscarRangoRecursivo(x.hijos[i], inicio, fin, res);
        }
    }
}