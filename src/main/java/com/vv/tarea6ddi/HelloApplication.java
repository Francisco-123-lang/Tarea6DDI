package com.vv.tarea6ddi;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    public static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        //Materiales para botones
        Button botonEntrar = new Button("Entrar");

        Button botonSalir = new Button("Registrar");


        //Materiales para root
        HBox botones = new HBox(botonEntrar, botonSalir);
        botones.setAlignment(Pos.CENTER);
        botones.setSpacing(10);

        Text titulo = new Text("LOGIN DAM");
        titulo.setFont(new Font(30));

        Text usuario = new Text("Usuario");
        TextField usuarioField = new TextField();
        Text clave = new Text("Contraseña");
        PasswordField claveField = new PasswordField();


        VBox root = new VBox();
        root.getChildren().addAll(titulo, usuario, usuarioField, clave, claveField, botones);
        root.setSpacing(20);
        root.setAlignment(Pos.CENTER);

        VBox.setMargin(usuarioField, new Insets(0, 60, 0, 60));
        VBox.setMargin(claveField, new Insets(0, 60, 0, 60));
        VBox.setMargin(titulo, new Insets(0, 0, 30, 0));


        scene = new Scene(root, 350, 300);
        stage.setScene(scene);
        stage.show();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}
