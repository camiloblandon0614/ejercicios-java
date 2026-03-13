public class Libro {

    // ── ATRIBUTOS PRIVADOS ──
    private String titulo;
    private String autor;
    private int paginas;

    // ── CONSTRUCTOR 1: VACÍO ──
    public Libro() {
        this.titulo = "Desconocido";
        this.autor = "Anónimo";
        this.paginas = 0;
    }

    // ── CONSTRUCTOR 2: TÍTULO Y AUTOR ──
    public Libro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
        this.paginas = 0;
    }

    // ── CONSTRUCTOR 3: COMPLETO ──
    public Libro(String titulo, String autor, int paginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.paginas = paginas;
    }

    // ── MÉTODO mostrarDetalles() ──
    public void mostrarDetalles() {
        System.out.println("Libro: " + titulo +
                           " | Autor: " + autor +
                           " | Páginas: " + paginas);
    }

}