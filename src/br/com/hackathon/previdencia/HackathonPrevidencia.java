/*
AUTORES:
Higor do Nascimento Passarela
Ryan Victor da Silva Dias
Luan dos Santos Silva
Gabriel Benini Avalca
Sabrina Moreno Paes

Data: 14/08/2025
*/

package br.com.hackathon.previdencia;

import java.util.Scanner;

public class HackathonPrevidencia {

    //Metodo Calculo Saldo Anual
    public static double[] calcularSaldoAnual(int idadeAtual, int idadeAposentadoria, double contribuicaoMensal, double taxasAnuais) {
        int anosContribuicao = idadeAposentadoria - idadeAtual;
        double[] vet = new double[anosContribuicao];


        double taxaAnualDecimal = taxasAnuais / 100.0;

        double r = taxaAnualDecimal / 12.0;


        for (int i = 0; i < vet.length; i++) {
            int n = (i + 1) * 12;


            double saldoFinalDoAno = contribuicaoMensal * ((Math.pow(1 + r, n) - 1) / r);

            vet[i] = saldoFinalDoAno;
        }


        return vet;
    }

    //Metodo Gerar Cenarios
    public static double[][] gerarMatrizCenarios(int idadeAtual, int idadeAposentadoria, double contribuicaoMensal, double[] taxasAnuais) {
        int anosContribuicao = idadeAposentadoria - idadeAtual;

        double[][] matrizCenarios = new double[taxasAnuais.length][anosContribuicao];

        // Vai percorrer cada cenario de taxa anual
        for (int i = 0; i < taxasAnuais.length; i++) {
            double taxaMensal = (taxasAnuais[i] / 100) / 12;
            for (int j = 0; j < anosContribuicao; j++) {
                int meses = (j + 1) * 12;
                matrizCenarios[i][j] = contribuicaoMensal * ((Math.pow(1 + taxaMensal, meses) - 1) / taxaMensal);
            }
        }
        return matrizCenarios;
    }

    //Metodo Calcular Renda Mensal
    public static double[] calcularRendaMensal(double[][] matrizCenarios, double[] taxasAnuais, int expectativaVida) {
        double[] retorno = new double[matrizCenarios.length];
        double valorAcumulado;
        double taxaMensal = 0;
        for (int l = 0; l < matrizCenarios.length; l++) {
            valorAcumulado = matrizCenarios[l][matrizCenarios[l].length-1];
            taxaMensal = (taxasAnuais[l] / 100) / 12;
            retorno[l] = valorAcumulado * (taxaMensal / (1 - Math.pow(1 + taxaMensal, -expectativaVida * 12)));
        }
        return retorno;
    }

    //Metodo Exibir Resultados
    public static void exibirResultados(double[] saldoAnual, double[][] matrizCenarios, double[] taxasAnuais, double[] rendaMensal) {
        
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao;

        //Variaveis Principais
        int idadeAtual = 0, idadeAposentadoria = 0, expectativaVida = 0;
        double contribuicaoMensal = 0;
        double[] taxasAnuais = null;
        double[] saldoAnual = null;
        double[][] matrizCenarios = null;
        double[] rendaMensal = null;

        do {
            System.out.println("\n===== MENU SIMULADOR DE PREVIDÊNCIA =====");
            System.out.println("1 - Inserir dados");
            System.out.println("2 - Calcular saldo anual");
            System.out.println("3 - Gerar matriz de cenários");
            System.out.println("4 - Calcular renda mensal na aposentadoria");
            System.out.println("5 - Exibir todos os resultados");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("\n===== INSERIR DADOS =====");

                    //Entrar com Idade Atual
                    System.out.println("Idade Atual:");
                    idadeAtual = sc.nextInt();

                    //Entrar com Idade Aposentadoria
                    System.out.println("Idade Aposentadoria: ");
                    idadeAposentadoria = sc.nextInt();

                    //Entrar com Expectativa de Vida
                    System.out.println("Expectativa de Vida: ");
                    expectativaVida = sc.nextInt();

                    //Entrar com Contribuição Mensal
                    System.out.println("Contribuição Mensal: ");
                    contribuicaoMensal = sc.nextDouble();

                    //Entra com Taxas Anuais
                    System.out.println("Taxas Anuais: ");
                    System.out.println("Taxa anual de juros (%): ");
                    double taxaUnica = sc.nextDouble();
                    taxaUnica = taxaUnica / 100;
                    taxasAnuais = new double[]{taxaUnica};
                    System.out.println("✅ Dados cadastrados com sucesso!");
                    break;
                case 2:
                    System.out.println("\n===== SALDO ANUAL =====");
                    if (taxasAnuais == null) {
                        System.out.println("⚠ Primeiro insira os dados (opção 1).");
                    } else {
                        double taxaPercentual = taxasAnuais[0] * 100;
                        saldoAnual = calcularSaldoAnual(idadeAtual, idadeAposentadoria, contribuicaoMensal, taxaPercentual);
                        for (int i = 0; i < saldoAnual.length; i++) {
                            System.out.printf("Ano %d: R$ %.2f (taxa %.2f%%)\n",
                                    (i + 1), saldoAnual[i], taxasAnuais[0] * 100);
                        }
                    }
                    break;
                case 3:
                    System.out.println("\n===== CENÁRIOS MATRIZ =====");
                    if (taxasAnuais == null) {
                        System.out.println("⚠ Primeiro insira os dados (opção 1).");
                    } else {
                        matrizCenarios = gerarMatrizCenarios(idadeAtual, idadeAposentadoria, contribuicaoMensal, taxasAnuais);
                        for (int i = 0; i < matrizCenarios.length; i++) {
                            System.out.printf("\nCenário %d (Taxa %.2f%%):\n", (i + 1), taxasAnuais[i]);
                            for (int j = 0; j < matrizCenarios[i].length; j++) {
                                System.out.printf("Ano %d: R$ %.2f\n", (j + 1), matrizCenarios[i][j]);
                            }
                        }
                    }
                    break;
                case 4:
                    System.out.println("\n===== RENDA MENSAL =====");
                    if (taxasAnuais == null){
                        System.out.println("⚠ Primeiro insira os dados (opção 1).");
                    } else {
                        rendaMensal = calcularRendaMensal(matrizCenarios, taxasAnuais, expectativaVida);
                        for (int i = 0; i < rendaMensal.length; i++) {
                            System.out.printf("Cenário %d (Taxa %.2f%%) - Renda Mensal: R$ %.2f\n",
                                    (i + 1), taxasAnuais[i], rendaMensal[i]);
                        }
                    }
                    break;
                case 5:
                    System.out.println("\n===== RESULTADO =====");

                    break;
                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;
                default:
                    System.out.println("⚠ Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);
        sc.close();
    }
}
