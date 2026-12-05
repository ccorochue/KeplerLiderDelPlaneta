package com.kepler.keplerjuego;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class VictoriaController {

    @FXML private Button btnVolver;

    @FXML
    private void volverAJugar() {
        PrincipalController.irA(btnVolver, "pantalla_bienvenida.fxml");
    }
}
