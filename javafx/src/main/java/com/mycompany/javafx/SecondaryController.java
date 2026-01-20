package com.mycompany.javafx;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class SecondaryController implements Initializable {

    @FXML private Label lblPromedio;
    @FXML private Label lblMensaje;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        double promedio = NotaData.calcularPromedioPonderado();
        lblPromedio.setText(String.format("Promedio ponderado: %.2f", promedio));

        if (promedio >= 5.0) {
            lblMensaje.setText("¡Enhorabuena! Has aprobado.");
            lblMensaje.setStyle("-fx-text-fill: green;");
        } else if (promedio > 0) {
            lblMensaje.setText("Necesitas mejorar el promedio.");
            lblMensaje.setStyle("-fx-text-fill: orange;");
        } else {
            lblMensaje.setText("Aún no hay notas registradas.");
            lblMensaje.setStyle("-fx-text-fill: gray;");
        }
    }

    @FXML
    private void volverAPrimary() throws IOException {
        App.setRoot("primary");
    }

    @FXML
    private void limpiarDatos() throws IOException {
        NotaData.limpiar();
        App.setRoot("primary");  // Volver y reiniciar
    }
}