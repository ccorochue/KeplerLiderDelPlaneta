package com.kepler.keplerjuego;

import com.kepler.keplerjuego.model.*;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class PrincipalController {

    // Estado de la partida: static para que todas las pantallas usen el mismo
    static Planeta planeta;
    static Nivel[] niveles;
    static int nivel;
    static int turno;
    static ResultadoDecision resultado;

    static void nuevaPartida() {
        planeta = new Planeta();
        niveles = new Nivel[]{new NivelUno(), new NivelDos(), new NivelTres()};
        nivel = 0;
        turno = 0;
    }

    static void irA(Node nodo, String fxml) {
        try {
            nodo.getScene().setRoot(FXMLLoader.load(
                    PrincipalController.class.getResource("/com/kepler/keplerjuego/view/" + fxml)));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    static void pintarMarcador(Button dinero, Button salud, Button defensa, Button nivelBtn, Button turnoBtn,
                               Circle e1, Circle e2, Circle e3) {
        dinero.setText("" + planeta.getDinero());
        salud.setText(planeta.getSalud() + "/100");
        defensa.setText(planeta.getDefensa() + "/100");
        nivelBtn.setText("Nivel " + niveles[nivel].getNumeroNivel() + " - " + niveles[nivel].getNombre());
        turnoBtn.setText("Turno " + Math.min(turno + 1, 4) + " de 4");
        Circle[] c = {e1, e2, e3};
        for (int i = 0; i < 3; i++) {
            c[i].setFill(i < planeta.getErrores() ? Color.RED : Color.WHITE);
        }
    }

    @FXML private Button btnDinero, btnSalud, btnDefensa, btnNivel, btnTurno;
    @FXML private Circle circuloError1, circuloError2, circuloError3;
    @FXML private Label lblEventoTitulo, lblEventoDescripcion, lblDesc1, lblDesc2, lblDesc3;
    @FXML private Button btnCosto1, btnCosto2, btnCosto3, btnEfecto1, btnEfecto2, btnEfecto3, btnJugar1, btnJugar2, btnJugar3;

    private CartaEvento evento;

    @FXML
    private void initialize() {
        pintarMarcador(btnDinero, btnSalud, btnDefensa, btnNivel, btnTurno, circuloError1, circuloError2, circuloError3);
        evento = niveles[nivel].getEventos().get(turno);
        lblEventoTitulo.setText(evento.getTitulo());
        lblEventoDescripcion.setText(evento.getDescripcion());
        Label[] desc = {lblDesc1, lblDesc2, lblDesc3};
        Button[] costo = {btnCosto1, btnCosto2, btnCosto3};
        Button[] efecto = {btnEfecto1, btnEfecto2, btnEfecto3};
        int dineroActual = planeta.getDinero();
        for (int i = 0; i < 3; i++) {
            CartaOpcion op = evento.getOpciones().get(i);
            desc[i].setText(op.getTitulo());
            costo[i].setText("" + op.getCambioDinero());
            efecto[i].setText("" + op.getCambioSalud());
            if (dineroActual + op.getCambioDinero() < 0) {
                switch (i){
                    case 0:
                        btnJugar1.setDisable(true);
                        break;
                    case 1:
                        btnJugar2.setDisable(true);
                        break;
                    case 2:
                        btnJugar3.setDisable(true);
                }
            }
        }
    }

    @FXML private void jugarCarta1() { jugarCarta(0); }
    @FXML private void jugarCarta2() { jugarCarta(1); }
    @FXML private void jugarCarta3() { jugarCarta(2); }

    private void jugarCarta(int i) {
        CartaOpcion op = evento.getOpciones().get(i);
        planeta.modificarDinero(op.getCambioDinero());
        planeta.modificarSalud(op.getCambioSalud());
        planeta.modificarDefensa(op.getCambioDefensa());
        if (op.esMala()) planeta.registrarError();
        planeta.recibirIngresoTurno();
        turno++;

        Nivel n = niveles[nivel];
        String estado;
        if (n.verificarDesastre(planeta)) estado = "DESASTRE";
        else if (turno < 4) estado = "CONTINUAR";
        else if (!n.verificarVictoria(planeta)) estado = "DESASTRE";
        else if (nivel == 2) estado = "VICTORIA";
        else {
            estado = "NIVEL_COMPLETADO";
            nivel++;
            turno = 0;
            planeta.reiniciarErrores();
        }
        resultado = new ResultadoDecision(op, estado);
        if (btnJugar1.isDisable()) btnJugar1.setDisable(false);
        irA(btnJugar1, "pantalla_principal_modal.fxml");
    }
}
