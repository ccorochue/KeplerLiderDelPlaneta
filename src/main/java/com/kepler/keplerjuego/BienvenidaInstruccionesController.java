package com.kepler.keplerjuego;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class BienvenidaInstruccionesController {

    @FXML private Button btnJugar;

    @FXML
    private void jugar() {
        PrincipalController.nuevaPartida();
        PrincipalController.irA(btnJugar, "pantalla_principal.fxml");
    }
}
