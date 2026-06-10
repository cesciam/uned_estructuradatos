package gestor;

import modelo.Libro;
import java.util.ArrayList;

/**
 * Implementaciones manuales de Insertion Sort (ascendente) y Merge Sort (descendente).
 * Criterio primario : Biblioteca (case-insensitive)
 * Criterio secundario: Fecha de publicación
 *
 * RESTRICCIÓN: no se usa Collections.sort(), List.sort(), stream().sorted()
 *              ni ningún método preconstruido de ordenamiento.
 */
public class AlgoritmosOrdenamiento {

    // ══════════════════════════════════════════════════════════════════════════
    // INSERTION SORT — ascendente
    // ══════════════════════════════════════════════════════════════════════════
    public static void insertionSortAscendente(ArrayList<Libro> lista) {
        int n = lista.size();
        for (int i = 1; i < n; i++) {
            Libro llave = lista.get(i);
            int j = i - 1;
            while (j >= 0 && compararAsc(lista.get(j), llave) > 0) {
                lista.set(j + 1, lista.get(j));
                j--;
            }
            lista.set(j + 1, llave);
        }
    }

    private static int compararAsc(Libro a, Libro b) {
        int cmp = a.getBiblioteca().compareToIgnoreCase(b.getBiblioteca());
        if (cmp != 0) return cmp;
        return a.getFechaPublicacion().compareTo(b.getFechaPublicacion());
    }

    // ══════════════════════════════════════════════════════════════════════════
    // MERGE SORT — descendente
    // ══════════════════════════════════════════════════════════════════════════
    public static void mergeSortDescendente(ArrayList<Libro> lista, int izq, int der) {
        if (izq < der) {
            int mid = (izq + der) / 2;
            mergeSortDescendente(lista, izq, mid);
            mergeSortDescendente(lista, mid + 1, der);
            merge(lista, izq, mid, der);
        }
    }

    private static void merge(ArrayList<Libro> lista, int izq, int mid, int der) {
        ArrayList<Libro> left  = new ArrayList<>();
        ArrayList<Libro> right = new ArrayList<>();

        for (int i = izq; i <= mid; i++) left.add(lista.get(i));
        for (int i = mid + 1; i <= der; i++) right.add(lista.get(i));

        int i = 0, j = 0, k = izq;
        while (i < left.size() && j < right.size()) {
            if (compararDesc(left.get(i), right.get(j)) <= 0) {
                lista.set(k++, left.get(i++));
            } else {
                lista.set(k++, right.get(j++));
            }
        }
        while (i < left.size())  lista.set(k++, left.get(i++));
        while (j < right.size()) lista.set(k++, right.get(j++));
    }

    private static int compararDesc(Libro a, Libro b) {
        int cmp = b.getBiblioteca().compareToIgnoreCase(a.getBiblioteca());
        if (cmp != 0) return cmp;
        return b.getFechaPublicacion().compareTo(a.getFechaPublicacion());
    }
}
