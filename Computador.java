package Interface;

public class Computador implements Eletronico {

	@Override
	public void ligar() {
		System.out.println("O computador está ligando");
	}

	@Override
	public void reiniciar() {
		System.out.println("O computador está reiniciando");
	}

	@Override
	public void desligar() {
		System.out.println("O computador está deligado");
	}

	@Override
	public void carregandoSistema() {
		System.out.println("O computador está carregando");
	}

}
