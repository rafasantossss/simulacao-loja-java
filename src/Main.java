import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner1 = new Scanner(System.in);
        Scanner scanner2 = new Scanner(System.in);
        Scanner scanner3 = new Scanner(System.in);
        Scanner scanner4 = new Scanner(System.in);

        ArrayList<String> usuarios = new ArrayList<>();
        ArrayList<String> senhas = new ArrayList<>();

        boolean logado = false;

        double Saldo = 0;
        int opcao1;
        int inicio;

        while (logado == false) {

        System.out.println("\nBem vindo a loja");
        System.out.println("1 - Logar");
        System.out.println("2 - Cadastro");
        System.out.println("0 - Sair");

        inicio = scanner4.nextInt();

        if (inicio == 1) {
            System.out.println("Digite o usuario");
            String novoUsuario = scanner2.next();

            System.out.println("Digite o senha");
            String novoSenha = scanner2.next();

            for (int i = 0; i < usuarios.size(); i++) {
                if (usuarios.get(i).equals(novoUsuario) ||
                        senhas.get(i).equals(novoSenha)) {

                    logado = true;
                }
            }
            if (logado == false){
                System.out.println("Incorreto");
            }else{
                System.out.println("Logado");
            }
        }

        else if (inicio == 2) {
            System.out.println("Digite o usuario");
            String novoUsuario = scanner2.next();

            System.out.println("Digite o senha");
            String novoSenha = scanner2.next();

            usuarios.add(novoUsuario);
            senhas.add(novoSenha);

            System.out.println("Feito");
        }

        else if (inicio == 0) {
            System.out.println("Saindo...");
            return;
            }
        }
        while (true) {

            System.out.println("\nBem vindo a loja");
            System.out.println("1 - Comprar");
            System.out.println("2 - Vender");
            System.out.println("3 - Depositar");
            System.out.println("4 - Retirar");
            System.out.println("5 - Ver saldo");
            System.out.println("0 - Sair");

            opcao1 = scanner1.nextInt();

            if (opcao1 == 0) {
                System.out.println("Saindo...");
                break;
            }

        if (opcao1 == 1) {

            System.out.println("1 - Calça - 100 R$");
            System.out.println("2 - Blusa - 50 R$");
            System.out.println("3 - Moletom - 200 R$");

            int opcao2 = scanner2.nextInt();

            if (opcao2 == 1) {
                if (Saldo >= 100) {
                    Saldo -= 100;
                    System.out.println("Comprado");
                    System.out.println("Saldo atual: " + Saldo);
                }
                else{
                    System.out.println("Saldo insuficiente");
                }
            }

            if (opcao2 == 2) {
                if (Saldo >= 50) {
                    Saldo -= 50;
                    System.out.println("Comprado");
                    System.out.println("Saldo atual: " + Saldo);
                }
                else{
                    System.out.println("Saldo insuficiente");
                }
            }


            if (opcao2 == 3) {
                if (Saldo >= 200) {
                    Saldo -= 200;
                    System.out.println("Comprado");
                    System.out.println("Saldo atual: " + Saldo);
                }
                else{
                    System.out.println("Saldo insuficiente");
                }
            }


        }else if (opcao1 == 2) {

            System.out.println("Qual item deseja vender");

        }else if (opcao1 == 3) {

            System.out.println("Quanto deseja depositar");
            double opcao3 = scanner3.nextInt();
            if (opcao3 <= 0) {
                System.out.println("Valor invalido, insira outro valor");
            }else {
                Saldo = opcao3;
                System.out.println("Saldo atual: " + Saldo);
            }


        }else if (opcao1 == 4) {

            System.out.println("Quanto deseja retirar");
            double opcao4 = scanner3.nextInt();
            if (opcao4 <= 0 || Saldo < opcao4) {
                System.out.println("Valor invalido, insira outro valor");
            }else {
                Saldo = Saldo - opcao4;
                System.out.println("Saldo atual: " + Saldo);
            }

        }else if (opcao1 == 5) {

            System.out.println("Seu saldo é:"+ Saldo);

            }
        }
    }
}
