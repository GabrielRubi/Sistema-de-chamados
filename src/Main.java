import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner leitura = new Scanner(System.in);
        ArrayList<String> chamados = new ArrayList<>();

        int opcao;

        do {
            System.out.println("\n=== SISTEMA DE CHAMADOS ===");
            System.out.println("1 - Abrir chamado");
            System.out.println("2 - Listar chamados");
            System.out.println("3 - Sair");
            System.out.print("Escolha: ");
            opcao = leitura.nextInt();
            leitura.nextLine(); // limpar buffer

            switch (opcao) {
                case 1:
                    System.out.print("Descreva o problema: ");
                    String problema = leitura.nextLine();
                    chamados.add(problema);
                    System.out.println("Chamado registrado com sucesso!");
                    break;

                case 2:
                    System.out.println("\nChamados:");
                    if (chamados.isEmpty()) {
                        System.out.println("Nenhum chamado registrado.");
                    } else {
                        for (int i = 0; i < chamados.size(); i++) {
                            System.out.println((i + 1) + " - " + chamados.get(i));
                        }
                    }
                    break;

                case 3:
                    System.out.println("Encerrando sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 3);

        leitura.close();
    }
}