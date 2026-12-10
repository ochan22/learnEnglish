package com.github.ochan22;

import java.io.IOException;

import com.github.ochan22.controller.WindowManeger;

import javafx.application.Application;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        new FileIO().readWordListFile();
        var windowManeger = new WindowManeger(stage);
        windowManeger.openScene("main.fxml");
    }

}
