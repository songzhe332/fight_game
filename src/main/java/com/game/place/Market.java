package com.game.place;

import com.game.Constants;
import com.game.Game;
import com.game.item.Apple;
import com.game.item.Item;

import java.util.ArrayList;

public class Market extends Place{
    private ArrayList<Item> items = new ArrayList<>();

    public Market(String name) {
        super(name);
        items.add(new Apple(5,"苹果"));
    }

    @Override
    public void doAction() {
        Action action = this::showMarket;
        action.use();
    }

    public void showMarket(){
        StringBuilder marketBuilder = new StringBuilder();
        marketBuilder.append("欢迎来到" + getName())
                .append("\n")
                .append("以下是我们的商品：")
                .append(items)
                .append("\n")
                .append("你想要啥：");
        System.out.println(marketBuilder);
        String what = Constants.SCANNER.nextLine();
        for(Item item : items){
            if(item.getName().equals(what)){
                Game.getGame().getPlayer().buy(item.getPrice());
                break;
            }
        }
    }
}
