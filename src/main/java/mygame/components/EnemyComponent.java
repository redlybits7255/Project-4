package mygame.components;

import com.almasb.fxgl.entity.component.Component;
import mygame.EntityType;

import static com.almasb.fxgl.dsl.FXGL.getGameWorld;
import static com.almasb.fxgl.dsl.FXGL.random;

public class EnemyComponent extends Component {

    int movementChoice = 0;
    private double timer = 0;
    private State state = State.IDLE;

    private enum State {
        IDLE, CHASE
    }

    @Override
    public void onUpdate(double tpf) {
        var player = getGameWorld().getEntitiesByType(EntityType.PLAYER).get(0);

        double distance = entity.distance(player);

        if (distance < 200) {
            state = State.CHASE;
        } else {
            state = State.IDLE;
        }

        switch (state) {
            case CHASE:
                moveToward(tpf);
                break;
            case IDLE:
                timer += tpf;

                // Change movement every 1 second
                if (timer >= .5) {
                    movementChoice = random(1, 6);
                    timer = 0;
                }

                switch (movementChoice) {
                    case 1:
                        entity.translateY(-3);
                        break;
                    case 2:
                        entity.translateY(3);
                        break;
                    case 3:
                        entity.translateX(-3);
                        break;
                    case 4:
                        entity.translateX(3);
                        break;
                    case 5:
                        // this is what we like to call, waiting
                        break;
                }
                break;
        }
    }

    private void moveToward(double tpf) {
        double dx = getPlayer().getX() - entity.getX();
        double dy = getPlayer().getY() - entity.getY();

        double speed = 100 * tpf;

        entity.translate(
                Math.signum(dx) * speed,
                Math.signum(dy) * speed
        );
    }

    private com.almasb.fxgl.entity.Entity getPlayer() {
        return getGameWorld().getEntitiesByType(EntityType.PLAYER).get(0);
    }
}