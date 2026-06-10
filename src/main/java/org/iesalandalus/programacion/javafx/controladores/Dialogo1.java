package org.iesalandalus.programacion.javafx.controladores;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.stage.Stage;
import org.iesalandalus.programacion.javafx.utilidades.Controlador;
import org.iesalandalus.programacion.javafx.utilidades.Dialogos;

public class Dialogo1 extends Controlador {

    @FXML
    void pulsado(ActionEvent evento){
        Stage ventana = getEscenario();
        if (Dialogos.mostrarDialogoConfirmacion("Salir", "¿Estas seguro de que quieres salir?", padre)) {
            ventana.close();
        }
    }
}
