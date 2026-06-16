package pctPrincipal;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class CadastroProdutos {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner entrada = new Scanner(System.in);
		
		List<String>produto=new ArrayList<>();
		List<Integer>estoque=new ArrayList<>();
		List<Double>valor=new ArrayList<>();
		
		int option=0;
		
		while(option!=6) {
			System.out.println("Menu de Cadastro de Produtos");
			System.out.println("1- Cadastrar o Produto");
			System.out.println("2- Buscar o Produto");
			System.out.println("3- Listar os Produto");
			System.out.println("4- Remover o Produto");
			System.out.println("5- Total de Produto");
			System.out.println("6- Sair");
			System.out.println("Digite sua opção");
			option=entrada.nextInt();
			entrada.nextLine();
			
			switch (option) {
			case 1:
			    System.out.print("Digite o nome do produto: ");
			    String nome = entrada.nextLine();
			    System.out.print("A qunatidade em estoque: ");
			    int estocar = entrada.nextInt();
			    System.out.println("Valor do Produto");
			    double valores = entrada.nextDouble();

			    entrada.nextLine();

			    produto.add(nome);
			    estoque.add(estocar);
			    valor.add(valores);
			    System.out.println("Produto Cadastrado");
			    break;
			case 2:
			    System.out.println("Digite o produto a ser procurado");
			    String busca = entrada.nextLine();
			    
			    boolean encontrado=false;
			    
			    for(int i=0; i <produto.size();i++) {
			    	if(produto.get(i).equalsIgnoreCase(busca)) {
			    		System.out.println("\n produto encontrado");
			    		System.out.println("Nome: "+ produto.get(i));
			    		System.out.println("Estoque: "+ estoque.get(i));
			    		System.out.println("Valor: "+ valor.get(i));
			    		encontrado = true;
			    		break;
			    	}
			    }
		if(!encontrado) {
			System.out.println("\n produto não encontrado");
			
		}
		break;
			case 3: 
				if (produto.isEmpty()) {
					System.out.println("Lista Vazia");
				}else {
					System.out.println("Lista de produtos");
					for(int i = 0; i< produto.size();i++) {
						System.out.println("---------------------------");
			    		System.out.println("Nome: "+ produto.get(i));
			    		System.out.println("Estoque: "+ estoque.get(i));
			    		System.out.println("Valor: R$"+ valor.get(i));
					}
					}
					break;
				case 4:
						System.out.println("Digite o nome do Produto");
						String remover = entrada.nextLine();
						boolean removido = false;
						for(int i = 0; i <produto.size();i++) {
							if(produto.get(i).equalsIgnoreCase(remover)) {
								produto.remove(i);
								estoque.remove(i);
								valor.remove(i);
								System.out.println("Produto Removido");
								removido = true;
							}
						}
						if(!removido) {
							System.out.println("Produto não encontrado");
						}
						break;
				case 5:
					System.out.println("Total de Produtos listado: " + produto.size());
					break;
				case 6:
					System.out.println("Saindo do Sitema");
					break;
				default:
					System.out.println("Senha invalida");
						
			}
		}
		

		
		entrada.close();

	}
}
	

