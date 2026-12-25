package com.game;

import com.game.item.Item;

public class Player {
    private float money;
    private Inventory inventory;

    public Player(Inventory inventory){
        this.inventory = inventory;
    }
    public void buy(Item item) {
        if(money >= item.getPrice()) {
            this.money -= item.getPrice();
            if(!inventory.getItems().contains(item)) {
                try {
                    //clone防止货架商品状态随玩家操作改变
                    inventory.getItems().add((Item) item.clone());
                } catch (CloneNotSupportedException e) {
                    System.out.println("购买失败！");
                }
            }
            else {
                Item exist = inventory.getItems().get(inventory.getItems().indexOf(item));
                exist.setCount(exist.getCount() + 1);
            }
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

    public void setMoney(float money) {
        this.money = money;
    }
}
