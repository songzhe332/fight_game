package com.game.item;

import com.game.Game;

public abstract class Item implements Cloneable{
    private float price;
    private String name;
    private int count = 1;
    private boolean canUse;

    public Item(float price,String name,boolean canUse){
        this.price = price;
        this.name = name;
        this.canUse = canUse;
    }

    public float getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return getName() + " * " + getCount() + " -  ￥" + getPrice();
    }

    public boolean use(){
        if(!canUse){
            return false;
        }
        if(getCount() <= 0){
            //当物品检测到自身数量归零，强制清除所有0数量物品
            Game.getGame().getPlayer().getInventory().clearCountZeroItem();
            canUse = false;
            return false;
        }
        else {
            setCount(getCount() - 1);
        }
        return true;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public int getCount() {
        return count;
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public boolean isCanUse() {
        return canUse;
    }

    @Override
    public boolean equals(Object obj) {
        if(obj instanceof Item item) {
            return name.equals(item.name);
        }
        return false;
    }

    public void setCanUse(boolean canUse) {
        this.canUse = canUse;
    }
}
