package Interface;

public class Cadeira implements Assento{
	
	@Override
	public void levantar() {
		System.out.println("A cadeira está levantada");
	}
	
	@Override
	public void pendurar() {
		System.out.println("A cadeira está pendurada");
	}
	
	@Override
	public void quantidadePeso() {
		System.out.println("A cadeira aguenta 100kg");
	}

}
