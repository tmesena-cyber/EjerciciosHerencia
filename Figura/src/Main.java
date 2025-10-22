public class Main {
    public static void main(String[] args) {
    Rectangulo rectangulo1 = new Rectangulo("Rectángulo", "rojo", 20, 5);
    Circulo circulo1 = new Circulo("Círculo", "verde", 6);

    rectangulo1.calcularArea();
    rectangulo1.calcularPerimetro();

    circulo1.calcularArea();
    circulo1.calcularPerimetro();
    }
}