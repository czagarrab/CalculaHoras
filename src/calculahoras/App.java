package calculahoras;

import java.util.ArrayList;
import java.util.List;

import calculahoras.model.Calculo;
import calculahoras.model.Time;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

public final class App extends Application {

	@FXML
	private TextField result;

	@FXML
	private ListView<String> listView;

	private Time resultado;

	private List<Calculo> calculo;
	private ObservableList<String> historialList = FXCollections.<String> observableArrayList();

	private String operador;

	@FXML
	private TextField hourDisplay;
	private boolean hourFocus;

	@FXML
	private TextField minDisplay;
	private boolean minFocus;

	@FXML
	private TextField secDisplay;
	private boolean secFocus;

	public App() {
		resultado = new Time(0);
		calculo = new ArrayList<Calculo>();
		this.operador = "";
		historialList.clear();
	}

	@Override
	public void start(Stage stage) throws Exception {
		stage.setTitle("CalculaHoras V2.0");
		stage.setOnCloseRequest(x -> {
			Platform.exit();
		});
		stage.setResizable(false);
		stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("view/Calculadora.fxml"))));
		stage.show();
	}

	@FXML
	protected void handleKeyboard(Event evt) {
		KeyEvent event = (KeyEvent) evt;

		if (event.getCode().isDigitKey()) {
			// Si es dígito
			insertNumber(extraeTiempo(event.getCode()));
			return;
		}
		if (event.getCode().equals(KeyCode.BACK_SPACE)) {
			back();
			return;
		}
		if (event.getCode().equals(KeyCode.ADD)) {
			calcular("+");
			return;
		}
		if (event.getCode().equals(KeyCode.SUBTRACT)) {
			calcular("-");
			return;
		}
		if (event.getCode().equals(KeyCode.TAB)) {
			tabDisplay(true);
			return;
		}
		if (event.getCode().equals(KeyCode.ESCAPE)) {
			clear(true);
			return;
		}
		if (event.getCode().equals(KeyCode.ENTER)) {
			calcular("=");
			return;
		}
	}

	/**
	 * Realiza un tab
	 */
	private void tabDisplay(boolean back) {
		// Si se encuentra en el hora
		if (hourFocus) {
			hourFocus = false;
			minFocus = true;
			secFocus = false;
			changueFocusStyle();
			return;
		}
		if (minFocus) {
			hourFocus = false;
			minFocus = false;
			secFocus = true;
			changueFocusStyle();
			return;
		}
		if (secFocus && back) {
			hourFocus = true;
			minFocus = false;
			secFocus = false;
			changueFocusStyle();
			return;
		}
	}

	private void changueFocusStyle() {
		hourDisplay.setStyle("-fx-background-color: #ECEFF1;");
		minDisplay.setStyle("-fx-background-color: #ECEFF1;");
		secDisplay.setStyle("-fx-background-color: #ECEFF1;");
		if (hourFocus) {
			hourDisplay.setStyle("-fx-background-color: #CFD8DC");
		} else if (minFocus) {
			minDisplay.setStyle("-fx-background-color: #CFD8DC");
		} else {
			secDisplay.setStyle("-fx-background-color: #CFD8DC");
		}
	}

	/**
	 * Al presionar un botón de la aplicación
	 */
	@FXML
	protected void handleOnAnyButtonClicked(ActionEvent evt) {
		Button button = (Button) evt.getSource();
		String buttonText = button.getText();
		switch (buttonText) {
		case "C":
			clear(true);
			break;
		case "1":
		case "2":
		case "3":
		case "4":
		case "5":
		case "6":
		case "7":
		case "8":
		case "9":
		case "0":
			insertNumber(buttonText);
			break;
		case "00":
			zeroTime();
			break;
		case "<":
			back();
			break;
		case "-":
		case "+":
		case "=":
			calcular(buttonText);
			break;
		case "AC":
			remove();
			break;
		}
	}

	/**
	 * Quita un dígito según su posicion
	 */
	private void remove() {
		if (!calculo.isEmpty()) {
			calculo.remove(calculo.size() - 1);
			resuelve();
		}
	}

	/**
	 * Calcula
	 */
	private void calcular(String operador) {
		int horas = extraeTiempo(hourDisplay);
		int minutos = extraeTiempo(minDisplay);
		int segundos = extraeTiempo(secDisplay);

		Time entrada = new Time(horas, minutos, segundos);
		// Si se ha ingresado el operador antes de la hora, guarda el operador
		if (entrada.isZero()) {
			this.operador = operador;
			return;
		}
		// Si no se presionó el operador antes, pero hay una entrada, será
		// positiva
		if (this.operador.isEmpty()) {
			this.operador = "+";
		}
		// Según el operador ingresado (anteriormente)
		switch (this.operador) {
		case "-":
			calculo.add(new Calculo(entrada, false));
			clear(false);
			break;
		case "+":
			calculo.add(new Calculo(entrada, true));
			clear(false);
			break;
		case "=":
			calculo.add(new Calculo(entrada, true));
			break;
		default:
			break;
		}
		// Se agrega el nuevo operador
		if (!operador.equals("=")) {
			this.operador = operador;
		} else
			this.operador = "+";
		// Resuelve
		resuelve();
	}

	private void resuelve() {
		resultado = new Time(0);
		historialList.clear();
		for (Calculo c : calculo) {
			if (c.isSumaOResta()) {
				resultado.sumar(c.getOperando());
				historialList.add(0, "+ " + c.getOperando().toString());
			} else {
				resultado.restar(c.getOperando());
				historialList.add(0, "- " + c.getOperando().toString());
			}
		}
		result.setText(resultado.toString());
		// Limpiar listview
		listView.setItems(historialList);
	}

	private int extraeTiempo(TextField textfield) {
		String text = textfield.getText();
		if (text.isEmpty())
			return 0;
		try {
			return Integer.parseInt(text);
		} catch (Exception e) {
			return 0;
		}
	}

	private String extraeTiempo(KeyCode kc) {
		if (kc.equals(KeyCode.DIGIT0) || kc.equals(KeyCode.NUMPAD0)) {
			return "0";
		}
		if (kc.equals(KeyCode.DIGIT1) || kc.equals(KeyCode.NUMPAD1)) {
			return "1";
		}
		if (kc.equals(KeyCode.DIGIT2) || kc.equals(KeyCode.NUMPAD2)) {
			return "2";
		}
		if (kc.equals(KeyCode.DIGIT3) || kc.equals(KeyCode.NUMPAD3)) {
			return "3";
		}
		if (kc.equals(KeyCode.DIGIT4) || kc.equals(KeyCode.NUMPAD4)) {
			return "4";
		}
		if (kc.equals(KeyCode.DIGIT5) || kc.equals(KeyCode.NUMPAD5)) {
			return "5";
		}
		if (kc.equals(KeyCode.DIGIT6) || kc.equals(KeyCode.NUMPAD6)) {
			return "6";
		}
		if (kc.equals(KeyCode.DIGIT7) || kc.equals(KeyCode.NUMPAD7)) {
			return "7";
		}
		if (kc.equals(KeyCode.DIGIT8) || kc.equals(KeyCode.NUMPAD8)) {
			return "8";
		}
		if (kc.equals(KeyCode.DIGIT9) || kc.equals(KeyCode.NUMPAD9)) {
			return "9";
		}
		return "";
	}

	private void back() {
		if (!secFocus && !minFocus) {
			secFocus = false;
			minFocus = false;
			hourFocus = true;
		}
		if (secFocus) {
			String text = secDisplay.getText();
			if (text.isEmpty()) {
				secFocus = false;
				minFocus = true;
			} else {
				text = text.substring(0, text.length() - 1);
				secDisplay.setText(text);
			}
		}
		if (minFocus) {
			String text = minDisplay.getText();
			if (text.isEmpty()) {
				minFocus = false;
				hourFocus = true;
			} else {
				text = text.substring(0, text.length() - 1);
				minDisplay.setText(text);
			}
		}
		if (hourFocus) {
			String text = hourDisplay.getText();
			if (text.isEmpty()) {

			} else {
				text = text.substring(0, text.length() - 1);
				hourDisplay.setText(text);
			}
		}
		changueFocusStyle();
	}

	private void zeroTime() {
		if (!secFocus && !minFocus) {
			secFocus = false;
			minFocus = false;
			hourFocus = true;
		}
		if (hourFocus) {
			hourDisplay.setText("000000");
			hourFocus = false;
			minFocus = true;
			return;
		}
		if (minFocus) {
			minDisplay.setText("00");
			minFocus = false;
			secFocus = true;
			return;
		}
		if (secFocus) {
			secDisplay.setText("00");
			return;
		}
		changueFocusStyle();
	}

	private void insertNumber(String number) {
		if (!secFocus && !minFocus) {
			secFocus = false;
			minFocus = false;
			hourFocus = true;
		}
		if (hourFocus) {
			String horas = hourDisplay.getText();
			if (horas.length() >= 6) {
				hourFocus = false;
				minFocus = true;
			} else {
				horas = horas + number;
				hourDisplay.setText(horas);
			}
		}
		if (minFocus) {
			String minutos = minDisplay.getText();
			if (minutos.length() >= 2) {
				minFocus = false;
				secFocus = true;
			} else {
				minutos = minutos + number;
				minutos = compruebaMax(minutos);
				minDisplay.setText(minutos);
			}
		}
		if (secFocus) {
			String segundos = secDisplay.getText();
			if (segundos.length() >= 2) {

			} else {
				segundos = segundos + number;
				segundos = compruebaMax(segundos);
				secDisplay.setText(segundos);
			}
		}
		changueFocusStyle();
	}

	private String compruebaMax(String text) {
		int tiempo = 0;
		try {
			tiempo = Integer.parseInt(text);
		} catch (Exception e) {
			e.printStackTrace();
			return "00";
		}
		if (tiempo > 59) {
			text = "59";
		}
		return text;
	}

	private void clear(boolean all) {
		secFocus = false;
		minFocus = false;
		hourFocus = true;
		hourDisplay.setText("");
		minDisplay.setText("");
		secDisplay.setText("");
		if (all) {
			resultado = new Time(0);
			result.setText(resultado.toString());
			calculo = new ArrayList<Calculo>();
			historialList.clear();
			operador = "";
		}
		changueFocusStyle();
	}

	@FXML
	protected void handleTextField(Event evt) {
		TextField tx = (TextField) evt.getSource();
		secFocus = false;
		minFocus = false;
		hourFocus = false;
		switch (tx.getId()) {
		case "secDisplay":
			secDisplay.setText("");
			secFocus = true;
			break;
		case "minDisplay":
			minDisplay.setText("");
			minFocus = true;
			break;
		case "hourDisplay":
			hourDisplay.setText("");
			hourFocus = true;
			break;
		default:
			hourDisplay.setText("");
			hourFocus = true;
			break;
		}
		changueFocusStyle();
	}

	public static void main(String[] args) {
		launch(args);
	}

}