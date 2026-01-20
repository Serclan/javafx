package com.mycompany.javafx;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Spinner;
import javafx.scene.control.TextField;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.scene.control.SpinnerValueFactory;

public class PrimaryController implements Initializable {

    @FXML private TextField txtAsignatura;
    @FXML private Spinner<Double> spNota;
    @FXML private Spinner<Integer> spPeso;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Configuración del Spinner de nota (decimales, paso 0.1, valor inicial 5.0)
        spNota.setValueFactory(
            new SpinnerValueFactory.DoubleSpinnerValueFactory(0.0, 10.0, 5.0, 0.1)
        );

        // Configuración del Spinner de peso (enteros, paso 5, valor inicial 20)
        spPeso.setValueFactory(
            new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 100, 20, 5)
        );
    }

    @FXML
    private void agregarNota() throws IOException {
        String asignatura = txtAsignatura.getText().trim();
        if (asignatura.isEmpty()) {
            // Podrías mostrar una alerta aquí
            return;
        }

        double nota = spNota.getValue();
        int peso = spPeso.getValue();

        NotaData.listaNotas.add(new NotaData.Asignatura(asignatura, nota, peso));

        // Limpiar campos para nueva entrada
        txtAsignatura.clear();
        spNota.getValueFactory().setValue(5.0);
        spPeso.getValueFactory().setValue(20);
    }

    @FXML
    private void irASecundary() throws IOException {
        App.setRoot("secondary");
    }
}
