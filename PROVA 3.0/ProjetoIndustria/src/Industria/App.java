package Industria;

public class App {

	public static void main(String[] args) {

		MaquinaCorte maquinaCorte = new MaquinaCorte();

		System.out.println("=== MAQUINA ===");
		maquinaCorte.setNome("Cortadora CNC 01");
		maquinaCorte.setSetor("Corte");
		maquinaCorte.setStatus("Em operação");
		maquinaCorte.setTipoCorte("Laser");

		maquinaCorte.exibirDados();

		MaquinaSolda maquinaSolda = new MaquinaSolda();

		System.out.println("=== MAQUINA ===");
		maquinaSolda.setNome("Soldadora MIG 02");
		maquinaSolda.setSetor("Soldagem");
		maquinaSolda.setStatus("Disponivel");
		maquinaSolda.setTipoSolda("MIG");

		maquinaSolda.exibirDados();
	}

}
