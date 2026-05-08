package Lista;

public class Lista {
	No inicio;
	No fim;
	
	public void addInicio(Object val) {
		No novo = new No(val);
		if(inicio == null) {
			inicio = fim = novo;
		} else {
			novo.proximo = inicio;
			inicio.anterior = novo;
			inicio = novo;
		}
		
	}
	
	public void addFinal(Object val) {
		No novo = new No(val);
		if(inicio == null) {
			inicio = fim = novo;
		} else {
			fim.proximo = novo;
			novo.anterior = fim;
			fim = novo;
		}
	}
	
	public void remover(Object valor) {
		No aux = inicio;
		
		while(aux != null) {
			if(aux.val.equals(valor)) {
				if(aux == inicio) {
					inicio = aux.proximo;
					if(inicio != null) {
						inicio.anterior = null;
					} else {
						fim = null;
					}
				} else if(aux == fim) {
					fim = aux.anterior;
					fim.proximo = null;
				} else {
					aux.anterior.proximo = aux.proximo;
					aux.proximo.anterior = aux.anterior;
				}
				
				return;
			}
			aux = aux.proximo;
		}
		
		System.out.println("elemento não encontrado");
	}
	
	public void imprimirFrente() {
		No aux = inicio;
		while(aux != null) {
			System.out.println(aux.val);
			aux = aux.proximo;
		}
	}
	
	public void imprimirTras() {
		No aux = fim;
		while(aux != null) {
			System.out.println(aux.val);
			aux = aux.anterior;
		}
	}
	
	public void ordenar() {
	    if (inicio == null) return;

	    No aux = inicio.proximo;

	    while (aux != null) {
	        No proximo = aux.proximo;
	        No temp = aux.anterior;

	        if (aux.anterior != null) {
	        	aux.anterior.proximo = aux.proximo;
	        }
	        if (aux.proximo != null) {
	        	aux.proximo.anterior = aux.anterior;
	        }
	        if (aux == fim) {
	            fim = aux.anterior;
	        }

	        while (temp != null && ((Comparable) aux.val).compareTo(temp.val) < 0) {
	            temp = temp.anterior;
	        }

	        if (temp == null) {
	            aux.proximo = inicio;
	            inicio.anterior = aux;
	            inicio = aux;
	            aux.anterior = null;
	        } else {
	            aux.proximo = temp.proximo;
	            if (temp.proximo != null) {
	                temp.proximo.anterior = aux;
	            } else {
	                fim = aux;
	            }
	            temp.proximo = aux;
	            aux.anterior = temp;
	        }

	        aux = proximo;
	    }
	}
}
