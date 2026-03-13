public class Estudiante {
  

    // Atributos privados
    private String nombre;
    private int edad;
    private double promedio;

    // Constructor vacío
    public Estudiante() {
        nombre = "";
        edad = 0;
        promedio = 0.0;
    }

    // Constructor completo
    public Estudiante(String nombre, int edad, double promedio) {
        this.nombre = nombre;
        setEdad(edad); // usamos el setter para validar
        this.promedio = promedio;
    }

    // Getter y Setter nombre
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Getter y Setter edad
    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if (edad > 0) {
            this.edad = edad;
        } else {
            System.out.println("Error: la edad debe ser mayor a 0");
        }
    }

    // Getter y Setter promedio
    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }

    // Método para saber si aprobó
    public boolean haAprobado() {
        return promedio >= 3.0;
    }

    // Método para mostrar información
    public void mostrarInfo() {

        String estado;

        if (haAprobado()) {
            estado = "APROBADO";
        } else {
            estado = "REPROBADO";
        }

        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Promedio: " + promedio);
        System.out.println("Estado: " + estado);
    }
  
}
