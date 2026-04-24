abstract class Veiculo {
    String marca;
    String modelo;

    public Veiculo(String marca, String modelo){
        this.marca = marca;
        this.modelo = modelo;
    }
    abstract void acelerar();

    public void exibirdados(){
        System.out.println("Marca: " + marca + " Modelo: " + modelo);
    }
}
