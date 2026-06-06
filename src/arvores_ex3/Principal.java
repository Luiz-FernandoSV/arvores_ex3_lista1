package arvores_ex3;

import br.edu.fateczl.arvore.inteiro.ArvoreInt.ArvoreInt;

public class Principal {

	public static void main(String[] args) {
		ArvoreInt arvore = new ArvoreInt();
		
		int[] vetor = {7, 8, 3, 4, 2, 1, 6, 5};
		
		for(int i : vetor) {
			arvore.insert(i);
		}
		
		try {
			
			System.out.println("Antes da remocao: ");
			
			arvore.prefixSearch();
			System.out.println(" ");
			arvore.infixSearch();
			System.out.println(" ");
			arvore.postfixSearch();
			System.out.println(" ");
			
			System.out.println("Depois da remocao ");
			
			arvore.remove(7);
			arvore.remove(6);
			
			arvore.prefixSearch();
			System.out.println(" ");
			arvore.infixSearch();
			System.out.println(" ");
			arvore.postfixSearch();
			System.out.println(" ");
			
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
