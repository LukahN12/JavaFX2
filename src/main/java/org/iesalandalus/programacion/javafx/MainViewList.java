package org.iesalandalus.programacion.javafx;

import javafx.application.Application;
import javafx.stage.Stage;
import org.iesalandalus.programacion.javafx.controladores.ViewListControlador2;
import org.iesalandalus.programacion.javafx.utilidades.Controladores;

public class MainViewList extends Application {

	@Override
	public void start(Stage escenarioPrincipal) {
//        List<Personaje> personajes = new ArrayList<>();
//
//        personajes.add(new Personaje("Pepe",15));
//        personajes.add(new Personaje("Juan",16));

		ViewListControlador2 ventanaPrincipal = (ViewListControlador2) Controladores.get("/vistas/ViewList2.fxml", "Hola mundo desde JavaFX", null);
//        ventanaPrincipal.setPersonajes(personajes);
		ventanaPrincipal.getEscenario().show();
	}

	public static void main(String[] args) {
		launch(args);
	}
}
