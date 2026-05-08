package Lista;

public class Main {
	
	public static void main(String[] args) {
		Lista lista = new Lista();
		lista.addInicio(1);
		lista.addFinal(5);
		lista.addFinal(4);
		lista.addFinal(0);
		lista.imprimirFrente();
		lista.imprimirTras();
		lista.ordenar();
		lista.imprimirFrente();
		lista.remover(1);
		lista.imprimirFrente();
	}
}
