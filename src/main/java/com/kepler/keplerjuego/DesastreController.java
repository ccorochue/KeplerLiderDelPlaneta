package com.kepler.keplerjuego;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.shape.Circle;

public class DesastreController {

    @FXML private Button btnDinero, btnSalud, btnDefensa, btnNivel, btnTurno, btnVolver;
    @FXML private Circle circuloError1, circuloError2, circuloError3;

    @FXML
    private void initialize() {
        PrincipalController.pintarMarcador(btnDinero, btnSalud, btnDefensa, btnNivel, btnTurno,
                circuloError1, circuloError2, circuloError3);
    }

    @FXML
    private void volverAEmpezar() {
        PrincipalController.nuevaPartida();
        PrincipalController.irA(btnVolver, "pantalla_principal.fxml");
    }
}
