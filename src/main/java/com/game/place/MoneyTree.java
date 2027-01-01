package com.game.place;

import com.game.Constants;
import com.game.Game;
import com.game.Player;
import com.game.item.Shit;

public class MoneyTree extends Place{
    private boolean isMakeMoney;
    public static Shit shit = new Shit(-5.0f,"屎");
    public MoneyTree(String name) {
        super(name);
    }

    @Override
    public void doAction() {
        Action action = this::randomMakeMoney;
        action.use();
    }

    public void randomMakeMoney(){
        isMakeMoney = true;
        while(isMakeMoney) {
            System.out.println("是否开始摇动摇钱树");
            Game game = Game.getGame();
            String shouldMakeMoney = !Game.isAutoMode() ? Constants.SCANNER.nextLine() : game.calcAutoChoice(Game.AutoState.MONEY_TREE);
            if ("是".equals(shouldMakeMoney)) {
                if (Constants.RANDOM.nextInt(100) <= 30) {
                    Player player = Game.getGame().getPlayer();
                    player.setMoney(player.getMoney() + 5);
                    System.out.println("摇出了5块钱");
                }
                else if(Constants.RANDOM.nextInt(1000) <= 1){
                    Game.getGame().getPlayer().getInventory().addNewItem(shit);
                    System.out.println("摇出了屎");
                }
            }
            else {
                isMakeMoney = false;
            }
        }
    }
}
