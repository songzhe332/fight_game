package com.game.item;

import com.game.Game;

public class Bomb extends Item{
    public Bomb(float price, String name) {
        super(price, name,true);
    }

    @Override
    public boolean use() {
        if(super.use()){
            Game.getGame().getTurn().getEnemies().forEach(enemy -> enemy.setHp(enemy.getHp() - 5));
            Game.getGame().getTurn().getControllablesInTeam().forEach(controllable -> controllable.setHp(controllable.getHp() - 10));
            System.out.println("炸弹爆炸了");
            return true;
        }
        return false;
    }
}
