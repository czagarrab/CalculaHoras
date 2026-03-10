package calculahoras.model;

public class Calculo {

	private Time operando;

	private boolean sumaOResta;

	public Calculo(Time operando, boolean sumaOResta) {
		this.operando = operando;
		this.sumaOResta = sumaOResta;
	}

	public Time getOperando() {
		return operando;
	}

	public void setOperando(Time operando) {
		this.operando = operando;
	}

	public boolean isSumaOResta() {
		return sumaOResta;
	}

	public void setSumaOResta(boolean sumaOResta) {
		this.sumaOResta = sumaOResta;
	}

}
