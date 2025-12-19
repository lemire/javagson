package fr.example.gson;

import com.google.gson.Gson;

public class App {
    public static void main(String[] args) throws Exception {
        Person person = new Person("Jean Dupont", 30);

        // Sérialisation JSON
        Gson gson = new Gson();
        String json = gson.toJson(person);
        System.out.println("JSON: " + json);

        // Désérialisation JSON
        Person fromJson = gson.fromJson(json, Person.class);
        System.out.println("Depuis JSON: " + fromJson);
    }
}