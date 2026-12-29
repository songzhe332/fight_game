package com.game.unit.enemy.trio;

import com.game.unit.Enemy;
import com.game.unit.UnitImpl;

import java.util.ArrayList;

public class Trio extends Enemy {
    private UnitImpl attacker;
    private TrioPart currentPart;
    private final TrioPart[] trioParts = {
            new TrioPart(getMaxHp() / 3,getDamage() / 3,"部位一"),
            new TrioPart(getMaxHp() / 3,getDamage() / 3,"部位二"),
            new TrioPart(getMaxHp() / 3,getDamage() / 3,"部位三")
    };
    private final ArrayList<TrioPart> diedPartList = new ArrayList<>();
    private int diedParts;
    public Trio() {
        super(135.0f, 7.0f, "三位一体");
        currentPart = trioParts[0];
    }

    @Override
    public void setHp(float hp) {
        if(currentPart != null){
            if(attacker != null) {
                currentPart.setHp(currentPart.getHp() - attacker.getDamage());
            }
        }
    }

    public void setAttacker(UnitImpl attacker) {
        this.attacker = attacker;
    }

    public void tickTrioDie(){
        for(TrioPart part : trioParts){
            if(part.getHp() <= 0){
                if(!diedPartList.contains(part)) {
                    diedPartList.add(part);
                    diedParts++;
                    System.out.println(part.getName() + "已阵亡");
                }
            }
        }
        if(diedParts >= 3){
            super.setHp(0.0f);
            System.out.println("所有部位均已阵亡，三位一体被消灭！");
        }
    }

    public void moveCurrentToNext(){
        int currentIndex = 0;
        for(int i = 0;i < trioParts.length;i ++){
            if(currentPart.equals(trioParts[i])){
                currentIndex = i;
                break;
            }
        }
        if(currentIndex < trioParts.length - 1){
            currentPart = trioParts[currentIndex + 1];
        }
        else {
            currentPart = trioParts[0];
        }
        if(diedPartList.contains(currentPart)){
            moveCurrentToNext();
        }
    }

    @Override
    public void attack(UnitImpl target) {
        currentPart.attack(target);
        moveCurrentToNext();
    }
}
