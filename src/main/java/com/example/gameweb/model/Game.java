package com.example.gameweb.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class Game {

    private Long id;

    @NotBlank(message = "name must not be blank")
    private String name;

    @NotBlank(message = "genre must not be blank")
    private String genre;

    @NotNull(message = "maxPlayers is required")
    @Min(value = 1, message = "maxPlayers must be at least 1")
    @Max(value = 1000, message = "maxPlayers must be at most 1000")
    private Integer maxPlayers;

    @NotBlank(message = "platform must not be blank")
    private String platform;

    public Game() {
    }

    public Game(Long id, String name, String genre, Integer maxPlayers, String platform) {
        this.id = id;
        this.name = name;
        this.genre = genre;
        this.maxPlayers = maxPlayers;
        this.platform = platform;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public Integer getMaxPlayers() {
        return maxPlayers;
    }

    public void setMaxPlayers(Integer maxPlayers) {
        this.maxPlayers = maxPlayers;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }
}
