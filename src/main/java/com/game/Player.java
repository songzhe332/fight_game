package com.game;

public class Player {
    private float money;
    public void buy(float price){
        if(money >= price) {
            this.money -= price;
        }
        else {
            System.out.println("没有足够的钱");
        }
    }

    public float getMoney() {
        return money;
    }

    public void setMoney(float money) {
        this.money = money;
    }
}
