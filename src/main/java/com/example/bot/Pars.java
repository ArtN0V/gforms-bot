package com.example.bot;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Pars {
    private final String answers_for_3_words = "/home/Artyom/IdeaProjects/GFormsBot/src/main/java/com/example/bot/AnswersFor3Words";
    private final String answers_for_move = "/home/Artyom/IdeaProjects/GFormsBot/src/main/java/com/example/bot/AnswersForMove";

    private List<String> answersFor3Words;
    private List<String> answersForMove;

    public Pars() throws IOException {
        this.answersFor3Words = getAnswersFromFile(answers_for_3_words);
        this.answersForMove = getAnswersFromFile(answers_for_move);
    }



    private List<String> getAnswersFromFile(String path) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(path));
        String str;

        ArrayList<String> list = new ArrayList<String>();
        while ((str = reader.readLine()) != null) {
            if (!str.isEmpty()) {
                list.add(str);
            }
        }

        return list;
    }

    public String get3Words() throws IOException {
        if (answersFor3Words.isEmpty()) {
            answersFor3Words = getAnswersFromFile(answers_for_3_words);
        }

        String answer = answersFor3Words.get(0);
        answersFor3Words.remove(0);

        return answer;
    }

    public String getLocation() {
        Random random = new Random();
        int randomLocationNumb = random.nextInt(answersForMove.size());

        return answersForMove.get(randomLocationNumb);
    }
}
