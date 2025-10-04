public class Elemento {
    private int codigo;
    private String nombre;
    private String mensaje;

    public Elemento(int codigo, String nombre, String mensaje) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.mensaje = mensaje;
    }

    @Override
    public String toString() {
        return "Elemento:" +
                "\ncodigo: " + codigo +
                "\nnombre: " + nombre +
                "\nmensaje: " + mensaje + "\n";
    }
}
