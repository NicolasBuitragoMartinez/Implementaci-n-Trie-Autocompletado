package co.edu.uniquindio.Parcial2_estructuraDatos;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class NodoTrie {
    private final HashMap<Character, NodoTrie> hijos;
    private final List<String> idsDeCancion;
    public NodoTrie(){
        this.hijos = new HashMap<>();
        this.idsDeCancion = new ArrayList<>();
    }
    public HashMap<Character, NodoTrie> getHijos() {
        return hijos;
    }
    public List<String> getIdsDeCancion() {
        return idsDeCancion;
    }
    public boolean esFinDePalabra(){
        return !this.idsDeCancion.isEmpty();
    }
}
