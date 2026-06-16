package pctPrincipal;

import java.util.HashMap;
import java.util.Map;

public class MapadeEstoque {

	public static void main(String[] args) {
		//imporetando a Map
		Map<String, Integer> estoque = new HashMap<String, Integer>();
		
		//inserção
		estoque.put("Body Splesh", 50);
		estoque.put("Carmed", 20);
		estoque.put("Glowy", 10);
		
		System.out.println("Quantidade de um produto: "+estoque.get("Body Splesh"));
		
		//Atualização de um valor
		
		estoque.replace("Glowy", 20);
		System.out.println("quantidade de um produto: "+estoque.get(("glowy")));
		
		//remoção
		estoque.remove("Carmed");
		//percorrendo meu map com função lambda -> (forEach)
		estoque.forEach((produto,quantidade)-> System.out.println(produto + "->" + quantidade));
		//Verificar se existe uma determinada chave
		String chave = "Body Splash";
		if(estoque.containsKey(chave)) {
			System.out.println("sim existe o produto");
			System.out.println("qtd estoque: "+estoque.get("Body Splesh"));
		}else {
			System.out.println("Produto não encontrado");
		}
		}
		
	
		
		

	}


