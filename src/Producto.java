public abstract class Producto {
    protected String codigo;
    protected String nombre;
    protected double precioBase;

    public Producto(String codigo, String nombre, double precioBase) {
        if (codigo.isBlank() || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre o codigo vacios");
        }
        if (precioBase < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioBase = precioBase;
    }

    public abstract double calcularPrecioFinal();

    @Override
    public String toString() {
        return  "\n--------------|| PRODUCTO ||--------------\n" +
                "Código       : " + codigo + "\n" +
                "Nombre       : " + nombre + "\n" +
                "Precio Base  : " + precioBase + "\n" +
                "Precio Final : " + calcularPrecioFinal() + "\n";
    }
}
