package com.example.gameweb.service;

import com.example.gameweb.exception.GameNotFoundException;
import com.example.gameweb.model.Game;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class GameService {

    private final ConcurrentHashMap<Long, Game> gameStore = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public List<Game> findAll() {
        return new ArrayList<>(gameStore.values());
    }

    public Game findById(Long id) {
        Game game = gameStore.get(id);
        if (game == null) {
            throw new GameNotFoundException(id);
        }
        return game;
    }

    public Game create(Game game) {
        long id = idGenerator.getAndIncrement();
        Game saved = new Game(id, game.getName(), game.getGenre(), game.getMaxPlayers(), game.getPlatform());
        gameStore.put(id, saved);
        return saved;
    }

    public Game update(Long id, Game game) {
        if (!gameStore.containsKey(id)) {
            throw new GameNotFoundException(id);
        }

        Game updated = new Game(id, game.getName(), game.getGenre(), game.getMaxPlayers(), game.getPlatform());
        gameStore.put(id, updated);
        return updated;
    }

    public void delete(Long id) {
        Game removed = gameStore.remove(id);
        if (removed == null) {
            throw new GameNotFoundException(id);
        }
    }
}
