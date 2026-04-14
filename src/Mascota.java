public class Mascota {
    protected int edad;
    protected String nombre;

    public Mascota(int edad, String nombre) {
        this.edad = edad;
        this.nombre = nombre;
    }

    public void HacerSonido() {
        System.out.println("(Hacer sonido)");
    }

    public void MostrarInfo () {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
    }

}
