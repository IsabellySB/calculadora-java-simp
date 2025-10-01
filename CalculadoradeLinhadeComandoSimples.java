package Aprendendo;

import java.util.Locale;
import java.util.Scanner;

public class CalculadoradeLinhadeComandoSimples {
	
	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner scanner = new Scanner(System.in);
		
		while (true) {
			
            System.out.println("\n--- CALCULADORA ---");
            System.out.println("Digite a operação desejada (Ex: +, -, *, /) ou 'S' para SAIR:");
            
            String opera = scanner.nextLine(); 
            
            if (opera.equalsIgnoreCase("S") || opera.equalsIgnoreCase("SAIR")) {
                System.out.println("Encerrando a calculadora. Até mais!");
                scanner.close(); 
                break;
            }

            try {
                System.out.print("Digite o primeiro número: ");
                double num1 = scanner.nextDouble(); 
                
                System.out.print("Digite o segundo número: ");
                double num2 = scanner.nextDouble(); 
                
                scanner.nextLine(); 

                double resultado = 0;
            
                switch (opera) {
            
                    case "+":
                        resultado = num1 + num2;
                        break;
                    case "-":
                        resultado = num1 - num2;
                        break;
                    case "/":
                        if (num2 == 0) {
                             System.out.println("ERRO: Divisão por zero não é permitida.");
                             continue; 
                        }
                        resultado = num1 / num2;
                        break;
                    case "*":
                        resultado = num1 * num2;
                        break;
                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                        continue; 
                }
                
                System.out.printf("Resultado: %.2f\n", resultado);
            
            } catch (java.util.InputMismatchException e) {
                System.out.println("Erro de entrada. Por favor, digite números válidos.");
                scanner.nextLine(); 
            }
	    }
	}
}