public class Caminhao extends Veiculo {
    double capacidadeTon;

    public Caminhao(String marca, String modelo, double capacidadeTon) {
        super(marca, modelo);
        this.capacidadeTon = capacidadeTon;
    }

    @Override
    public void descricao() {
        System.out.println("Caminhão: " + marca + " " + modelo + " com capacidade de " + capacidadeTon + " toneladas");
    }
}