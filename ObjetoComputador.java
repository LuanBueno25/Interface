package Interface;

public class ObjetoComputador {

	public static void main(String[] args) {
		Computador computadorGamer = new Computador();
		Computador computadorHome = new Computador();
		
		System.out.println("----COMPUTADOR GAMER----");
		computadorGamer.ligar();
		computadorGamer.reiniciar();
		computadorGamer.desligar();
		computadorGamer.carregandoSistema();
		
		System.out.println("----COMPUTADOR HOME----");
		computadorHome.ligar();
		computadorHome.reiniciar();
		computadorHome.desligar();
		computadorHome.carregandoSistema();

	}

}
