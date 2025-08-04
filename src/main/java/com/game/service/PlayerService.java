package com.game.service;

import com.game.entity.Player;
import com.game.entity.Profession;
import com.game.entity.Race;
import com.game.repository.PlayerRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Date;
import java.util.List;

import static java.util.Objects.isNull;
import static java.util.Objects.nonNull;

@Slf4j
@Service
public class PlayerService {
    private final PlayerRepository playerRepository;

    public PlayerService(@Autowired PlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
        log.info("new PlayerService");
    }

    public List<Player> getAll(int pageNumber, int pageSize) {
        List<Player> players = playerRepository.getAll(pageNumber, pageSize);
        log.info("Get all players:  {}", players.size());
        return players;
    }

    public Integer getAllCount() {
        Integer count = playerRepository.getAllCount();
        log.info("Count players:  {}", count);
        return count;
    }

    public Player createPlayer(String name, String title, Race race, Profession profession, long birthday, boolean banned, int level) {
        Player player = new Player();
        player.setName(name);
        player.setTitle(title);
        player.setRace(race);
        player.setProfession(profession);
        player.setBirthday(new Date(birthday));
        player.setBanned(banned);
        player.setLevel(level);
        Player saved = playerRepository.save(player);
        log.info("Created: {}", saved);
        return saved;
    }

    public Player updatePlayer(long id, String name, String title, Race race, Profession profession, Boolean banned) {
        Player player = playerRepository.findById(id).orElse(null);
        if (isNull(player)) {
            return null;
        }

        boolean needUpdate = false;

        //noinspection deprecation
        if (!StringUtils.isEmpty(name) && name.length() <= 12) {
            player.setName(name);
            needUpdate = true;
        }
        //noinspection deprecation
        if (!StringUtils.isEmpty(title) && title.length() <= 30) {
            player.setTitle(title);
            needUpdate = true;
        }
        if (nonNull(race)) {
            player.setRace(race);
            needUpdate = true;
        }
        if (nonNull(profession)) {
            player.setProfession(profession);
            needUpdate = true;
        }

        if (nonNull(banned)) {
            player.setBanned(banned);
            needUpdate = true;
        }

        if (needUpdate) {
            playerRepository.update(player);
            log.info("Updated: {}", player);
        }

        return player;
    }

    public Player delete(long id) {
        Player player = playerRepository.findById(id).orElse(null);
        if (isNull(player)) {
            return null;
        }

        playerRepository.delete(player);
        log.info("Deleted: {}", player);
        return player;
    }
}