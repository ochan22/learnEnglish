package com.github.ochan22.controller;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class WindowManeger {
    Stage stage;

    public WindowManeger(Stage stage) {
        this.stage = stage;
    }

    public void openScene(String fxmlFileName) {
        System.out.println(fxmlFileName + "へ画面遷移");// log
        try {
            var loader = new FXMLLoader(getClass().getResource(fxmlFileName));
            loader.setControllerFactory(type -> {
                try {
                    return type.getDeclaredConstructor(WindowManeger.class).newInstance(this);
                } catch (Exception e) {
                    throw new RuntimeException("Failed to create controller: " + type.getName(), e);
                }
            });

            var scene = new Scene(loader.load());
            scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());

            stage.setScene(scene);
            stage.setTitle(fxmlFileName);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
