package arvore;

public class ArvNo {
	int valor;
	int nivel;
	ArvNo esq, dir;
	
	public ArvNo(int valor) {
		this.nivel = 0;
		this.valor = valor;
		esq = dir = null;
	}
}
