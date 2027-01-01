package com.game.place;

import com.game.Constants;
import com.game.Game;
import com.game.item.Item;
import com.game.item.Shit;
import com.game.item.flower.FlowerItem;
import com.game.unit.scene.Flower;
import com.game.unit.scene.Rose;
import com.game.unit.scene.SunFlower;

import java.util.ArrayList;

public class FlowerForest extends Place{
    private final ArrayList<Flower> flowers = new ArrayList<>();
    public FlowerForest(String name) {
        super(name);
        for(int i = 0; i < 100;i ++){
            flowers.add(Constants.RANDOM.nextInt(100) <= 50 ? new Rose() : new SunFlower());
        }
    }

    @Override
    public void doAction() {
        Action action = this::interact;
        System.out.println("花朵正在生长");
        action.use();
    }

    public void interact(){
        System.out.println("1 收集、2 施肥");
        int input = Integer.parseInt(Constants.SCANNER.nextLine());
        switch (input){
            case 1 -> collect();
            case 2 -> fertilize();
            default -> Game.noImpl();
        }
    }

    @Override
    public void enter() {
        ((Market)Game.getGame().getPlace(Market.class)).unlockItem(MoneyTree.shit);
    }

    public void collect(){
        for(Flower flower : flowers){
            if(flower.getState().equals(Flower.State.BIG)){
                FlowerItem flowerItem = (FlowerItem) flower.getFlowerItem();
                Game.getGame().getPlayer().getInventory().addNewItem(flowerItem);
                System.out.println("收集到了" + flowerItem.getName());
                flower.setState(Flower.State.SMALL);
            }
        }
    }

    public void fertilize(){
        ArrayList<Item> items = Game.getGame().getPlayer().getInventory().getItems();
        if(items.stream().anyMatch(item -> item instanceof Shit)) {
            for (Item item : items) {
                if (item instanceof Shit shit) {
                    shit.setCount(shit.getCount() - 1);
                    for (Flower flower : flowers) {
                        flower.setState(flower.nextState(flower.getState()));
                        System.out.println("为" + flower.getName() + "施肥了");
                    }
                }
            }
        }
        else {
            System.out.println("没有肥料");
        }
    }

    public void growFlower(){
        for(Flower flower : flowers){
            if(Constants.RANDOM.nextInt(100) <= 3) {
                flower.setState(flower.nextState(flower.getState()));
            }
        }
    }
}
