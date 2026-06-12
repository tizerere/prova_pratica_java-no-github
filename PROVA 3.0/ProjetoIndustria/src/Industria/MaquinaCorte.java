package Industria;

public class MaquinaCorte extends Maquina {
	private String tipoCorte;

	public String getTipoCorte() {
		return tipoCorte;
	}

	public void setTipoCorte(String tipoCorte) {
		if (tipoCorte != null && !tipoCorte.trim().isBlank()) {
			this.tipoCorte = tipoCorte;
		} else {
			System.out.println("Corte invalido");
		}
	}

	@Override
	public void exibirDados() {
		super.exibirDados();
		System.out.println("Tipo de corte: " + getTipoCorte());
	}

}
