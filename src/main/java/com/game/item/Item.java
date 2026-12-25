package com.game.item;

import com.game.Game;

public abstract class Item implements Cloneable{
    private float price;
    private String name;
    private int count = 1;
    private boolean canUse = true;

    public Item(float price,String name){
        this.price = price;
        this.name = name;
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
            Game.getGame().getPlayer().getInventory().getItems().remove(this);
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
}
