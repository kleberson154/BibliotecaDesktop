package org.kleberson.bibliotecav2;

import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TabPane;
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
        VBox root = fxmlLoader.load();

        BibliotecaController controller = fxmlLoader.getController();
        ArrayList<Livro> livros = new ArrayList<>();
        Livro livro1 = new Livro("O Senhor dos Anéis", "J.R.R. Tolkien", "978-0261102385", "1 edicao");
        livros.add(livro1);
        ArrayList<Emprestimo> emprestimos = new ArrayList<>();
        controller.setLivros(livros);
        controller.setEmprestimos(emprestimos);
        controller.carregarLivros(livros);

        primaryStage.setTitle("Biblioteca");
        primaryStage.setScene(new Scene(root, 800, 600));
        primaryStage.sizeToScene();
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}