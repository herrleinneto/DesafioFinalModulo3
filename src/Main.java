import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // Configurações dos níveis
        int[] limite = {50, 100, 200};
        int[] tentativasMax = {10, 7, 5};
        int[] pontuacaoBase = {100, 200, 300};

        // Histórico das últimas 10 pontuações
        int[] historicoPontuacoes = new int[10];
        String[] historicoNiveis = new String[10];
        int quantidadeHistorico = 0;

        boolean continuar = true;

        while (continuar) {

            System.out.println("\n===== JOGO DE ADIVINHAÇÃO =====");
            System.out.println("1 - Iniciar novo jogo");
            System.out.println("2 - Ver regras");
            System.out.println("3 - Ver histórico");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = scanner.nextInt();

            switch (opcao) {

                case 1:

                    System.out.println("\n===== NÍVEL DE DIFICULDADE =====");
                    System.out.println("1 - Fácil");
                    System.out.println("2 - Médio");
                    System.out.println("3 - Difícil");
                    System.out.print("Escolha o nível: ");

                    int nivel = scanner.nextInt();

                    if (nivel < 1 || nivel > 3) {
                        System.out.println("Nível inválido!");
                        break;
                    }

                    int indice = nivel - 1;

                    int numeroSecreto =
                            random.nextInt(limite[indice]) + 1;

                    int tentativas = tentativasMax[indice];
                    int pontos = pontuacaoBase[indice];

                    String nomeNivel;

                    if (nivel == 1) {
                        nomeNivel = "Fácil";
                    } else if (nivel == 2) {
                        nomeNivel = "Médio";
                    } else {
                        nomeNivel = "Difícil";
                    }

                    System.out.println("\nVocê escolheu o nível " + nomeNivel);
                    System.out.println(
                            "Adivinhe um número entre 1 e "
                                    + limite[indice]
                    );

                    boolean acertou = false;

                    for (int tentativa = 1;
                         tentativa <= tentativas;
                         tentativa++) {

                        System.out.print(
                                "\nTentativa " + tentativa
                                        + "/" + tentativas + ": "
                        );

                        int palpite = scanner.nextInt();

                        if (palpite == numeroSecreto) {

                            acertou = true;

                            int tentativasUsadas = tentativa;
                            int tentativasNaoUsadas =
                                    tentativas - tentativasUsadas;

                            pontos += tentativasNaoUsadas * 50;

                            System.out.println("\nACERTOU!");
                            System.out.println(
                                    "Você ganhou " + pontos + " pontos!"
                            );

                            break;

                        } else {

                            int diferenca =
                                    Math.abs(palpite - numeroSecreto);

                            if (diferenca <= 5) {
                                System.out.println("Muito quente!");
                            } else if (diferenca <= 15) {
                                System.out.println("Quente!");
                            } else {
                                System.out.println("Frio!");
                            }

                            if (palpite < numeroSecreto) {
                                System.out.println(
                                        "O número secreto é maior."
                                );
                            } else {
                                System.out.println(
                                        "O número secreto é menor."
                                );
                            }
                        }
                    }

                    if (!acertou) {
                        pontos = 0;

                        System.out.println(
                                "\nVocê não conseguiu acertar."
                        );

                        System.out.println(
                                "O número era: " + numeroSecreto
                        );
                    }

                    // Adiciona ao histórico
                    if (quantidadeHistorico < 10) {

                        historicoPontuacoes[quantidadeHistorico] = pontos;
                        historicoNiveis[quantidadeHistorico] = nomeNivel;

                        quantidadeHistorico++;

                    } else {

                        // Move os valores para abrir espaço
                        for (int i = 0; i < 9; i++) {

                            historicoPontuacoes[i] =
                                    historicoPontuacoes[i + 1];

                            historicoNiveis[i] =
                                    historicoNiveis[i + 1];
                        }

                        historicoPontuacoes[9] = pontos;
                        historicoNiveis[9] = nomeNivel;
                    }

                    break;

                case 2:

                    System.out.println("\n===== REGRAS =====");
                    System.out.println("Fácil: número de 1 a 50 - 10 tentativas");
                    System.out.println("Médio: número de 1 a 100 - 7 tentativas");
                    System.out.println("Difícil: número de 1 a 200 - 5 tentativas");

                    System.out.println("\nPontuação:");
                    System.out.println("Fácil: 100 pontos");
                    System.out.println("Médio: 200 pontos");
                    System.out.println("Difícil: 300 pontos");
                    System.out.println("+50 pontos por tentativa não utilizada.");

                    break;

                case 3:

                    System.out.println("\n===== HISTÓRICO =====");

                    if (quantidadeHistorico == 0) {

                        System.out.println(
                                "Nenhuma pontuação registrada."
                        );

                    } else {

                        for (int i = 0;
                             i < quantidadeHistorico;
                             i++) {

                            System.out.println(
                                    (i + 1)
                                            + " - "
                                            + historicoNiveis[i]
                                            + " - "
                                            + historicoPontuacoes[i]
                                            + " pontos"
                            );
                        }
                    }

                    break;

                case 4:

                    continuar = false;
                    System.out.println("Obrigado por jogar!");

                    break;

                default:

                    System.out.println("Opção inválida!");
            }
        }

        scanner.close();
    }
}