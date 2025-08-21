package org.kleberson.bibliotecav2;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.kleberson.bibliotecav2.controller.BibliotecaController;
import org.kleberson.bibliotecav2.model.Emprestimo;
import org.kleberson.bibliotecav2.model.Livro;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

public class HelloApplication extends Application {


    @Override
    public void start(Stage primaryStage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        primaryStage.setTitle("Biblioteca");
        primaryStage.setScene(new Scene(fxmlLoader.load(), 600, 400));
        primaryStage.sizeToScene();
        primaryStage.show();

        ArrayList<Livro> livros = new ArrayList<>();
        ArrayList<Emprestimo> emprestimos = new ArrayList<>();
        BibliotecaController controller = fxmlLoader.getController();
        controller.setLivros(livros);
        controller.setEmprestimos(emprestimos);

    }

    public static void main(String[] args) {
        launch();
    }
}