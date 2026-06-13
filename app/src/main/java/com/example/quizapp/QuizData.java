package com.example.quizapp;

import java.util.HashMap;
import java.util.Map;

public class QuizData {

    public static final String[] CATEGORIES = {"Science", "History", "Sports", "Technology"};
    public static final String[] CAT_ICONS  = {"🔬", "📜", "⚽", "💻"};

    public static Map<String, Question[]> getAllQuestions() {
        Map<String, Question[]> map = new HashMap<>();

        map.put("Science", new Question[]{
                new Question("What planet is closest to the Sun?",
                        new String[]{"Earth", "Venus", "Mercury", "Mars"}, "Mercury"),
                new Question("What gas do plants absorb from the atmosphere?",
                        new String[]{"Oxygen", "Nitrogen", "Carbon Dioxide", "Hydrogen"}, "Carbon Dioxide"),
                new Question("What is the chemical symbol for water?",
                        new String[]{"WO", "H2O", "HO2", "W2O"}, "H2O"),
                new Question("How many bones are in the adult human body?",
                        new String[]{"186", "206", "226", "246"}, "206"),
                new Question("What force keeps planets in orbit around the Sun?",
                        new String[]{"Magnetism", "Friction", "Gravity", "Electricity"}, "Gravity"),
        });

        map.put("History", new Question[]{
                new Question("Who was the first President of the United States?",
                        new String[]{"Abraham Lincoln", "Thomas Jefferson", "George Washington", "John Adams"}, "George Washington"),
                new Question("In which year did World War II end?",
                        new String[]{"1943", "1944", "1945", "1946"}, "1945"),
                new Question("Which empire was Julius Caesar a part of?",
                        new String[]{"Greek", "Ottoman", "Roman", "Persian"}, "Roman"),
                new Question("Where did the Industrial Revolution begin?",
                        new String[]{"France", "USA", "Germany", "England"}, "England"),
                new Question("Who painted the Mona Lisa?",
                        new String[]{"Michelangelo", "Raphael", "Leonardo da Vinci", "Donatello"}, "Leonardo da Vinci"),
        });

        map.put("Sports", new Question[]{
                new Question("How many players are on a soccer team on the field?",
                        new String[]{"9", "10", "11", "12"}, "11"),
                new Question("In which sport is 'love' used as a score?",
                        new String[]{"Badminton", "Tennis", "Squash", "Table Tennis"}, "Tennis"),
                new Question("How many rings are on the Olympic flag?",
                        new String[]{"4", "5", "6", "7"}, "5"),
                new Question("Which country hosted the 2016 Summer Olympics?",
                        new String[]{"China", "UK", "Brazil", "Japan"}, "Brazil"),
                new Question("In cricket, how many balls are in a standard over?",
                        new String[]{"4", "5", "6", "8"}, "6"),
        });

        map.put("Technology", new Question[]{
                new Question("What does 'CPU' stand for?",
                        new String[]{"Central Processing Unit", "Computer Personal Unit", "Central Program Utility", "Core Processing Unit"}, "Central Processing Unit"),
                new Question("Which company created Android?",
                        new String[]{"Apple", "Microsoft", "Google", "Samsung"}, "Google"),
                new Question("What does 'HTML' stand for?",
                        new String[]{"HyperText Markup Language", "High-Level Text Machine Language", "HyperText Machine Logic", "Home Tool Markup Language"}, "HyperText Markup Language"),
                new Question("Which language is called the language of the web?",
                        new String[]{"Python", "Java", "C++", "JavaScript"}, "JavaScript"),
                new Question("What does 'RAM' stand for?",
                        new String[]{"Read Access Memory", "Random Access Memory", "Rapid Access Module", "Read And Modify"}, "Random Access Memory"),
        });

        return map;
    }
}