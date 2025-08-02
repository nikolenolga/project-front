package com.game.controller;

import com.game.entity.Profession;
import com.game.entity.Race;

public class PlayerInfo {
    public Long id;
    public String name;
    public String title;
    public Race race;
    public Profession profession;
    public Long birthday;
    public Boolean banned;
    public Integer level;

    @Override
    public String toString() {
        return "PlayerInfo{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", title='" + title + '\'' +
                ", race=" + race +
                ", profession=" + profession +
                ", birthday=" + birthday +
                ", banned=" + banned +
                ", level=" + level +
                '}';
    }
}