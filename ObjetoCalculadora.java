package Interface;

public class ObjetoCalculadora {

	public static void main(String[] args) {
		Calculadora objetocalculadora = new Calculadora();
		
		System.out.println(objetocalculadora.somar(5, 5));
		System.out.println(objetocalculadora.sub(5, 5));
		System.out.println(objetocalculadora.mult(5, 5));
		System.out.println(objetocalculadora.div(5, 5));
		System.out.println(objetocalculadora.exp(5, 5));

	}

}
