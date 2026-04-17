package mygame.components;

import com.almasb.fxgl.entity.component.Component;

public class PlayerComponent extends Component {

    private int hp = 100;

    public void damage(int amount) {
        hp -= amount;
        System.out.println("Player HP: " + hp);
    }
}