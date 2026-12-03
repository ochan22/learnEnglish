package com.github.ochan22.controller;

import java.util.ArrayList;

import com.github.ochan22.model.Word;
import com.github.ochan22.model.WordList;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;

public class MainController {
    @FXML
    private Label questionLabel;

    @FXML
    private TextField answerField;

    @FXML
    private Button answerButton;

    @FXML
    private Label resultLabel;

    @FXML
    private Label collectLabel;

    @FXML
    private Label totalResultLabel;

    @FXML
    private Button addQuestionButton;

    @FXML
    private RadioButton toJapaneseRadio;

    @FXML
    private RadioButton toEnglishRadio;

    private WindowManeger windowManeger;
    private ArrayList<Word> wordList;

    private String nowCollect;
    private int totalQuestionCnt;
    private int totalCollectCnt;

    public MainController(WindowManeger windowManeger) {
        this.windowManeger = windowManeger;
    }

    @FXML
    private void initialize() {
        makeQuestion();
        wordList = WordList.getWordList();

        answerButton.setOnAction(_ -> {
            checkAnswer();
        });
        answerField.setOnAction(_ -> {
            checkAnswer();
        });

        toJapaneseRadio.setOnAction(_ -> {
            makeQuestion();
        });
        toEnglishRadio.setOnAction(_ -> {
            makeQuestion();
        });

        addQuestionButton.setOnAction(_ -> {
            windowManeger.openScene("addWord.fxml");
        });

    }

    // 出題
    private void makeQuestion() {
        wordList = WordList.getWordList();

        // ランダムなワードを取得
        if (wordList == null || wordList.size() <= 0) {
            questionLabel.setText("-");
            return;
        }
        int QIndex = (int) (Math.random() * wordList.size());
        Word word = wordList.get(QIndex);

        String jaWord = word.japanese();
        String enWord = word.english();
        String question = "-";
        String collect = "-";

        //言語設定ごとに問題と正解を設定
        if (toJapaneseRadio.selectedProperty().getValue() == true) {
            question = enWord;
            collect = jaWord;
        } else if (toEnglishRadio.selectedProperty().get() == true) {
            question = jaWord;
            collect = enWord;
        }

        questionLabel.setText(question);
        nowCollect = collect;

        System.out.println("問題:" + word.english() + ", 正解:" + word.japanese());// log
    }

    // 解答確認
    private void checkAnswer() {
        String answer = answerField.getText();

        if (answer.isEmpty())
            return;
        if (answer.equals(nowCollect)) {
            resultLabel.setText("o");
            totalCollectCnt++;
        } else {
            resultLabel.setText("x");
        }
        totalQuestionCnt++;

        collectLabel.setText(nowCollect);
        answerField.clear();

        System.out.println("正解:" + nowCollect + ", 解答:" + answer);// log
        updateTotalResult();
        makeQuestion();
    }

    // 累計結果の更新
    private void updateTotalResult() {
        String totalResultText = "正解数 " + totalCollectCnt + "/" + totalQuestionCnt;
        totalResultLabel.setText(totalResultText);
    }
}
