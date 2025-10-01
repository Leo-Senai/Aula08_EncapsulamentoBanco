package encapsulamentoBanco;

import java.util.Scanner;


public class ObjetoContaBancaria {
	
	public static void main(String[] args) {
		Scanner ler= new Scanner(System.in);
		// SALDO INICIAL
		ContaBancaria conta = new ContaBancaria(0);
		System.out.println("Saldo atual : " + "R$ " + conta.getSaldo());
		
		// DEPOSITO 1
		System.out.println("Qual será o valor do primeiro depósito? ");
		double deposito1 = ler.nextDouble();
		conta.depositar(deposito1);
		System.out.println("Saldo atual : " + "R$ " + conta.getSaldo());
		
		// DEPOSITO 2
		System.out.println("Qual será o valor do segundo depósito? ");
		double deposito2 = ler.nextDouble();
		conta.depositar(deposito2);
		System.out.println("Saldo atual : " + "R$ " + conta.getSaldo());

		// SAQUE
		System.out.println("Qual será o valor do primeiro saque? ");
		double saque1 = ler.nextDouble();
		conta.sacar(saque1);

		// MOSTRAR SALDO APOS O SAQUE
		System.out.println("Saldo atual : " + "R$ " + conta.getSaldo());
		ler.close();
		}
	}

