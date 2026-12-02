package com.github.ochan22.model;

import java.util.ArrayList;

public class WordList {

    private static ArrayList<Word> words = new ArrayList<Word>();

    private WordList() {
    }

    public static void addWord(String english, String japanese) {
        words.add(new Word(english, japanese));
    }

    public static void addWord(Word word) {
        words.add(word);
    }

    public static ArrayList<Word> getWords(){
        return words;
    }

}
