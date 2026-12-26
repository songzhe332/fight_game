package com.game.place;

import com.game.Constants;
import com.game.Game;
import com.game.item.AntiRadiationClothe;
import com.game.item.Item;

/**
 * 森林会在一段时间后被核弹袭击
 */
public class Forest extends Place{
    private boolean isInForest;
    private boolean nuked;
    public Forest(String name) {
        super(name);
    }

    @Override
    public void doAction() {
        Action action = this::nukeAttack;
        action.use();
    }

    public void nukeAttack(){
        isInForest = true;
        while(isInForest){
            System.out.println("1 等待、2 离开");
            int input = Integer.parseInt(Constants.SCANNER.nextLine());
            switch (input){
                case 1 -> waitForNuke();
                case 2 -> isInForest = false;
            }
        }
    }

    public void waitForNuke(){
        if(Constants.RANDOM.nextInt(100) <= 5){
            System.out.println(getName() + "被核弹袭击了");
            if(!hasClothe()) {
                Game.getGame().getTurn().getControllablesInTeam().forEach(controllable -> controllable.setHp(0.0f));
            }
            nuked = true;
            ((Market)Game.getGame().getPlace(Market.class)).unlockItem(new AntiRadiationClothe(15,"防辐射服"));
            Game.getGame().makeSin(5,false);
        }
        else {
            System.out.println("啥也没发生");
        }
    }

    public boolean hasClothe(){
        for(Item item : Game.getGame().getPlayer().getInventory().getItems()){
            if(item instanceof AntiRadiationClothe){
                return true;
            }
        }
        return false;
    }

    @Override
    public void enter() {
        super.enter();
        isInForest = true;
    }

    public boolean isNuked() {
        return nuked;
    }
}
