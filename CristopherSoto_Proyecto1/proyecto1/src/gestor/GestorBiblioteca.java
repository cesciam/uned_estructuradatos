package gestor;

import modelo.Libro;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;

/**
 * Capa de lógica de negocio.
 * Maneja el ArrayList<Libro> central y expone operaciones al resto del sistema.
 * La UI nunca toca la colección directamente.
 */
public class GestorBiblioteca {

    private final ArrayList<Libro> libros = new ArrayList<>();
    private int nextId = 1;

    // ══════════════════════════════════════════════════════════════════════════
    // REGISTRO
    // ══════════════════════════════════════════════════════════════════════════

    /**
     * Crea y almacena un nuevo libro. Asigna el ID automáticamente.
     * @return el libro creado (con su ID asignado)
     */
    public Libro registrarLibro(String titulo, String autor,
                                LocalDate fecha, String biblioteca) {
        Libro l = new Libro(nextId++, titulo, autor, fecha, biblioteca);
        libros.add(l);
        return l;
    }

    // ══════════════════════════════════════════════════════════════════════════
    // LISTADO
    // ══════════════════════════════════════════════════════════════════════════

    /**
     * Devuelve una copia del listado completo usando Iterator,
     * tal como lo exige el requerimiento 2.
     */
    public ArrayList<Libro> obtenerTodos() {
        ArrayList<Libro> copia = new ArrayList<>();
        Iterator<Libro> it = libros.iterator();
        while (it.hasNext()) copia.add(it.next());
        return copia;
    }

    // ══════════════════════════════════════════════════════════════════════════
    // BÚSQUEDA
    // ══════════════════════════════════════════════════════════════════════════

    /**
     * Búsqueda por coincidencia parcial, sin distinguir mayúsculas/minúsculas.
     * @param query fragmento del nombre de la biblioteca
     * @return lista de libros cuya biblioteca contiene el query
     */
    public ArrayList<Libro> buscarPorBiblioteca(String query) {
        ArrayList<Libro> resultado = new ArrayList<>();
        String q = query.toLowerCase();
        for (Libro l : libros) {
            if (l.getBiblioteca().toLowerCase().contains(q)) {
                resultado.add(l);
            }
        }
        return resultado;
    }

    // ══════════════════════════════════════════════════════════════════════════
    // EDICIÓN
    // ══════════════════════════════════════════════════════════════════════════

    /**
     * Actualiza el mismo objeto Libro dentro del ArrayList.
     * El ID nunca cambia. No crea registros nuevos.
     */
    public void editarLibro(Libro libro, String titulo, String autor,
                            LocalDate fecha, String biblioteca) {
        libro.setTitulo(titulo);
        libro.setAutor(autor);
        libro.setFechaPublicacion(fecha);
        libro.setBiblioteca(biblioteca);
    }

    // ══════════════════════════════════════════════════════════════════════════
    // BIBLIOTECAS ÚNICAS (para panel de invertidas)
    // ══════════════════════════════════════════════════════════════════════════

    /**
     * Devuelve los nombres de biblioteca sin repetir.
     * Case-insensitive; en caso de duplicado conserva la primera ocurrencia.
     */
    public ArrayList<String> obtenerBibliotecasUnicas() {
        ArrayList<String> unicas = new ArrayList<>();
        for (Libro l : libros) {
            String bib = l.getBiblioteca();
            boolean existe = false;
            for (String u : unicas) {
                if (u.equalsIgnoreCase(bib)) { existe = true; break; }
            }
            if (!existe) unicas.add(bib);
        }
        return unicas;
    }

    // ══════════════════════════════════════════════════════════════════════════
    // ORDENAMIENTO
    // ══════════════════════════════════════════════════════════════════════════

    /** Devuelve una copia ordenada ascendente (Insertion Sort). */
    public ArrayList<Libro> ordenarAscendente() {
        ArrayList<Libro> copia = new ArrayList<>(libros);
        AlgoritmosOrdenamiento.insertionSortAscendente(copia);
        return copia;
    }

    /** Devuelve una copia ordenada descendente (Merge Sort). */
    public ArrayList<Libro> ordenarDescendente() {
        ArrayList<Libro> copia = new ArrayList<>(libros);
        AlgoritmosOrdenamiento.mergeSortDescendente(copia, 0, copia.size() - 1);
        return copia;
    }

    // ══════════════════════════════════════════════════════════════════════════
    // RECURSIVIDAD
    // ══════════════════════════════════════════════════════════════════════════

    /**
     * Invierte un String de forma recursiva.
     * Caso base  : cadena vacía o de un solo carácter → se retorna tal cual.
     * Paso recurs: último carácter + invertir(subcadena sin último carácter).
     *
     * RESTRICCIÓN: no usa StringBuilder.reverse(), ciclos ni métodos equivalentes.
     */
    public static String invertirRecursivo(String texto) {
        if (texto == null || texto.length() <= 1) return texto;
        return texto.charAt(texto.length() - 1)
               + invertirRecursivo(texto.substring(0, texto.length() - 1));
    }

    // ══════════════════════════════════════════════════════════════════════════
    // DATOS DE DEMOSTRACIÓN
    // ══════════════════════════════════════════════════════════════════════════

    /** Precarga libros de ejemplo para facilitar las pruebas. */
    public void cargarDemostracion() {
        registrarLibro("Cien años de soledad",   "Gabriel García Márquez",
                       LocalDate.of(1967, 6, 5),   "Biblioteca Nacional");
        registrarLibro("Don Quijote de la Mancha", "Miguel de Cervantes",
                       LocalDate.of(1605, 1, 16),  "Biblioteca Central");
        registrarLibro("El Principito",            "Antoine de Saint-Exupéry",
                       LocalDate.of(1943, 4, 6),   "Biblioteca Central");
        registrarLibro("1984",                     "George Orwell",
                       LocalDate.of(1949, 6, 8),   "Central Park Library");
        registrarLibro("Brave New World",          "Aldous Huxley",
                       LocalDate.of(1932, 8, 1),   "British Library");
        registrarLibro("Ficciones",                "Jorge Luis Borges",
                       LocalDate.of(1944, 1, 1),   "Biblioteca Nacional");
    }

    /** Cantidad total de libros registrados. */
    public int totalLibros() { return libros.size(); }
}
