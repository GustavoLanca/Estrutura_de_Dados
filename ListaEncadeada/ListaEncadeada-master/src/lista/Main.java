package lista;

public class Main {

	public static void main(String[] args) {
		Lista lista = new Lista();
		lista.addInicio(2);
		lista.addFinal(3);
		lista.addInicio(1);
		// lista.remover(1);
		lista.imprimir();
		lista.inverter();
		lista.imprimir();
	}

}
