package org.iesalandalus.programacion.javafx.controladores;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import org.iesalandalus.programacion.javafx.utilidades.Controlador;

public class ChoiceBoxControlador extends Controlador {
    @FXML
    private ChoiceBox<String> cbOpciones;

    @FXML
    void initialize(){
        cbOpciones.setItems(FXCollections.observableArrayList("Alfajor","Pimiento","Rucula","Zanahoria","Manzanas","Pepinos","Calabazines"));
        cbOpciones.getSelectionModel().select("Pimiento");
        cbOpciones.valueProperty().addListener((ob,ov,nv) -> mostrarTexto());
    }

    @FXML
    private Label texto;

    public void mostrarTexto(){
        String seleccion = cbOpciones.valueProperty().getValue();
        texto.setText("Has seleccionado: " + seleccion);
    }

}
