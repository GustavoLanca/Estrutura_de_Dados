package lista;

public class Lista {
	No inicio;
	
	public void addInicio(Object val) {
		No novo = new No(val);
		novo.proximo = inicio;
		inicio = novo;
	}
	
	public void addFinal (Object val) {
		No novo = new No(val);
		if(inicio == null) {
			inicio = novo;
		} else {
			No aux = inicio;
			while(aux.proximo != null) {
				aux = aux.proximo;	
			}
			aux.proximo = novo;
		}
	}
	
	public void remover(int index) {
		if(inicio == null) {
			return;
		}
		
		if(index == 0) {
			inicio = inicio.proximo;
			return;
		}
		
		No pos = inicio;
		int aux = 0;
		while (pos != null && aux < index - 1) {
			pos = pos.proximo;
			aux++;
		}
		
		if(pos == null || pos.proximo == null) {
			return;
		}
		
		pos.proximo = pos.proximo.proximo;
	}
	
	public void imprimir() {
		No aux = inicio;
		while(aux != null) {
			System.out.println(aux.val);
			aux = aux.proximo;
		}
	}
	
	public void inverter() {
		No ant = null;
		No aux = inicio;
		No prox = null;
		
		while(aux != null) {
			prox = aux.proximo;
			aux.proximo = ant;
			ant = aux;
			aux = prox;
		}
		
		inicio = ant;
	}
	
	public boolean ciclo() {
		No i = inicio;
		No j = inicio;
		
		while(i != null && j != null) {
			i = i.proximo;
			j = j.proximo.proximo;
			
			if(i == j) {
				return true;
			}
		}
		
		return false;
	}
}
