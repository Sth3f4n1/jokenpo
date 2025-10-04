package br.senai.sp.jandira.jokenpo;

import java.util.Random;
import java.util.Scanner;


public class Jokenpo {
    int jogador;
    int computador;
    String respotaDoJogador;
    String respostaDoComputador;


    public void obterJogada(){
        Scanner leitor = new Scanner(System.in);

        System.out.println("_______________________________________");
        System.out.println("*** Vamos jogar Jokenpô! ***");
        System.out.println("_________________________________________");
        System.out.println("Escolha uma opçõa:  ");
        System.out.println("(1) pedra ");
        System.out.println("(2) papel ");
        System.out.println("(3) tesoura ");
        System.out.println("_________________________________________");
        System.out.println("Digite a sua escolha: ");

        jogador = leitor.nextInt();

        obterRespostaDoJogador();
    }
    public void obterRespostaDoJogador(){

        if (jogador == 1) {
            respotaDoJogador = "pedra";
        }
        if (jogador == 2) {
            respotaDoJogador = "papel";
        }
        if (jogador == 3) {
            respotaDoJogador = "tesoura";
        }
         System.out.println("Você escolheu: " + respotaDoJogador);

         obterJogadaDoComputador();
    }

    public void obterJogadaDoComputador(){
        Random random = new Random();
        computador = random.nextInt(3) + 1;
        // Random gera números aleatórios, a partir do 0 até o número escolhido, no caso (3)
        // Soma + 1. Porque o Random gera: 0,1 e 2. Somando mais 1 fica: 1,2 e 3.

        if (computador == 1) {
            respostaDoComputador = "pedra";
        }
        if (computador == 2) {
            respostaDoComputador = "papel";
        }
        if (computador == 3) {
            respostaDoComputador = "tesoura";
        }
        System.out.println("O computador escolheu: " + respostaDoComputador);

        obterResultado();
    }
    public void obterResultado(){
        if (jogador == computador) {
            System.out.println("EMPATOU !!!");
        } else if (jogador == 1) {
            if (computador == 2) {
                System.out.println("VOCÊ  PERDEU !!!");
            } else if (computador == 3) {
                System.out.println("VOCÊ  VENCEU !!!");
            }
        } else if (jogador == 2) {
            if (computador == 1) {
                System.out.println("VOCÊ  VENCEU !!!");
            } else if (computador == 3) {
                System.out.println("VOCê  PERDEU !!!");
            }
        } else if (jogador == 3) {
            if (computador == 2) {
                System.out.println("VOCÊ  VENCEU !!!");
            } else if (computador == 1) {
                System.out.println("VOCÊ  PERDEU !!!");
            }
        }
        continuarJogando();
    }
    public void continuarJogando(){
        Scanner leitor = new Scanner(System.in);
        System.out.println("Jogar novamente (S/N)? ");
        String simOuNao = leitor.nextLine();

        if (simOuNao.equals("S")) {
            obterJogada();
        }

    }
}
