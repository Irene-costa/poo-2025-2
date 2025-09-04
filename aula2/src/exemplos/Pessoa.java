package exemplos;

public class Pessoa {
    private String nome;
	private double peso, altura;
	
	public void setNome ( String nome) {
	this.nome = nome;
	
}

//método para retorno de atributo
	private double calcularIMC() {
		return peso / altura * altura;
		//encapsulamento
	}
	
	public double getPeso() {
		return peso;
	}

	public void setPeso(double peso) {
		if(peso <= 0) {
		System.out.println("peso inválido");
	}else {
		this.peso = peso; 
		
	}
	}
	public double getAltura() {
		return altura;
	}

	public void setAltura(double altura) {
		this.altura = altura;
	}

	public String getNome() {
		return nome;
	}

	public String resultado () {
		if (calcularIMC() <18.5){
			return "Abaixo do Peso";
		}else if (calcularIMC () <= 24.9) {
			return "Peso ideal";
		}else {
			return "Acima do Peso";
			
			
		}
	
		

	}

}
