package mygame.entities;

import com.almasb.fxgl.entity.Entity;
import com.almasb.fxgl.entity.EntityFactory;
import com.almasb.fxgl.entity.Spawns;
import mygame.EntityType;
import mygame.components.PlayerComponent;
import mygame.components.EnemyComponent;

import static com.almasb.fxgl.dsl.FXGL.*;

public class GameFactory implements EntityFactory {

    @Spawns("player")
    public Entity newPlayer(com.almasb.fxgl.entity.SpawnData data) {
        return entityBuilder(data)
                .type(EntityType.PLAYER)
                .view("player.png")
                .with(new PlayerComponent())
                .build();
    }

    @Spawns("enemy")
    public Entity newEnemy(com.almasb.fxgl.entity.SpawnData data) {
        return entityBuilder(data)
                .type(EntityType.ENEMY)
                .view("enemy.png")
                .with(new EnemyComponent())
                .build();
    }
}