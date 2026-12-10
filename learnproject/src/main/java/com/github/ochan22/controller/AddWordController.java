package com.github.ochan22.controller;

import com.github.ochan22.io.FileIO;
import com.github.ochan22.model.Word;
import com.github.ochan22.model.WordList;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class AddWordController {
    @FXML
    private Button returnButton;

    @FXML
    private TextField englishField;

    @FXML
    private TextField japaneseField;

    @FXML
    private Button addButton;

    WindowManeger windowManeger;

    public AddWordController(WindowManeger windowManeger) {
        this.windowManeger = windowManeger;
    }

    @FXML
    private void initialize() {

        addButton.setOnAction(_ -> {
            String en = englishField.getText();
            String ja = japaneseField.getText();
            if (en.isEmpty() || ja.isEmpty())
                return;
            Word word = new Word(en, ja);
            WordList.addWord(word);
            FileIO.writeWord(word);
            System.out.println("単語追加 英語:" + en + ", 日本語:" + ja);//log
            englishField.clear();
            japaneseField.clear();

        });

        returnButton.setOnAction(_ -> {
            windowManeger.openScene("main.fxml");
        });
    }
}