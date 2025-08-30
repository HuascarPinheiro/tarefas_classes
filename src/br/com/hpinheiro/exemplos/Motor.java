package br.com.hpinheiro.exemplos;

public class Motor {
	

//	  Contém informações sobre a potência e o tipo de combustível.
	 
	private int potencia; 
    private String tipoCombustivel; 

    
    public Motor(int potencia, String tipoCombustivel) {
        this.potencia = potencia;
        this.tipoCombustivel = tipoCombustivel;
    }

    public int getPotencia() {
        return potencia;
    }

    public void setPotencia(int potencia) {
        this.potencia = potencia;
    }

    public String getTipoCombustivel() {
        return tipoCombustivel;
    }

    public void setTipoCombustivel(String tipoCombustivel) {
        this.tipoCombustivel = tipoCombustivel;
    }

     String detalhesMotor() {
        return potencia + "cv - " + tipoCombustivel;
    }
}
