public class Rectangulo extends Figura{
    private double largo;
    private double ancho;

    //Constructores
    public Rectangulo(String nombre, String color, double largo, double ancho) {
        super(nombre, color);
        this.largo = largo;
        this.ancho = ancho;
    }

    //Métodos
        //Getters
    public double getLargo() {
        return largo;
    }
    public double getAncho() {
        return ancho;
    }

        //Setters
    public void setLargo(double largo) {
        this.largo = largo;
    }
    public void setAncho(double ancho) {
        this.ancho = ancho;
    }
        //ToString

    public String toString() {
        return "Rectangulo{" +
                "largo=" + largo +
                ", ancho=" + ancho +
                ", nombre='" + nombre + '\'' +
                ", color='" + color + '\'' +
                '}';
    }

    //Equals
    public boolean equals(Rectangulo rec){
        return largo == rec.getLargo() &&
                ancho == rec.getAncho() &&
                nombre.equals(rec.getNombre());
    }

    //Funcionalidad
    public void calcularArea(){
        double area = getAncho() * getLargo();
        System.out.println("El area de su " + getNombre() + " es: " + area + "\n");
    }
    public void calcularPerimetro(){
        double perimetro = (getLargo() * 2) + (getAncho() * 2);
        System.out.println("El perimetro de su " + getNombre() + " es: " + perimetro + "\n");
    }
}
