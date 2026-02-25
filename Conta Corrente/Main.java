import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        ContaCorrente conta1 = null;
        ContaCorrente conta2 = null;
        ContaCorrente conta3 = null;
        int totalContas = 0;
        
        int opcao;

        do {
            System.out.println("\n=== MENU BANCO ===");
            System.out.println("1 - Criar conta");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Transferir");
            System.out.println("5 - Consultar conta");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opcao: ");
            opcao = entrada.nextInt();
            entrada.nextLine();

            if (opcao == 1) {
                if (totalContas >= 3) {
                    System.out.println("Limite de contas atingido!");
                } else {
                    System.out.println("\n=== CRIAR CONTA ===");
                    System.out.print("Nome do titular: ");
                    String nome = entrada.nextLine();
                    System.out.print("CPF: ");
                    String cpf = entrada.nextLine();
                    System.out.print("Numero da conta: ");
                    int numero = entrada.nextInt();
                    entrada.nextLine();
                    System.out.print("Agencia: ");
                    String agencia = entrada.nextLine();
                    System.out.print("Saldo inicial: R$ ");
                    double saldo = entrada.nextDouble();
                    entrada.nextLine();
                    
                    if (conta1 == null) {
                        conta1 = new ContaCorrente(nome, cpf, numero, agencia, saldo);
                    } else if (conta2 == null) {
                        conta2 = new ContaCorrente(nome, cpf, numero, agencia, saldo);
                    } else {
                        conta3 = new ContaCorrente(nome, cpf, numero, agencia, saldo);
                    }
                    totalContas++;
                    System.out.println("Conta criada com sucesso!");
                }
                
            } else if (opcao == 2) {
                System.out.print("\nNumero da conta: ");
                int numeroConta = entrada.nextInt();
                System.out.print("Valor do deposito: R$ ");
                double valor = entrada.nextDouble();
                
                if (conta1 != null && conta1.getNumeroConta() == numeroConta) {
                    conta1.depositar(valor);
                } else if (conta2 != null && conta2.getNumeroConta() == numeroConta) {
                    conta2.depositar(valor);
                } else if (conta3 != null && conta3.getNumeroConta() == numeroConta) {
                    conta3.depositar(valor);
                } else {
                    System.out.println("Conta nao encontrada.");
                }
                
            } else if (opcao == 3) {
                System.out.print("\nNumero da conta: ");
                int numeroConta = entrada.nextInt();
                System.out.print("Valor do saque: R$ ");
                double valor = entrada.nextDouble();
                
                if (conta1 != null && conta1.getNumeroConta() == numeroConta) {
                    conta1.sacar(valor);
                } else if (conta2 != null && conta2.getNumeroConta() == numeroConta) {
                    conta2.sacar(valor);
                } else if (conta3 != null && conta3.getNumeroConta() == numeroConta) {
                    conta3.sacar(valor);
                } else {
                    System.out.println("Conta nao encontrada.");
                }
                
            } else if (opcao == 4) {
                System.out.print("\nNumero da conta de origem: ");
                int numeroOrigem = entrada.nextInt();
                System.out.print("Numero da conta de destino: ");
                int numeroDestino = entrada.nextInt();
                System.out.print("Valor da transferencia: R$ ");
                double valor = entrada.nextDouble();
                
                ContaCorrente origem = null;
                ContaCorrente destino = null;
                
                if (conta1 != null && conta1.getNumeroConta() == numeroOrigem) {
                    origem = conta1;
                } else if (conta2 != null && conta2.getNumeroConta() == numeroOrigem) {
                    origem = conta2;
                } else if (conta3 != null && conta3.getNumeroConta() == numeroOrigem) {
                    origem = conta3;
                }
                
                if (conta1 != null && conta1.getNumeroConta() == numeroDestino) {
                    destino = conta1;
                } else if (conta2 != null && conta2.getNumeroConta() == numeroDestino) {
                    destino = conta2;
                } else if (conta3 != null && conta3.getNumeroConta() == numeroDestino) {
                    destino = conta3;
                }
                
                if (origem != null && destino != null) {
                    origem.transferir(destino, valor);
                } else {
                    System.out.println("Conta nao encontrada.");
                }
                
            } else if (opcao == 5) {
                System.out.print("\nNumero da conta: ");
                int numeroConta = entrada.nextInt();
                
                if (conta1 != null && conta1.getNumeroConta() == numeroConta) {
                    conta1.exibirInformacoes();
                } else if (conta2 != null && conta2.getNumeroConta() == numeroConta) {
                    conta2.exibirInformacoes();
                } else if (conta3 != null && conta3.getNumeroConta() == numeroConta) {
                    conta3.exibirInformacoes();
                } else {
                    System.out.println("Conta nao encontrada.");
                }
                
            } else if (opcao == 0) {
                System.out.println("Encerrando sistema...");
            } else {
                System.out.println("Opcao invalida!");
            }
            
        } while (opcao != 0);

        entrada.close();
    }
}