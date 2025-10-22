public class Gato extends Animal {
    private String raza;

    //Constructores
    public Gato(String nombre, byte edad, String color, String raza) {
        super(nombre, edad, color);
        this.raza = raza;
    }

    //Funcionalidad
    public void hacerSonido(){
        super.hacerSonido();
        System.out.println("El gato hace miau.");
    }

}
