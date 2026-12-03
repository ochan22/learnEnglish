package com.github.ochan22.model;

import java.util.ArrayList;

public class WordList {

    private static ArrayList<Word> wordList = new ArrayList<Word>();

    private WordList() {
    }

    public static void addWord(String english, String japanese) {
        wordList.add(new Word(english, japanese));
    }

    public static void addWord(Word word) {
        wordList.add(word);
    }

    public static ArrayList<Word> getWordList(){
        return wordList;
    }

}
