package com.kepler.keplerjuego;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.shape.Circle;

public class SubirNivelController {

    @FXML private Button btnDinero, btnSalud, btnDefensa, btnNivel, btnTurno, btnContinuar;
    @FXML private Circle circuloError1, circuloError2, circuloError3;

    @FXML
    private void initialize() {
        PrincipalController.pintarMarcador(btnDinero, btnSalud, btnDefensa, btnNivel, btnTurno,
                circuloError1, circuloError2, circuloError3);
    }

    @FXML
    private void continuar() {
        PrincipalController.irA(btnContinuar, "pantalla_principal.fxml");
    }
}
