package calculahoras.model;

import java.text.DecimalFormat;

/**
 * CLase tiempo, utilizada para contar horas, minutos y/o segundos en formato
 * H:MM o H:MM:SS
 *
 */
public class Time {

	private final long HORA_LONG = 3600000;
	private final long MINUTO_LONG = 60000;
	private final long SEGUNDO_LONG = 1000;

	private long mills;

	public Time(long mills) {
		this.mills = mills;
	}

	public Time(int hora, int minutos, int segundos) {
		mills = hora * HORA_LONG + minutos * MINUTO_LONG + segundos * SEGUNDO_LONG;
	}

	public String toString() {
		boolean negativo = false;
		long milis = mills;
		if (mills < 0) {
			milis = milis * -1;
			negativo = true;
		}
		int horas;
		int minutos;
		int segundos;

		long resto = 0;
		long h = milis / HORA_LONG;
		horas = (int) h;
		resto = horas * HORA_LONG;
		milis = milis - resto;
		long m = milis / MINUTO_LONG;
		minutos = (int) m;
		resto = minutos * MINUTO_LONG;
		milis = milis - resto;
		long s = milis / SEGUNDO_LONG;
		segundos = (int) s;
		DecimalFormat format = new DecimalFormat("00");
		return (negativo ? "-" : "") + format.format(horas) + ":" + format.format(minutos) + ":"
				+ format.format(segundos);
	}

	public boolean isZero() {
		return mills / 1000 == 0;
	}

	public long getMills() {
		return this.mills;
	}

	public void sumar(Time adicion) {
		mills = adicion != null ? mills + adicion.getMills() : 0;
	}

	public void restar(Time resto) {
		mills = resto != null ? mills - resto.getMills() : 0;
	}

}
