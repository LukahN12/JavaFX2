package org.iesalandalus.programacion.javafx;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
import org.iesalandalus.programacion.javafx.controladores.ViewListControlador2;
import org.iesalandalus.programacion.javafx.utilidades.Controlador;
import org.iesalandalus.programacion.javafx.utilidades.Controladores;
import org.iesalandalus.programacion.javafx.utilidades.Dialogos;

public class Main extends Application {

	@Override
	public void start(Stage escenarioPrincipal) {
		Controlador ventanaPrincipal = Controladores.get("/vistas/Dialogo1.fxml", "Hola mundo desde JavaFX", null);
        ventanaPrincipal.getEscenario().setOnCloseRequest(this::salida);
		ventanaPrincipal.getEscenario().show();
	}

    public void salida(WindowEvent e){
        Stage padre = (Stage) e.getSource();
        if (Dialogos.mostrarDialogoConfirmacion("Salir", "¿Estas seguro de que quieres salir?", padre)){
            padre.close();
        } else {
            e.consume();
        }
    }

	public static void main(String[] args) {
		launch(args);
	}
}
