package org.test.wizardlyapp;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import org.test.mysuperapp.R;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Character {
    private String name;
    private String gender;
    private boolean hogwartsStudent;
    private String dateOfBirth;
    private String actor;
    private String house;
    private String image;
    private String patronus;
    private String ancestry;

    @JsonCreator
    public Character(@JsonProperty("name") String name,
                     @JsonProperty("gender") String gender,
                     @JsonProperty("hogwartsStudent") boolean hogwartsStudent,
                     @JsonProperty("dateOfBirth") String dateOfBirth,
                     @JsonProperty("actor") String actor,
                     @JsonProperty("house") String house,
                     @JsonProperty("image") String image,
                     @JsonProperty("patronus") String patronus,
                     @JsonProperty("ancestry") String ancestry) {
        this.name = name;
        this.gender = gender;
        this.hogwartsStudent = hogwartsStudent;
        this.dateOfBirth = dateOfBirth;
        this.actor = actor;
        this.house = house;
        this.image = image;
        this.patronus = patronus;
        this.ancestry = ancestry;
    }

    // Add getters
    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public boolean isStudent() {
        return hogwartsStudent;
    }

    public String getActor() {
        if (actor == null || actor.isEmpty()) {
            return "Неизвестно";
        } else {
            return actor;

        }
    }

    public String getImage() {
        if (image == null || image.isEmpty()) {
            return "https://i.postimg.cc/GtXMyXDQ/default-image.png";
        } else {
            return image;
        }
    }


    public String getHouse() {
        return house;
    }

    public String getInfo() {
        String formattedBirthDate = formatDateOfBirth(dateOfBirth);
        String ancestryInfo = (ancestry == null || ancestry.isEmpty()) ? "Неизвестно" : ancestry; // Проверка ancestry
        String patronusInfo = (patronus == null || patronus.isEmpty()) ? "Неизвестно" : patronus; // Проверка patronus
        String actorInfo = (actor == null || actor.isEmpty()) ? "Неизвестно" : actor;
        String birthInfo = (dateOfBirth == null || dateOfBirth.isEmpty()) ? "Неизвестно" : formattedBirthDate;

        return " ϟ Происхождение: " + ancestryInfo +
                "\n ϟ Актер: " + actorInfo +
                "\n ϟ Патронус: " + patronusInfo +
                "\n ϟ Дата рождения: " + birthInfo;

    }

    private String formatDateOfBirth(String dateOfBirth) {
        String inputFormat = "dd-MM-yyy";// Входной формат
        String outputFormat = "dd MMMM yyyy 'года'"; // Желаемый выходной формат

        if (dateOfBirth == null || dateOfBirth.isEmpty()) {
            return "Неизвестно";
        }

        try {
            SimpleDateFormat sdfInput = new SimpleDateFormat(inputFormat, Locale.ENGLISH);
            SimpleDateFormat sdfOutput = new SimpleDateFormat(outputFormat, new Locale("ru")); // Указываем локаль для русского

            // Парсинг даты
            Date date = sdfInput.parse(dateOfBirth);
            return sdfOutput.format(date);
        } catch (ParseException e) {
            e.printStackTrace();
            return dateOfBirth;
        }
    }
}
