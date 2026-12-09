package com.kepler.keplerjuego;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class BienvenidaController {

    @FXML private Button btnJugar;

    @FXML
    private void jugar() {
        PrincipalController.nuevaPartida();
        PrincipalController.irA(btnJugar, "pantalla_bienvenida_modal.fxml");
    }
}
