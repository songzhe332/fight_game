package com.game;

import com.game.item.Item;

import java.util.ArrayList;

public class Inventory {
    private final ArrayList<Item> items = new ArrayList<>();

    public ArrayList<Item> getItems() {
        return items;
    }

    public void addNewItem(Item item){
        if(!getItems().contains(item)) {
            try {
                //clone防止货原物品状态随玩家操作改变
                getItems().add((Item) item.clone());
            } catch (CloneNotSupportedException e) {
                System.out.println("添加物品失败！");
            }
        }
        else {
            Item exist = getItems().get(getItems().indexOf(item));
            exist.setCount(exist.getCount() + 1);
        }
    }

    public void clearCountZeroItem(){
        ArrayList<Item> countZeros = new ArrayList<>();
        for(Item item : items){
            if(item.getCount() <= 0){
                countZeros.add(item);
            }
        }
        items.removeAll(countZeros);
    }
}
