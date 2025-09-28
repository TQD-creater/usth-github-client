package com.usth.githubclient.models;

public class User {
    private String login;
    private String name;
    private String bio;
    private String avatar_url;

    public String getLogin() { return login; }
    public String getName() { return name; }
    public String getBio() { return bio; }
    public String getAvatar_url() { return avatar_url; }

    public void setLogin(String login) { this.login = login; }
    public void setName(String name) { this.name = name; }
    public void setBio(String bio) { this.bio = bio; }
    public void setAvatar_url(String avatar_url) { this.avatar_url = avatar_url; }
}
