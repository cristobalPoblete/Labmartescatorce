public class Perro extends Mascota {
    private String raza;

    public Perro(String raza, int edad, String nombre) {
        super(edad,nombre);
        this.raza = raza;
    }

    public void HacerSonido () {
        System.out.println("guau");
    }

    public void MostrarInfo () {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
    }
}
