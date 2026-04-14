public class Gato extends Mascota {
    private boolean EsDeInterior;

    public Gato(String nombre, int edad, boolean EsDeInterior) {
        super(edad,nombre);
        this.EsDeInterior = EsDeInterior;
    }



    public void HacerSonido () {
        System.out.println("Miau");
    }

    public void MostrarInfo () {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Es de interior?: " + EsDeInterior);
    }

}
