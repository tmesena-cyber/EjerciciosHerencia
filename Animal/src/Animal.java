public class Animal {
    protected String nombre;
    protected byte edad;
    protected String color;

    //Constructores
    public Animal(String nombre, byte edad, String color) {
        this.nombre = nombre;
        this.edad = edad;
        this.color = color;
    }

    //Funcionalidad
    public void hacerSonido(){
        System.out.println("El animal hace un sonido.");
        }

}
