package org.test.wizardlyapp;


public class User {
    String name;
    String info;
    int faculty;
    String actor;
    String image;

    public User(String name, String info, int faculty, String actor, String image) {
        this.name = name;
        this.info = info;
        this.faculty = faculty;
        this.actor = actor;
        this.image = image;
    }

    public String getName() {
        return name;
    }

    public String getActor() {
        return actor;
    }

    public String getImage() {
        if (image == null || image.isEmpty()) {
            return "https://i.postimg.cc/GtXMyXDQ/default-image.png";
        } else {
            return image;
        }
    }
}
