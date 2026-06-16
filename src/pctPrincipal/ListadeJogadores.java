package pctPrincipal;

import java.util.ArrayList;
import java.util.List;


public class ListadeJogadores {

	public static void main(String[] args) {
		
		// Criando lista ctrl shift O
		List<String> jogadores = new ArrayList<>();
		
		//inserir dados na lista
		jogadores.add("Neymar");
		jogadores.add("Endrick");
		jogadores.add("Viny Jr");
		//exibir um item da lista
		//exibindo um por um
		System.out.println("Quem é o primeiro da lista: " + jogadores.get(0));
		System.out.println("Quem é o segundo da lista: " + jogadores.get(1));
		System.out.println("Quem é o terceiro da lista: " + jogadores.get(2));
		//exibindo todos
		System.out.println("tamanho da lista "+jogadores);
		//exibindo tamanho da lista
		System.out.println("tamanho da lista "+jogadores.size());
		//percorrendo a lista com for
		for(int i = 0; i<jogadores.size(); i ++) {
			System.out.println("jogadores:  "+jogadores.get(i));
		}
		System.out.println("usando for each");
		//usando for-each
		for(String jogador: jogadores) {
			System.out.println("Jogador "+jogador);
		}
		System.out.println("Removendo O jogadore Viny Junior");
		//removendo um jogador
		jogadores.remove("Viny Jr");
		//Exibindo denovo
		for(String jogador: jogadores) {
			System.out.println("Jogador "+jogador);
		}
		jogadores.add("Caio");
		for(int i = 0; i<jogadores.size();i++) {
			System.out.println("jogador  "+jogadores.get(i)+"posição: "+i);
			
			
		}
			
		
		

	}

}
