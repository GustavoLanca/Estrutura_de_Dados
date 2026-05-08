package arvore;
import java.util.LinkedList;

public class BArv {
	private ArvNo raiz;
	private ArvNo inserir(ArvNo atual, ArvNo novoNo) {
		if(atual == null) {
			return novoNo;
		} else if (novoNo.valor < atual.valor) {
			atual.esq = inserir(atual.esq, novoNo);
		} else {
			atual.dir = inserir(atual.dir,novoNo);
		}
		return atual;
	}
	
	public void inserirNo(ArvNo novoNo) {
		raiz = inserir(raiz, novoNo);
	}
	
	public void exibir() {
		System.out.println("Exibindo elementos da árvore");
		exibirArvore(raiz);
	}
	
	private void exibirArvore(ArvNo atual) {
		if(atual != null) {
			exibirArvore(atual.esq);
			System.out.println(atual.valor + " | Nivel: " + atual.nivel);
			exibirArvore(atual.dir);
		}
	}
	
	public void preencher() {
		preencherNivel(raiz, 0);
	}
	
	private void preencherNivel(ArvNo atual, int nivel) {
		if(atual != null) {
			atual.nivel = nivel;
			preencherNivel(atual.esq, nivel + 1);
			preencherNivel(atual.dir, nivel + 1);
		}
	}
	
	public int contar() {
		return contarNos(raiz);
	}
	
	public int contarNos(ArvNo atual) {
		if(atual == null) {
			return 0;
		} 
		return 1 + contarNos(atual.esq) + contarNos(atual.dir);
	}
	
	public LinkedList<Integer> antecessores (int valor){
		return buscarAntecessores(raiz, valor);
	}
	
	private LinkedList<Integer> buscarAntecessores(ArvNo atual, int valor){
		if(atual == null) {
			return null;
		}
		
		if(atual.valor == valor) {
			LinkedList<Integer> antecessores = new LinkedList<>();
			antecessores.add(valor);
			return antecessores;
		}
		
		LinkedList <Integer> subEsq = buscarAntecessores(atual.esq, valor);
		if(subEsq != null) {
			subEsq.add(atual.valor);
			return subEsq;
		}
        
        
		LinkedList <Integer> subDir = buscarAntecessores(atual.dir, valor);
        if(subDir != null) {
        	subDir.add(atual.valor);
        	return subDir;
        }
		return null;
    }
	
	public void exibirF() {
		System.out.println("Folhas em ordem crescente: ");
		exibirFolhas(raiz);
	}
	
	private void exibirFolhas(ArvNo atual) {
		if(atual == null) {
			return;
		}
		
		exibirFolhas(atual.esq);
		
		if(atual.esq == null && atual.dir == null) {
			System.out.println(atual.valor);
		}
		
		exibirFolhas(atual.dir);
	}
	
}
