public class Main {
    public static void main(String[] args) {

        Perro waza = new Perro("golden retriever",5,"luna");
        Gato waza2 = new Gato(      "julioProfe",500,false);

        waza.HacerSonido();
        waza.MostrarInfo();

        System.out.println("//////////////////////////");

        waza2.HacerSonido();
        waza2.MostrarInfo();


    }
}
