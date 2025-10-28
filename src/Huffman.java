import java.util.Map;
import java.util.PriorityQueue;

public class Huffman {

    public static Nodo construirArbol(Map<Character, Integer> frecuencias) {
        PriorityQueue<Nodo> cola = new PriorityQueue<>();

        for (Map.Entry<Character, Integer> entrada : frecuencias.entrySet()) {
            cola.add(new Nodo(entrada.getKey(), entrada.getValue()));
        }
        while (cola.size() > 1) {
            Nodo izq = cola.poll();
            Nodo der = cola.poll();
            Nodo padre = new Nodo('\0', izq.frecuencia + der.frecuencia);
            padre.izquierda = izq;
            padre.derecha = der;
            cola.add(padre);
        }
        return cola.poll();
    }


    public static void generarCodigos(Nodo raiz, String codigo, Map<Character, String> mapaCodigos) {
        if (raiz == null) return;
        if (raiz.caracter != '\0') {
            mapaCodigos.put(raiz.caracter, codigo);
        }
        generarCodigos(raiz.izquierda, codigo + "0", mapaCodigos);
        generarCodigos(raiz.derecha, codigo + "1", mapaCodigos);
    }


    public static String codificar(String texto, Map<Character, String> codigos) {
        StringBuilder sb = new StringBuilder();
        for (char c : texto.toCharArray()) {
            sb.append(codigos.get(c));
        }
        return sb.toString();
    }


    public static String decodificar(String codigoBinario, Nodo raiz) {
        StringBuilder sb = new StringBuilder();
        Nodo actual = raiz;
        for (char bit : codigoBinario.toCharArray()) {
            actual = (bit == '0') ? actual.izquierda : actual.derecha;

            if (actual.izquierda == null && actual.derecha == null) {
                sb.append(actual.caracter);
                actual = raiz;
            }
        }
        return sb.toString();
    }

}