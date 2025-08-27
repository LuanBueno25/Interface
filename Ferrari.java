package Interface;

public class Ferrari implements Veiculo{
	
	@Override
	public void ligar() {
		System.out.println("O carro está ligando");
	}
	
	@Override
	public void desligar() {
		System.out.println("O carro está desligado");
	}
	
	@Override
	public void manobrar() {
		System.out.println("O carro está manobrando");
	}
	
	@Override
	public void engatar() {
		System.out.println("O carro está engatado");
	}
	
	@Override
	public void acelerar() {
		System.out.println("O carro está acelerando");
	}
	
	@Override
	public void frear() {
		System.out.println("O carro está freando");
	}
	

}
