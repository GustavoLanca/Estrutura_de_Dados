package arvore;

import java.util.LinkedList;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		BArv arvore = new BArv();
		arvore.inserirNo(new ArvNo(14));
		arvore.inserirNo(new ArvNo(16));
		arvore.inserirNo(new ArvNo(12));
		arvore.inserirNo(new ArvNo(11));
		arvore.inserirNo(new ArvNo(17));
		arvore.inserirNo(new ArvNo(15));
		arvore.inserirNo(new ArvNo(10));
		arvore.inserirNo(new ArvNo(13));
		
		/* arvore.preencher();
		arvore.exibir(); */ // Ex.1

		// System.out.println("Numero de nos: " + arvore.contar()); // Ex.2
		
		/* Scanner sc = new Scanner(System.in);
		int valor = sc.nextInt();
		sc.close();
		LinkedList<Integer> antecessores = arvore.antecessores(valor);
		if (antecessores != null) {
            System.out.println("Caminho: ");
            for (int x : antecessores) {
                System.out.println(x);
            }
        } else {
            System.out.println("Valor não encontrado");
        } */ // Ex.3
		
		// arvore.exibirF(); // Ex.3
		
	}

}