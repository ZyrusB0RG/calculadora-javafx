package pe.edu.upeu.demo.calculadorawisho;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;

public class HelloController {

    @FXML private Label lblPantalla;
    @FXML private GridPane grid;

    private double primerNumero = 0;    // número guardado antes de la operación
    private String operador = "";       // "+", "−", "×" o "÷"
    private boolean empezarNuevo = true; // true = el próximo dígito reemplaza la pantalla

    // Se ejecuta solo al abrir la ventana: hace que los botones llenen su celda
    @FXML
    public void initialize() {
        for (Node n : grid.getChildren()) {
            if (n instanceof Button b) {
                b.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
            }
        }
    }

    // Botones 0-9: toma el texto del botón presionado y lo agrega a la pantalla
    @FXML
    private void handleNumero(ActionEvent e) {
        String digito = ((Button) e.getSource()).getText();
        if (empezarNuevo || lblPantalla.getText().equals("0")) {
            lblPantalla.setText(digito);
            empezarNuevo = false;
        } else {
            lblPantalla.setText(lblPantalla.getText() + digito);
        }
    }

    // Botón "." : solo permite un punto
    @FXML
    private void handlePunto() {
        if (empezarNuevo) {
            lblPantalla.setText("0.");
            empezarNuevo = false;
        } else if (!lblPantalla.getText().contains(".")) {
            lblPantalla.setText(lblPantalla.getText() + ".");
        }
    }

    // Botones + − × ÷ : guarda el primer número y la operación
    @FXML
    private void handleOperador(ActionEvent e) {
        if (!operador.isEmpty() && !empezarNuevo) {
            calcular(); // permite encadenar: 2 + 3 + 4
        }
        primerNumero = leerPantalla();
        operador = ((Button) e.getSource()).getText();
        empezarNuevo = true;
    }

    // Botón "="
    @FXML
    private void handleIgual() {
        if (operador.isEmpty()) return;
        calcular();
        operador = "";
        empezarNuevo = true;
    }

    // C: borra todo
    @FXML
    private void handleLimpiar() {
        lblPantalla.setText("0");
        primerNumero = 0;
        operador = "";
        empezarNuevo = true;
    }

    // CE: borra solo el número actual
    @FXML
    private void handleCE() {
        lblPantalla.setText("0");
        empezarNuevo = true;
    }

    // ⌫: borra el último dígito
    @FXML
    private void handleBorrar() {
        if (empezarNuevo) return;
        String t = lblPantalla.getText();
        t = t.length() > 1 ? t.substring(0, t.length() - 1) : "0";
        if (t.equals("-")) t = "0";
        lblPantalla.setText(t);
    }

    // ±: cambia el signo
    @FXML
    private void handleCambiarSigno() {
        double v = leerPantalla();
        if (v != 0) mostrar(-v);
    }

    // Hace la operación con el primer número y el que está en pantalla
    private void calcular() {
        double segundo = leerPantalla();
        double resultado;
        switch (operador) {
            case "+" -> resultado = primerNumero + segundo;
            case "−" -> resultado = primerNumero - segundo;
            case "×" -> resultado = primerNumero * segundo;
            case "÷" -> {
                if (segundo == 0) {
                    lblPantalla.setText("No se puede dividir entre 0");
                    operador = "";
                    empezarNuevo = true;
                    return;
                }
                resultado = primerNumero / segundo;
            }
            default -> { return; }
        }
        mostrar(resultado);
        primerNumero = resultado;
    }

    // Convierte la pantalla a número sin que el programa se caiga
    private double leerPantalla() {
        try {
            return Double.parseDouble(lblPantalla.getText());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    // Muestra "5" en vez de "5.0" cuando el número es entero
    private void mostrar(double valor) {
        if (valor == (long) valor) {
            lblPantalla.setText(String.valueOf((long) valor));
        } else {
            lblPantalla.setText(String.valueOf(valor));
        }
    }
}