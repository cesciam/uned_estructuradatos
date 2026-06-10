package modelo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Libro {

    public static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private int id;
    private String titulo;
    private String autor;
    private LocalDate fechaPublicacion;
    private String biblioteca;

    public Libro(int id, String titulo, String autor, LocalDate fechaPublicacion, String biblioteca) {
        this.id               = id;
        this.titulo           = titulo;
        this.autor            = autor;
        this.fechaPublicacion = fechaPublicacion;
        this.biblioteca       = biblioteca;
    }

    // ── Getters ───────────────────────────────────────────────────────────────
    public int       getId()               { return id; }
    public String    getTitulo()           { return titulo; }
    public String    getAutor()            { return autor; }
    public LocalDate getFechaPublicacion() { return fechaPublicacion; }
    public String    getBiblioteca()       { return biblioteca; }

    // ── Setters (el ID nunca se expone para edición) ───────────────────────────
    public void setTitulo(String titulo)                     { this.titulo           = titulo; }
    public void setAutor(String autor)                       { this.autor            = autor; }
    public void setFechaPublicacion(LocalDate fecha)         { this.fechaPublicacion = fecha; }
    public void setBiblioteca(String biblioteca)             { this.biblioteca       = biblioteca; }

    /** Fecha formateada como dd/MM/yyyy para mostrar en la UI. */
    public String getFechaStr() {
        return fechaPublicacion.format(FORMATTER);
    }
}
