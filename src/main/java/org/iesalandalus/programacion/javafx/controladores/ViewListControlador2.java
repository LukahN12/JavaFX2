package org.iesalandalus.programacion.javafx.controladores;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import org.iesalandalus.programacion.javafx.entidades.Personaje;
import org.iesalandalus.programacion.javafx.utilidades.Controlador;
import java.util.List;

public class ViewListControlador2 extends Controlador {

    @FXML
    private ListView<Personaje> caja;

    @FXML
    private Label texto;

    @FXML
    void initialize(){
        caja.getSelectionModel().selectedItemProperty().addListener((ob,ov,nv) -> mostrarTexto(nv));
    }

    public void setPersonajes(List<Personaje> personajes){
        caja.setItems(FXCollections.observableArrayList(personajes));
    }


    public void mostrarTexto(Personaje nv){
        texto.setText("Has elegido a: " + nv.getNombre());
    }
}