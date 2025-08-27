public class Carro extends Veiculo {
    int portas;

    public Carro(String marca, String modelo, int portas) {
        super(marca, modelo);
        this.portas = portas;
    }

    @Override
    public void descricao() {
        System.out.println("Carro: " + marca + " " + modelo + " com " + portas + " portas");
    }
}
