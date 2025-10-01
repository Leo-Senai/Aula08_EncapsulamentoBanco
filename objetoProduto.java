package encapsulamentoBanco;

public class objetoProduto {
	public static void main(String[] args) {

		Produto produto1 = new Produto(" Coca cola " + " R$" + 1, 5);
		Produto produto2 = new Produto(" Arroz " + " R$" + 2,5);
		Produto produto3 = new Produto(" Carne" + " R$" + 3, 5);

		produto1.exibirInformacoes();
		produto2.exibirInformacoes();
		produto3.exibirInformacoes();
	}
}
