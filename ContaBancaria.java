package encapsulamentoBanco;

public class ContaBancaria {

	// ATRIBULTO PRIVADO
	private double saldo;
	
	// CONSTRUTOR PARA INICIAR O SALDO
	public ContaBancaria(double saldoInicial) {
		if (saldoInicial >= 0) {
			this.saldo = saldoInicial;
		} else {
			this.saldo = 0;
		}
	}

	// GET PARA SALDO
	public double getSaldo() {
		return saldo;
	}

	// METODO PARA DEPOSITAR DINHEIRO(VALORES POSITIVOS)
	public void depositar(double valor) {
		if (valor > 0) {
			saldo += valor;
		} else {
			System.out.println("Valor de deposito inválido!");
		}
	}

     //METODO PARA SACAR(NAO PODE ULTRAPASSAR O LIMETE DO SALDO)
	public void sacar(double valor) {
		if (valor > 0 && valor <= saldo) {
			saldo -= valor;
		} else {
			System.out.println("Saque inválido, verifique o valor.");
		}
	}

}
