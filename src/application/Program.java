package application;

import java.util.Locale;
import java.util.Scanner;
import entities.Conta;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		System.out.println("Digite o numero da conta: ");
		int numeroConta = sc.nextInt();

		sc.nextLine();

		System.out.println("Titular da conta: ");
		String nome = sc.nextLine();

		System.out.println("Deposito inicial: s/n");
		String temDeposito = sc.nextLine();
		
		Conta conta = new Conta(numeroConta, nome);
		
		if (temDeposito.equalsIgnoreCase("s")) {
		    System.out.print("Digite o deposito inicial: ");
		    double valorInicial = sc.nextDouble(); 
		    conta.depositar(valorInicial);
		}

		System.out.println("Dados da conta: " + conta);

		System.out.println("valor depositado: ");
		double deposito = sc.nextDouble();
		conta.depositar(deposito);
		System.out.println("Dados da conta: " + conta);

		System.out.println("valor para sacar: ");
		double saque = sc.nextDouble();
		conta.sacar(saque);
		System.out.println("Dados da conta: " + conta);

		sc.close();

	}

}