package com.example.contaluz;


import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    private TextField txtNome;

    @FXML
    private TextField txtKwh;

    @FXML
    private ComboBox<String> comboTipo;

    @FXML
    private Label lblResultado;

    @FXML
    public void initialize() {
        comboTipo.getItems().addAll("Residencial", "Comercial", "Industrial");
    }

    @FXML
    private void calcularConta() {
        String nome = txtNome.getText().trim();
        String kwhTexto = txtKwh.getText().trim();
        String tipo = comboTipo.getValue();

        // Validações
        if (nome.isEmpty() || kwhTexto.isEmpty() || tipo == null) {
            lblResultado.setText("Preencha todos os campos.");
            return;
        }

        double consumo;
        try {
            consumo = Double.parseDouble(kwhTexto);
        } catch (NumberFormatException e) {
            lblResultado.setText("Consumo inválido.");
            return;
        }

        double tarifa = switch (tipo) {
            case "Residencial" -> 0.60;
            case "Comercial" -> 0.48;
            case "Industrial" -> 0.75;
            default -> 0.0;
        };

        double valor = consumo * tarifa;

        lblResultado.setText(
                String.format(
                        "Cliente: %s — Tipo: %s — Consumo: %.0f kWh — Valor: R$ %.2f",
                        nome, tipo, consumo, valor
                )
        );
    }
}