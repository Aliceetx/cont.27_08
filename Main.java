public ass Main {
    public static void main(String[] args) {
       
        Veiculo carro = new Carro("mitsubishi", "Subaru", 4);
        Veiculo caminhao = new Caminhao("Kenworth", "W990", 40.5);
        Veiculo veiculoGenerico = new Veiculo("BMW", "S1000rr");

        Veiculo[] frota = {carro, caminhao, veiculoGenerico};

        for (Veiculo v : frota) {
            v.descricao();
        }
    }
}cl