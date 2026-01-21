package linkedln;

import java.util.LinkedList;

import java.util.Queue;

public class ExercicioPratico {
	public static void main(String[] args) {

		Queue<String> filaDeEspera = new LinkedList<String>();

		filaDeEspera.add("Bia");
		filaDeEspera.add("Lia");
		filaDeEspera.add("Leo");
		
		int n = 1;

		while(!filaDeEspera.isEmpty()) {
			System.out.println("Atendendo o "+n+++"° cliente: "+filaDeEspera.poll());
			
			
			
			if(!filaDeEspera.isEmpty()) {
				System.out.println("[ Proximo a ser atendido: "+filaDeEspera.peek()+" ]\n");
				System.out.println("Chegando o próximo cliente...");
				
			} else {
				System.out.println("Fila vazia");
			}
			
			
		}
		
	}

}
