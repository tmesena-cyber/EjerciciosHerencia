public abstract class Figura {
    protected String nombre;
    protected String color;

    //Constructores
    public Figura(String nombre, String color){
        this.nombre = nombre;
        this.color = color;
    }

    //Getters
    public String getNombre() {
        return nombre;
    }
    public String getColor() {
        return color;
    }

    //Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setColor(String color) {
        this.color = color;
    }

    //ToString
    public String toString() {
        return "Figura{" +
                "nombre='" + nombre + '\'' +
                ", color='" + color + '\'' +
                '}';
    }

    //Equals
    public boolean equals(Figura figura){
        return nombre.equals(figura.getNombre());
    }

    //Funcionalidad
    abstract public void calcularArea();

    abstract public void calcularPerimetro();
}
