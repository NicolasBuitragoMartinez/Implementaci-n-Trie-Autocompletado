package co.edu.uniquindio.Parcial2_estructuraDatos;

import java.util.ArrayList;
import java.util.List;

public class TrieAutocompletado {
    private final NodoTrie raiz;

    public TrieAutocompletado() {
        this.raiz = new NodoTrie();
    }

    public void insertar(String titulo, String idCancion) {
        NodoTrie actual = this.raiz;
        for (char c : titulo.toCharArray()) {
            actual = actual.getHijos().computeIfAbsent(c, k -> new NodoTrie());
        }
        actual.getIdsDeCancion().add(idCancion);
    }

    private NodoTrie buscarNodoPrefijo(String prefijo) {
        NodoTrie actual = this.raiz;
        for (char c : prefijo.toCharArray()) {
            actual = actual.getHijos().get(c);
            if (actual == null) {
                return null;
            }
        }
        return actual;
    }

    private void recolectarIDs(NodoTrie nodo, List<String> resultados) {
        if (nodo.esFinDePalabra()) {
            resultados.addAll(nodo.getIdsDeCancion());
        }
        for (NodoTrie hijo : nodo.getHijos().values()) {
            recolectarIDs(hijo, resultados);
        }
    }

    public List<String> buscarPrefijo(String prefijo) {
        List<String> resultados = new ArrayList<>();
        NodoTrie nodoPrefijo = buscarNodoPrefijo(prefijo);

        if (nodoPrefijo != null) {
            recolectarIDs(nodoPrefijo, resultados);
        }
        return resultados;
    }
}
