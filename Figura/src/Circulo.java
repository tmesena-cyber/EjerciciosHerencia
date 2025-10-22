public class Circulo extends Figura {
    //Atributos
    private double radio;

    //Constructores
    public Circulo(String nombre, String color, double radio) {
        super(nombre, color);
        this.radio = radio;
    }

    //Getters
    public double getRadio() {
        return radio;
    }

    //Setters
    public void setRadio(double radio) {
        this.radio = radio;
    }

    //ToString
    public String toString() {
        return "Circulo{" +
                "radio=" + radio +
                ", nombre='" + nombre + '\'' +
                ", color='" + color + '\'' +
                '}';
    }

    //Equals
    public boolean equals(Circulo circulo){
        return radio == circulo.getRadio() &&
                nombre.equals(getNombre());
    }

    //Funcionalidad
    public void calcularArea(){
        double area = getRadio() * 3.14;
        System.out.println("El area de su " + getNombre() + " es: " + area + "\n");
    }
    public void calcularPerimetro(){
        double perimetro = (getRadio() * 2) * 3.14;
        System.out.println("El perimetro de su " + getNombre() + " es: " + perimetro + "\n");
    }
}
