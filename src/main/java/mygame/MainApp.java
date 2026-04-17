package mygame;

import com.almasb.fxgl.app.GameApplication;
import com.almasb.fxgl.app.GameSettings;
import mygame.entities.GameFactory;

import static com.almasb.fxgl.dsl.FXGL.*;

import javafx.scene.input.KeyCode;

public class MainApp extends GameApplication {

    boolean isPlaying = true;
    int movementChoice = 0;

    @Override
    protected void initSettings(GameSettings settings) {
        settings.setTitle("Simple RPG");
        settings.setWidth(800);
        settings.setHeight(600);
    }

    @Override
    protected void initGame() {
        getGameWorld().addEntityFactory(new GameFactory());

        spawn("player", 400, 300);
        spawn("enemy", 200, 200);
    }

    @Override
    protected void initInput() {
        onKey(KeyCode.W, () -> getPlayer().translateY(-3));
        onKey(KeyCode.S, () -> getPlayer().translateY(3));
        onKey(KeyCode.A, () -> getPlayer().translateX(-3));
        onKey(KeyCode.D, () -> getPlayer().translateX(3));
    }

    private com.almasb.fxgl.entity.Entity getPlayer() {
        return getGameWorld().getEntitiesByType(EntityType.PLAYER).get(0);
    }

    @Override
    protected void initPhysics() {
        onCollisionBegin(EntityType.PLAYER, EntityType.ENEMY, (player, enemy) -> {
            player.getComponent(mygame.components.PlayerComponent.class).damage(10);
        });
    }

    public static void main(String[] args) {
        launch(args);
    }
}