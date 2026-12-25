package com.game.place;

import com.game.Constants;
import com.game.Game;
import com.game.Player;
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
        marketBuilder.append("欢迎来到")
                .append(getName())
                .append("\n")
                .append("以下是我们的商品：")
                .append(items)
                .append("\n")
                .append("你想要啥：");
        System.out.println(marketBuilder);
        String what = Constants.SCANNER.nextLine();
        System.out.println("要多少：");
        try {
            int howMany = Integer.parseInt(Constants.SCANNER.nextLine());
            for (Item item : items) {
                if (item.getName().equals(what)) {
                    Player player = Game.getGame().getPlayer();
                    for (int i = 1; i <= howMany; i++) {
                        if(item.getPrice() > player.getMoney()){
                            System.out.println("你所拥有的钱不够买剩下的商品，停止购买");
                            break;
                        }
                        player.buy(item);
                    }
                    break;
                }
            }
        }
        catch (NumberFormatException e) {
            System.out.println("请输入数字！");
        }
    }
}
