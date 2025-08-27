public class Veiculo {
    String marca;
    String modelo;

    public Veiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public void descricao() {
        System.out.println("Veículo: " + marca + " " + modelo);
    }
}
