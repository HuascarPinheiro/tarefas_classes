package br.com.hpinheiro.exemplos;

public class Carro {
	
	 private String modelo;
	    private String cor;
	    private Motor motor;
	    private Pessoa dono;
	    private boolean ligado;

	    public Carro(String modelo, String cor, Motor motor, Pessoa dono) {
	        this.modelo = modelo;
	        this.cor = cor;
	        this.motor = motor;
	        this.dono = dono;
	        this.ligado = false;
	    }

	    public String getModelo() {
	        return modelo;
	    }

	    public String getCor() {
	        return cor;
	    }

	    public Motor getMotor() {
	        return motor;
	    }

	    public Pessoa getDono() {
	        return dono;
	    }

	    
	      // Liga o carro, alterando o estado para "ligado".
	     
	    public void ligar() {
	        ligado = true;
	        System.out.println(modelo + " foi ligado.");
	    }

	      // Desliga o carro, alterando o estado para "desligado".
	    
	    public void desligar() {
	        ligado = false;
	        System.out.println(modelo + " foi desligado.");
	    }

	    
//	      Exibe um resumo das informações do carro.
//	      @return String com detalhes do modelo, cor, motor e dono.
	    
	    public String detalhesCarro() {
	        return "Modelo: " + modelo +
	               ", Cor: " + cor +
	               ", Motor: " + motor.detalhesMotor() +
	               ", Dono: " + dono.apresentar();
	    }
	}

