package empresa;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		
		 int opcao = -999; // utilização da variavel para iniciar o loop
		 int tipoMoeda;
		 double valor;
		 
		 // criação de um ponteiro para referência de classe. 
		 Moeda moeda;

		 Scanner scanner = new Scanner(System.in);
		 Cofrinho cofrinho = new Cofrinho();
		 
		 System.out.println("===== Seja Bem-vindo ao Sistema de Cofrinho ===== \n");
		
		 while(opcao != 0) { 
			 // Utilização do tratamento de exceção caso o usuário dgite qualquer tecla que não for numérico.
	            try {
	                System.out.println("1 - Adicionar Moedas"); 
	                System.out.println("2 - Remover Moedas"); 
	                System.out.println("3 - Listar Moedas"); 
	                System.out.println("4 - Total de Moedas"); 
	                System.out.println("0 - Sair"); 
	                System.out.println("\nEscolha uma das opções: "); 
	                opcao = scanner.nextInt(); 
	                
	                if (opcao == 0) {
	                    break;
	                }

	                switch (opcao) {    
	                    case 1:    
	                        System.out.println("\n1 - Dolar");    
	                        System.out.println("2 - Euro");    
	                        System.out.println("3 - Real");    
	                        System.out.println("\nEscolha qual moeda deseja adicionar:");    
	                        tipoMoeda = scanner.nextInt(); 
	                        
	                        if(tipoMoeda == 1) {    
	                            System.out.println("\nDigite o Valor: ");    
	                            valor = scanner.nextDouble();    
	                            moeda = new Dolar(valor);    
	                            cofrinho.adicionar(moeda);    
	                        }    
	                        else if(tipoMoeda == 2) {    
	                            System.out.println("\nDigite o Valor: ");    
	                            valor = scanner.nextDouble();    
	                            moeda = new Euro(valor);    
	                            cofrinho.adicionar(moeda);    
	                        }    
	                        else if(tipoMoeda == 3){    
	                            System.out.println("\nDigite o Valor: ");    
	                            valor = scanner.nextDouble();    
	                            moeda = new Real(valor);    
	                            cofrinho.adicionar(moeda);    
	                        }    
	                        else {    
	                            System.out.println("\nOpção Inválida!\n");    
	                        } 
	                        break;    
	                        
	                    case 2:    
	                    	 System.out.println("\n1 - Dolar");    
	                         System.out.println("2 - Euro");    
	                         System.out.println("3 - Real");    
	                         System.out.println("\nEscolha qual moeda deseja remover:");    
	                         tipoMoeda = scanner.nextInt(); 
	                         
	                         if(tipoMoeda == 1) {    
	                             System.out.println("\nDigite o Valor: ");    
	                             valor = scanner.nextDouble();    
	                             moeda = new Dolar(valor);    
	                             cofrinho.remover(moeda);	                
	                         }    
	                         else if(tipoMoeda == 2) {    
	                             System.out.println("\nDigite o Valor: ");    
	                             valor = scanner.nextDouble();    
	                             moeda = new Euro(valor);    
	                             cofrinho.remover(moeda);    
	                         }    
	                         else if(tipoMoeda == 3){    
	                             System.out.println("\nDigite o Valor: ");    
	                             valor = scanner.nextDouble();    
	                             moeda = new Real(valor);    
	                             cofrinho.remover(moeda);    
	                         }    
	                         else {    
	                             System.out.println("\nOpção Inválida!\n");    
	                         } 
	                         break;
	                    case 3:    
	                        cofrinho.listagemMoedas();    
	                        break;    
	                    case 4:    
	                        cofrinho.totalConvertido();    
	                        break; 
	                    default:
	                        System.out.println("\nOpção Inválida!\n");
	                        break;
	                } 
	            } catch (InputMismatchException e) { 
	                System.out.println("\nVocê digitou uma letra ou texto inválido!\n"); 
	                scanner.next(); // Limpa o buffer para evitar loop infinito.
	            }   
	        }

	        System.out.println("\nSistema encerrado...");
	        scanner.close(); // fechar o scanner quando encerrar o programa.
	    }
	}