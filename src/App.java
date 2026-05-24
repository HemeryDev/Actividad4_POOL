public class App {

    public static void main(String[] args) throws Exception {

        Product producto1 = new Product("YAMAHA", "FZ25", 2026, "AB123I", "Azul", 250.0, true);
        System.out.println(producto1.toString());

        Product producto2 = new Product();
        System.out.println(producto2.toString());

        producto1.setColor("Morado");
        System.out.println(producto1.getColor());
        System.out.println(producto1.getMarca());

        producto2.setMarca("HONDA");
        System.out.println(producto2.getMarca());
        System.out.println();
    }

}
