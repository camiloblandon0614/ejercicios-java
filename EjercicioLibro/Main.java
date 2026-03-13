public class Main {
  public static void main(String[] args) {

        // Constructor vacío
        Libro l1 = new Libro();
        l1.mostrarDetalles();

        // Constructor con título y autor
        Libro l2 = new Libro("Harry Potter", "J.K. Rowling");
        l2.mostrarDetalles();

        // Constructor completo
        Libro l3 = new Libro("El Señor de los Anillos", "J.R.R. Tolkien", 1200);
        l3.mostrarDetalles();
    }
}  

    
