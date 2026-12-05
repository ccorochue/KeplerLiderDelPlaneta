package com.kepler.keplerjuego;

import com.kepler.keplerjuego.model.CartaOpcion;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.shape.Circle;

public class ResultadoController {

    @FXML private Button btnDinero, btnSalud, btnDefensa, btnNivel, btnTurno;
    @FXML private Circle circuloError1, circuloError2, circuloError3;
    @FXML private Label lblTitulo, lblMensaje;
    @FXML private Button btnCambioDinero, btnCambioSalud, btnContinuar;

    @FXML
    private void initialize() {
        PrincipalController.pintarMarcador(btnDinero, btnSalud, btnDefensa, btnNivel, btnTurno,
                circuloError1, circuloError2, circuloError3);
        CartaOpcion op = PrincipalController.resultado.getOpcionElegida();
        lblTitulo.setText(PrincipalController.resultado.getTitulo());
        lblMensaje.setText(op.getDescripcion());
        btnCambioDinero.setText("" + op.getCambioDinero());
        btnCambioSalud.setText("" + op.getCambioSalud());
    }

    @FXML
    private void continuar() {
        String estado = PrincipalController.resultado.getEstado();
        if (estado.equals("NIVEL_COMPLETADO")) PrincipalController.irA(btnContinuar, "pantalla_subir_nivel_modal.fxml");
        else if (estado.equals("DESASTRE")) PrincipalController.irA(btnContinuar, "pantalla_desastre_modal.fxml");
        else if (estado.equals("VICTORIA")) PrincipalController.irA(btnContinuar, "pantalla_victoria.fxml");
        else PrincipalController.irA(btnContinuar, "pantalla_principal.fxml");
    }
}
