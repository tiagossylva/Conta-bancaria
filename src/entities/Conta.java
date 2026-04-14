package entities;

public class Conta {
		public int numeroConta;
		public String nome;
		public double saldo;
		
		public Conta() {
			
		}
		
		public Conta(int numeroConta, String nome, double saldo) {
			this.numeroConta = numeroConta;
			this.nome = nome;
			this.saldo = saldo;
		}
		
		public Conta(int numeroConta, String nome) {
			this.numeroConta = numeroConta;
			this.nome = nome;		
		}
		

		public double depositar(double deposito) {
			
				return this.saldo += deposito;
			
		}

		public void sacar(double saque) {
			this.saldo -= saque;
		}

		public String toString() {
			return "NUMERO DA CONTA: " + numeroConta + ", NOME: " + nome + ", SALDO: " + saldo;
		}
	}