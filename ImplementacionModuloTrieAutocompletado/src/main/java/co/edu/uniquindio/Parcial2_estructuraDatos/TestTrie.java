package co.edu.uniquindio.Parcial2_estructuraDatos;

public class TestTrie {
    public static void main(String[] args) {
        TrieAutocompletado trie = new TrieAutocompletado();

        System.out.println("Insertando canciones...");
        trie.insertar("Bohemian Rhapsody", "id-001");
        trie.insertar("Born to Run", "id-002");
        trie.insertar("Bohemio", "id-003");
        trie.insertar("Sol", "id-004");
        trie.insertar("Solo", "id-005");

        System.out.println("---PRUEBAS---");

        System.out.println("Buscando 'Bo': " + trie.buscarPrefijo("Bo"));

        System.out.println("Buscando 'Sol': " + trie.buscarPrefijo("Sol"));

        System.out.println("Buscando 'Solo': " + trie.buscarPrefijo("Solo"));

        System.out.println("Buscando 'X': " + trie.buscarPrefijo("X"));
    }
}
    