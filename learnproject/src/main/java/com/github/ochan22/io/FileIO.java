package com.github.ochan22.io;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVPrinter;
import org.apache.commons.csv.CSVRecord;

import com.github.ochan22.model.Word;
import com.github.ochan22.model.WordList;

public class FileIO {
    private static final String PATH = "addedWordList.csv";

    private static final CSVFormat format = CSVFormat.DEFAULT.builder()
            .setHeader()
            .setSkipHeaderRecord(true)
            .build();

    public static void writeWord(Word word) {
        try (CSVPrinter printer = new CSVPrinter(new FileWriter(PATH, true), format)) {
            printer.printRecord(word.english(), word.japanese());
            System.out.println("[FileIO]write word: " + word);// log
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void readWordListFile() {
        // ファイルの読み込み
        fileCheck();
        try (Reader data = new FileReader(PATH)) {
            CSVParser parser = format.parse(data);

            // データの追加
            for (CSVRecord record : parser) {
                String en = record.get("english");
                String jp = record.get("japanese");
                WordList.addWord(new Word(en, jp));
                System.out.println("[FileIO]input record: " + record);// log
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void fileCheck() {
        if (Files.notExists(Path.of(PATH))) {
            writeWord(new Word("english", "japanese"));
        }
    }

}
