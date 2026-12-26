package com.game.place;

import com.game.Constants;
import com.game.Game;
import com.game.Player;
import com.game.Turn;
import com.game.item.Apple;
import com.game.unit.villager.Villager;

import java.util.ArrayList;

public class Village extends Place{
    private final ArrayList<Villager> villagers = new ArrayList<>();
    private int sin;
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
        if(Constants.RANDOM.nextInt(10) <= 1){
            System.out.println(seen.getName() + "被僵尸袭击了");
            Game.getGame().getTurn().start(1);
            System.out.println("你解决了僵尸，他非常感激");
            setSin(getSin() - 100);
            return;
        }
        System.out.println("1 你是谁？、2 打劫");
        StringBuilder villagerBuilder = new StringBuilder();
        int input = Integer.parseInt(Constants.SCANNER.nextLine());
        Player player = Game.getGame().getPlayer();
        Turn turn = Game.getGame().getTurn();
        switch (input){
            case 1 -> {
                if(seen.getTalkCount() >= 5 && !turn.getControllables().contains(seen)){
                    if(player.isCheater()){
                        villagerBuilder.append("你是作弊者，不要再过来了");
                        System.out.println(villagerBuilder);
                        break;
                    }
                    if(sin <= 6 ) {
                        villagerBuilder.append("都见过这么多次了，就让我来助力你吧！");
                        turn.getControllables().add(seen);
                        Game.getGame().removeWhenFullTeam();
                        seen.setInTeam(true);
                        if (turn.getControllablesInTeam().isEmpty()) {
                            turn.setCurrentControllable(seen);
                        }
                        System.out.println(seen.getName() + "加入了队伍");
                    }
                    else if(sin <= 80){
                        System.out.println("是你！");
                        System.out.println("他快速的跑离了你");
                    }
                    else {
                        System.out.println("、3 杀死他");
                        int killInput = Integer.parseInt(Constants.SCANNER.nextLine());
                        if(killInput == 3){
                            seen.setHp(0.0f);
                            Apple apple = new Apple(5.0f,"苹果");
                            player.getInventory().addNewItem(apple);
                            System.out.println("你将他杀死了，他掉落了" + apple.getName());
                        }
                    }
                }
                else {
                    villagerBuilder.append("我是")
                            .append(seen.getName())
                            .append("。")
                            .append("我记得你，你是")
                            .append(player.isCheater() ? "臭名昭著" : "声名远扬")
                            .append("的")
                            .append(player.isCheater() ? "作弊者" : "冒险者")
                            .append("！");
                }
                System.out.println(villagerBuilder);
                seen.setTalkCount(seen.getTalkCount() + 1);
            }
            case 2 -> {
                if(seen.isAlReadyRob()){
                    System.out.println("你已经打劫过" + seen.getName() + "一次了，他加强了警戒，打劫失败");
                    break;
                }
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
                seen.setAlReadyRob(true);
            }
        }
    }

    public void setSin(int sin) {
        this.sin = sin;
    }

    public int getSin() {
        return sin;
    }
}
