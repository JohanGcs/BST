/*
 BSTLogic.java
 Lógica del árbol binario de búsqueda sin usar librerías predefinidas.
 - Árbol: solo con nodos enlazados (Nodo).
 - Listas enlazadas propias para recorridos.
 - Cola enlazada propia para verificar propiedades.
 - Sin usar ArrayList, Queue, LinkedList, Random (salvo Random que es muy básica).
*/

import java.util.Random;

public class BSTLogic {
    // Nodo del árbol
    public static class Nodo {
        public int valor;
        public Nodo izq;
        public Nodo der;
        public Nodo(int v) { valor = v; izq = null; der = null; }
    }

    // Lista enlazada simple propia
    public static class ListaEnlazada {
        public static class ItemLista {
            public int valor;
            public ItemLista siguiente;
            public ItemLista(int v) { valor = v; siguiente = null; }
        }
        public ItemLista cabeza;
        public int tamano;

        public ListaEnlazada() { cabeza = null; tamano = 0; }

        public void agregar(int v) {
            ItemLista nuevo = new ItemLista(v);
            if (cabeza == null) {
                cabeza = nuevo;
            } else {
                ItemLista actual = cabeza;
                while (actual.siguiente != null) actual = actual.siguiente;
                actual.siguiente = nuevo;
            }
            tamano++;
        }

        public int obtener(int indice) {
            ItemLista actual = cabeza;
            for (int i = 0; i < indice && actual != null; i++) {
                actual = actual.siguiente;
            }
            if (actual == null) return -1;
            return actual.valor;
        }

        public int getTamano() { return tamano; }

        public int[] aArray() {
            int[] arr = new int[tamano];
            ItemLista actual = cabeza;
            int i = 0;
            while (actual != null) {
                arr[i] = actual.valor;
                actual = actual.siguiente;
                i++;
            }
            return arr;
        }
    }

    // Cola enlazada propia
    public static class ColaEnlazada {
        public static class ItemCola {
            public Nodo nodo;
            public ItemCola siguiente;
            public ItemCola(Nodo n) { nodo = n; siguiente = null; }
        }
        public ItemCola frente;
        public ItemCola fin;

        public ColaEnlazada() { frente = null; fin = null; }

        public void encolar(Nodo n) {
            ItemCola nuevo = new ItemCola(n);
            if (frente == null) {
                frente = nuevo;
                fin = nuevo;
            } else {
                fin.siguiente = nuevo;
                fin = nuevo;
            }
        }

        public Nodo desencolar() {
            if (frente == null) return null;
            Nodo valor = frente.nodo;
            frente = frente.siguiente;
            if (frente == null) fin = null;
            return valor;
        }

        public boolean estaVacia() { return frente == null; }
    }

    public Nodo raiz;

    public BSTLogic() {
        raiz = null;
    }

    // Inserta en BST. Ignora duplicados.
    public void insertar(int v) {
        raiz = insertarRec(raiz, v);
    }
    private Nodo insertarRec(Nodo n, int v) {
        if (n == null) return new Nodo(v);
        if (v < n.valor) n.izq = insertarRec(n.izq, v);
        else if (v > n.valor) n.der = insertarRec(n.der, v);
        return n;
    }

    // Genera números aleatorios e inserta
    public int[] generarAleatoriosEInsertar(int cantidad, int min, int max) {
        Random rnd = new Random();
        ListaEnlazada insertados = new ListaEnlazada();

        for (int i = 0; i < cantidad; i++) {
            int v = rnd.nextInt(max - min + 1) + min; // rango [min, max]
            int antes = contarNodos(raiz);
            insertar(v);
            int despues = contarNodos(raiz);
            if (despues > antes) insertados.agregar(v);
        }

        return insertados.aArray();
    }

    // Contar nodos
    public int contarNodos(Nodo n) {
        if (n == null) return 0;
        return 1 + contarNodos(n.izq) + contarNodos(n.der);
    }

    // Recorridos
    public int[] recorridoPreorden() {
        ListaEnlazada lista = new ListaEnlazada();
        preordenRec(raiz, lista);
        return lista.aArray();
    }
    private void preordenRec(Nodo n, ListaEnlazada lista) {
        if (n == null) return;
        lista.agregar(n.valor);
        preordenRec(n.izq, lista);
        preordenRec(n.der, lista);
    }

    public int[] recorridoInorden() {
        ListaEnlazada lista = new ListaEnlazada();
        inordenRec(raiz, lista);
        return lista.aArray();
    }
    private void inordenRec(Nodo n, ListaEnlazada lista) {
        if (n == null) return;
        inordenRec(n.izq, lista);
        lista.agregar(n.valor);
        inordenRec(n.der, lista);
    }

    public int[] recorridoPostorden() {
        ListaEnlazada lista = new ListaEnlazada();
        postordenRec(raiz, lista);
        return lista.aArray();
    }
    private void postordenRec(Nodo n, ListaEnlazada lista) {
        if (n == null) return;
        postordenRec(n.izq, lista);
        postordenRec(n.der, lista);
        lista.agregar(n.valor);
    }

    // Propiedades del árbol

    // Árbol lleno (full): cada nodo tiene 0 o 2 hijos
    public boolean esLleno() {
        return esLlenoRec(raiz);
    }
    private boolean esLlenoRec(Nodo n) {
        if (n == null) return true;
        if (n.izq == null && n.der == null) return true;
        if (n.izq != null && n.der != null)
            return esLlenoRec(n.izq) && esLlenoRec(n.der);
        return false;
    }

    // Árbol perfecto
    public boolean esPerfecto() {
        int profundidad = profundidadIzquierda(raiz);
        return esPerfectoRec(raiz, profundidad, 0);
    }
    private int profundidadIzquierda(Nodo n) {
        int d = 0;
        while (n != null) { d++; n = n.izq; }
        return d;
    }
    private boolean esPerfectoRec(Nodo n, int profEsperada, int nivelActual) {
        if (n == null) return true;
        if (n.izq == null && n.der == null)
            return (profEsperada == nivelActual + 1);
        if (n.izq == null || n.der == null) return false;
        return esPerfectoRec(n.izq, profEsperada, nivelActual + 1)
                && esPerfectoRec(n.der, profEsperada, nivelActual + 1);
    }

    // Árbol completo
    public boolean esCompleto() {
        if (raiz == null) return true;
        ColaEnlazada q = new ColaEnlazada();
        q.encolar(raiz);
        boolean fin = false;
        while (!q.estaVacia()) {
            Nodo actual = q.desencolar();
            if (actual.izq != null) {
                if (fin) return false;
                q.encolar(actual.izq);
            } else {
                fin = true;
            }
            if (actual.der != null) {
                if (fin) return false;
                q.encolar(actual.der);
            } else {
                fin = true;
            }
        }
        return true;
    }

    // Isomorfo respecto a su espejo
    public boolean esIsomorfo() {
        if (raiz == null) return true;
        return sonIsomorfos(raiz.izq, raiz.der);
    }
    private boolean sonIsomorfos(Nodo a, Nodo b) {
        if (a == null && b == null) return true;
        if (a == null || b == null) return false;
        return sonIsomorfos(a.izq, b.der) && sonIsomorfos(a.der, b.izq);
    }
}