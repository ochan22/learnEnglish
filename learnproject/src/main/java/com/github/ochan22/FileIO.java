package com.github.ochan22;

import java.io.FileReader;
import java.io.Reader;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import com.github.ochan22.model.Word;
import com.github.ochan22.model.WordList;

public class FileIO {
    private final CSVFormat format = CSVFormat.DEFAULT.builder()
            .setHeader()
            .setSkipHeaderRecord(true)
            .build();

    private final String PATH = "addedWordList.csv";

    public void write() {

    }

    public void readWordListFile() {
        // ファイルの読み込み
        try (Reader data = new FileReader(PATH)) {
            CSVParser parser = format.parse(data);

            // データの追加
            for (CSVRecord record : parser) {
                System.out.println("[FileIO]record: " + record);// log
                String en = record.get("英語");
                String jp = record.get("日本語");
                WordList.addWord(new Word(en, jp));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
