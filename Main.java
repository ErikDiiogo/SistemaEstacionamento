package Java.Projetos.SistemaEstacionamento;

import java.util.Scanner;

public class Main {
   public static void main(String[] args) {
    Estacionamento estacio = new Estacionamento();
    Scanner scanner = new Scanner(System.in);
    int opcao;

    do {

        System.out.println("=== Sistema de Estacionamento ===");
        System.out.println("1 - Estacionar Veículo");
        System.out.println("2 - Listar Vagas");
        System.out.println("3 - Listar Vagas ocupadas");
        System.out.println("4 - Liberar Vagas Ocupadas");
        System.out.println("0 - Sair");

        System.out.println("Digite uma opção: ");
        opcao = scanner.nextInt();

        if (opcao == 1) {
            System.out.println("Modelo do veiculo: ");
            String modelo = scanner.next();
            
            System.out.println("Placa do Veiculo: ");
            String placa = scanner.next();

            System.out.println("Cor do Veiculo: ");
            String cor = scanner.next();

            Veiculo veiculo = new Veiculo(modelo, placa, cor);
            estacio.buscarVaga(veiculo);

        } else if (opcao == 2){
            System.out.println("Aqui está todas as vagas: ");
            estacio.listarVaga();
        } else if (opcao == 3 ){
            System.out.println("Todas essas vagas estão ocupadas: ");
            estacio.listarVagasOcupadas();
        } else if (opcao == 4) {
            System.out.println("Qual vaga você quer remover? ");
            int removerVaga = scanner.nextInt();
            estacio.liberarVagas(removerVaga);
        }else {
            System.out.println("Obrigado por usar nosso sistema!");
        }
    } while(opcao != 0);
    scanner.close();
   }
}