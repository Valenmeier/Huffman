import java.util.*;

public class Main {
    public static void main(String[] args) {
        String texto;
        Scanner teclado = new Scanner(System.in);

        System.out.println("Ingresé su texto:");
        texto = teclado.nextLine();

        Map<Character, Integer> frecuencias = new HashMap<>();
        for (char c : texto.toCharArray()) {
            frecuencias.put(c, frecuencias.getOrDefault(c, 0) + 1);
        }

        Nodo raiz = Huffman.construirArbol(frecuencias);

        Map<Character, String> codigos = new HashMap<>();
        Huffman.generarCodigos(raiz, "", codigos);

        System.out.println("Códigos Huffman:");
        for (var e : codigos.entrySet()) {
            System.out.println(e.getKey() + " : " + e.getValue());
        }

        String codificado = Huffman.codificar(texto, codigos);
        System.out.println("\nTexto codificado: " + codificado);

        String decodificado = Huffman.decodificar(codificado, raiz);
        System.out.println("Texto decodificado: " + decodificado);
    }
}
