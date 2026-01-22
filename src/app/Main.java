package app;

import java.util.Scanner;
import service.GestorDespesas;

public class Main {
    public static void main(String[] args) {
        GestorDespesas gestor = new GestorDespesas();
        Scanner scanner = new Scanner(System.in); // Prepara para ler o teclado
        
        System.out.println("=== 💼 Financial Manager Enterprise ===");
        
        while (true) { // Loop infinito: O app roda para sempre
            System.out.println("\nSelecione uma opção:");
            System.out.println("1. Adicionar Gasto");
            System.out.println("2. Ver Extrato");
            System.out.println("3. Calcular Total");
            System.out.println("0. Sair");
            System.out.print("👉 Opção: ");

            int opcao = scanner.nextInt();
            scanner.nextLine(); // Limpeza de buffer (técnica de Sênior para evitar bugs de leitura)

            if (opcao == 0) {
                System.out.println("Saindo do sistema... Até logo! 👋");
                break; // Quebra o loop e encerra o app
            }

            switch (opcao) {
                case 1:
                    System.out.print("Descrição da despesa: ");
                    String desc = scanner.nextLine();
                    
                    System.out.print("Valor (use vírgula, ex: 10,50): ");
                    double valor = scanner.nextDouble();
                    
                    gestor.adicionarGasto(desc, valor);
                    System.out.println("✅ Sucesso!");
                    break;
                
                case 2:
                    gestor.listarGastos();
                    break;
                
                case 3:
                    double total = gestor.calcularTotal();
                    System.out.printf("💰 TOTAL ATUAL: R$ %.2f%n", total);
                    break;
                
                default:
                    System.out.println("❌ Opção inválida!");
            }
        }
        
        scanner.close(); // Boa prática: fechar o leitor ao terminar
    }
}