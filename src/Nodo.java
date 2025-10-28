public class Nodo implements Comparable<Nodo> {
    char caracter;
    int frecuencia;
    Nodo izquierda, derecha;

    public Nodo(char caracter, int frecuencia) {
        this.caracter = caracter;
        this.frecuencia = frecuencia;
    }

    public int compareTo(Nodo otro) {
        return this.frecuencia - otro.frecuencia;
    }
}
