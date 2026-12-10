package com.github.ochan22;

import java.io.IOException;

import com.github.ochan22.controller.WindowManeger;
import com.github.ochan22.io.FileIO;

import javafx.application.Application;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FileIO.readWordListFile();
        var windowManeger = new WindowManeger(stage);
        windowManeger.openScene("main.fxml");
    }

}
