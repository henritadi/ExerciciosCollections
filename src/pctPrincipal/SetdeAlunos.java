package pctPrincipal;

import java.util.HashSet;
import java.util.Set;

public class SetdeAlunos {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	Set<String> listaalunos = new HashSet<String>();
	
	//inserção de aluno
	listaalunos.add("jose");
	listaalunos.add("Arthur");
	listaalunos.add("Beatriz");
	listaalunos.add("jose");
	//percorrendo set
	for(String alunos :listaalunos) {
		System.out.println("Aluno: "+ alunos);
	}
	
	//remover elementos
	listaalunos.remove("jose");
	listaalunos.add("juliana");
	for(String alunos :listaalunos) {
		System.out.println("Aluno: "+ alunos); 
		}
	System.out.println("Quantidade de alunos na lista "+ listaalunos.size());
	
	if(listaalunos.contains("Beatriz")) {
		System.out.println("presente na lista");
	}else {
		System.out.println("nome não encontrado");
	}

	}

}
