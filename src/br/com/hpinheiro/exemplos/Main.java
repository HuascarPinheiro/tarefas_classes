package br.com.hpinheiro.exemplos;

public class Main {
	public static void main(String[] args) {
        Motor motor = new Motor(150, "Gasolina");
        Pessoa dono = new Pessoa("Huascar Pinheiro", 25);

        Carro carro = new Carro("Toyota Corolla", "Preto", motor, dono);

        System.out.println(carro.detalhesCarro());
        carro.ligar();
        carro.desligar();
    }
}

//  Saida esperada:
//		Modelo: Toyota Corolla, Cor: Preto, Motor: 150cv - Gasolina, Dono: Huascar Pinheiro (25 anos)
//		Toyota Corolla foi ligado.
//		Toyota Corolla foi desligado.