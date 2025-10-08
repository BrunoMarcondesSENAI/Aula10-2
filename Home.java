package computador;

public class Home implements ComputadorInterface {
	
		public void ligar() {
			System.out.println("O home está ligando o computador");
		}
		public void reiniciar() {
			System.out.println("O home reinicia o computador");
		}
		public void desligar() {
			System.out.println("O home desliga o computador");
		}
		public void carregandoSistema() {
			System.out.println("O home carrega o sistema do computador");
		}
	}