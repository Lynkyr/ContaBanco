package ContaTerminal.java;
import java.util.Scanner;
import java.util.Locale; // Importamos Locale para garantir que o decimal (saldo) seja lido com ponto (.)

/**
 * Projeto: ContaBanco
 * Classe: ContaTerminal
 * * Descrição: Esta classe simula a criação de uma conta bancária
 * recebendo dados do usuário via terminal (número da conta, agência,
 * nome do cliente e saldo).
 * * @author (Rafael de Sousa Nascimento)
 * @version 1.0
 */
public class ContaTerminal {

    public static void main(String[] args) {
        
        // 1. Inicialização das ferramentas
        // Criamos um Scanner para ler os dados do terminal
        // Usamos .useLocale(Locale.US) para garantir que o saldo (double)
        // seja lido com ponto (ex: 237.48) e não vírgula.
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
        
        // 2. Declaração das variáveis para armazenar os dados
        int numero;
        String agencia;
        String nomeCliente;
        double saldo;
        
        // 3. Solicitação e leitura dos dados do usuário
        
        System.out.println("--- Cadastro de Nova Conta Bancária ---");
        
        System.out.println("Por favor, digite o número da Conta (ex: 1021):");
        numero = scanner.nextInt();
        
        System.out.println("Por favor, digite o número da Agência (ex: 067-8):");
        agencia = scanner.next();
        
        // **Ajuste importante do Scanner**
        // Após ler um 'int' (nextInt) ou 'String' sem espaços (next), 
        // o "Enter" (quebra de linha) fica no buffer de entrada.
        // Precisamos consumir essa quebra de linha antes de ler o nome completo (nextLine).
        scanner.nextLine(); 
        
        System.out.println("Por favor, digite o seu Nome completo:");
        nomeCliente = scanner.nextLine();
        
        System.out.println("Por favor, digite o saldo inicial (ex: 237.48):");
        saldo = scanner.nextDouble();
        
        // 4. Exibição da mensagem final
        
        System.out.println("\n--- Confirmação da Conta ---");
        
        // Usamos String.format para montar a mensagem de forma mais limpa
        // %s -> substitui por String
        // %d -> substitui por Inteiro (int)
        // %.2f -> substitui por Decimal (double/float) formatado com 2 casas decimais
        String mensagemFinal = String.format(
            "Olá %s, obrigado por criar uma conta em nosso banco, sua agência é %s, conta %d e seu saldo %.2f já está disponível para saque.",
            nomeCliente,
            agencia,
            numero,
            saldo
        );
        
        System.out.println(mensagemFinal);
        
        // 5. Fechar o scanner (boa prática)
        scanner.close();
    }
}
