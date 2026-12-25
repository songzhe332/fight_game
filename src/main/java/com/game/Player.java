package com.game;

import com.game.item.Item;

public class Player {
    private float money;
    private Inventory inventory;
    private boolean isCheater;

    public Player(Inventory inventory){
        this.inventory = inventory;
    }
    public void buy(Item item) {
        if(money >= item.getPrice()) {
            this.money -= item.getPrice();
            inventory.addNewItem(item);
        }
        else {
            System.out.println("没有足够的钱");
        }
    }

    public float getMoney() {
        return money;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public void setCheater(boolean cheater) {
        isCheater = cheater;
    }

    public boolean isCheater() {
        return isCheater;
    }

    public void setMoney(float money) {
        this.money = money;
    }
}
