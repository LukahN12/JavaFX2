package org.iesalandalus.programacion.javafx.controladores;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import org.iesalandalus.programacion.javafx.entidades.Personaje;
import org.iesalandalus.programacion.javafx.utilidades.Controlador;

import java.util.ArrayList;

public class ViewListControlador extends Controlador {

    @FXML
    private ListView<String> caja;

    @FXML
    private Label texto;

    @FXML
    void initialize(){
        caja.setItems(FXCollections.observableArrayList(
                "Red", "Maroon", "Pink", "PaleVioletRed", "Moccasin",
                "Orange", "Wheat", "Peru", "SaddleBrown", "LightYellow",
                "Gold", "LawnGreen", "Green", "Aquamarine", "Teal",
                "CornflowerBlue", "MidnightBlue", "Violet", "DarkMagenta", "Indigo")
        );
        caja.getSelectionModel().select("Orange");
        caja.getSelectionModel().selectedItemProperty().addListener((ob,ov,nv) -> mostrarTexto(nv));
    }

    public void mostrarTexto(String nv){
        texto.setText("Has elegido la opción: " + nv);
        texto.setStyle("-fx-text-fill: " + nv + ";");
    }
}
