package pctPrincipal;


import java.util.LinkedList;
import java.util.Queue;

public class FIladoRango {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Queue<String> fila = new LinkedList<String>();
	
	   fila.add("Leonardo");
	   fila.add("Thomas");
	   fila.add("Julia Etiene");
	   fila.add("Caio Gabriel");
	   //proximo
	   System.out.println("Proximo da fila: "+ fila.peek());
	   
	   for (String aluno : fila) {
		   System.out.println(aluno);
	   }
	   
	   //remove um aluno
	   String alunoalmocando = fila.poll();
	   System.out.println("almoçando: "+ alunoalmocando);
	   System.out.println("Proximo da fila: "+ fila.peek());
	   
	   
	   
	

	}

}
