package Industria;

public class Maquina {
	private String nome, setor, status;

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		if (nome != null && !nome.trim().isBlank()) {
			this.nome = nome;
		} else {
			System.out.println("nome invalido");
		}
	}

	public String getSetor() {
		return setor;
	}

	public void setSetor(String setor) {
		if (setor != null && !setor.trim().isBlank()) {
			this.setor = setor;
		} else {
			System.out.println("Setor inavlido");
		}
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		if (status != null && !status.trim().isBlank()) {
			this.status = status;
		} else {
			System.out.println("Status inavlido");
		}
	}

	public void exibirDados() {
		System.out.println("nome: " + getNome());
		System.out.println("registro: " + getSetor());
		System.out.println("turno: " + getStatus());
	}

}
