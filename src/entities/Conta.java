package entities;
public static final double TAXA = 5.0;
public class Conta {
		private int numeroConta;
		private String nome;
		private double saldo;
		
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
		

		public int getNumeroConta() {
			return numeroConta;
		}

		public void setNumeroConta(int numeroConta) {
			this.numeroConta = numeroConta;
		}

		public String getNome() {
			return nome;
		}

		public void setNome(String nome) {
			this.nome = nome;
		}

		public double getSaldo() {
			return saldo;
		}

		public double depositar(double deposito) {
			
				return this.saldo += deposito;
			
		}

		public void sacar(double saque) {
			this.saldo -= saque + TAXA;
		}

		public String toString() {
			return "NUMERO DA CONTA: " + numeroConta + ", NOME: " + nome + ", SALDO: " + saldo;
		}
	}
