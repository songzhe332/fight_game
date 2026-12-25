package com.game.item;

import com.game.Game;

public abstract class Item {
    private float price;
    private String name;
    private int count = 1;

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

    public void use(){
        if(getCount() <= 0){
            Game.getGame().getPlayer().getInventory().getItems().remove(this);
        }
        else {
            setCount(getCount() - 1);
        }
    }

    public void setCount(int count) {
        this.count = count;
    }

    public int getCount() {
        return count;
    }
}
