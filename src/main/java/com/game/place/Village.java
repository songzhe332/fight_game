package com.game.place;

import com.game.Constants;
import com.game.Game;
import com.game.Player;
import com.game.item.Apple;
import com.game.unit.Villager;

import java.util.ArrayList;

public class Village extends Place{
    private ArrayList<Villager> villagers = new ArrayList<>();
    public Village(String name) {
        super(name);
        //默认村民
        villagers.add(new Villager("jack"));
    }

    @Override
    public void doAction() {
        Action action = this::talk;
        action.use();
    }

    public void talk(){
        Villager seen = villagers.stream()
                .filter(villager -> villager.getName().equals("jack"))
                .findAny()
                .orElseGet(() -> new Villager("jack"));
        System.out.println("你看到一个村庄眼前有一只村民");
        System.out.println("1 你是谁？、2 打劫");
        StringBuilder villagerBuilder = new StringBuilder();
        int input = Integer.parseInt(Constants.SCANNER.nextLine());
        Player player = Game.getGame().getPlayer();
        switch (input){
            case 1 -> {
                villagerBuilder.append("我是")
                        .append(seen.getName())
                        .append("。")
                        .append("我记得你，你是")
                        .append(player.isCheater() ? "臭名昭著" : "声名远扬")
                        .append("的")
                        .append(player.isCheater() ? "作弊者" : "冒险者")
                        .append("！");
                System.out.println(villagerBuilder);
            }
            case 2 -> {
                if(!player.isCheater()){
                    System.out.println("你的良心不允许你这样做");
                    break;
                }
                seen.setHp(seen.getHp() / 2);
                Apple apple = new Apple(5.0f,"苹果");
                villagerBuilder.append("饶了我吧！")
                        .append("给你：")
                        .append(apple.getName())
                        .append("。");
                System.out.println(villagerBuilder);
                for(int i = 1;i <= 20;i ++) {
                    player.getInventory().addNewItem(apple);
                }
            }
        }
    }
}
