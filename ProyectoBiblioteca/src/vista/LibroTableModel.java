package vista;

import modelo.Libro;
import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;

/**
 * TableModel genérico para mostrar listas de Libro en cualquier JTable.
 */
public class LibroTableModel extends AbstractTableModel {

    private static final String[] COLUMNAS = {"ID", "Título", "Autor", "Fecha publicación", "Biblioteca"};
    private ArrayList<Libro> datos;

    public LibroTableModel(ArrayList<Libro> datos) {
        this.datos = datos;
    }

    public void setDatos(ArrayList<Libro> datos) {
        this.datos = datos;
        fireTableDataChanged();
    }

    @Override public int    getRowCount()                  { return datos.size(); }
    @Override public int    getColumnCount()               { return COLUMNAS.length; }
    @Override public String getColumnName(int col)        { return COLUMNAS[col]; }
    @Override public boolean isCellEditable(int r, int c) { return false; }

    @Override
    public Object getValueAt(int row, int col) {
        Libro l = datos.get(row);
        switch (col) {
            case 0: return l.getId();
            case 1: return l.getTitulo();
            case 2: return l.getAutor();
            case 3: return l.getFechaStr();
            case 4: return l.getBiblioteca();
            default: return null;
        }
    }

    /** Acceso directo al objeto Libro de una fila (para edición). */
    public Libro getLibroAt(int row) { return datos.get(row); }
}
