public class Main {
    public static void main(String[] args) {
        Carro carro = new Carro("Honda", "Civic");
        Moto moto = new Moto("Yamaha", "Xj6");

        carro.acelerar();
        carro.exibirdados();
        moto.acelerar();
        moto.exibirdados();
    }
}
