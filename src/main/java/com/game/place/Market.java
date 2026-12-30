package com.game.place;

import com.game.Constants;
import com.game.Game;
import com.game.Inventory;
import com.game.Player;
import com.game.item.Apple;
import com.game.item.Bomb;
import com.game.item.Item;

import java.util.ArrayList;

public class Market extends Place{
    private ArrayList<Item> items = new ArrayList<>();

    public Market(String name) {
        super(name);
        items.add(new Apple(5,"苹果"));
        items.add(new Bomb(10,"炸弹"));
    }

    public void unlockItem(Item item){
        if(!items.contains(item)) {
            System.out.println("商店现在会卖" + item.getName());
            items.add(item);
        }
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
                .append("1 购买、2 出售");
        System.out.println(marketBuilder);
        Game game = Game.getGame();
        int input = !Game.isAutoMode() ? Integer.parseInt(Constants.SCANNER.nextLine()) : game.calcAutoChoice(Game.AutoState.MARKET);
        switch (input){
            case 1 -> doBuy();
            case 2 -> doSell();
        }
    }

    public void doSell(){
        StringBuilder sellBuilder = new StringBuilder();
        Player player = Game.getGame().getPlayer();
        Inventory inventory = player.getInventory();
        if(inventory.getItems().isEmpty()){
            System.out.println("背包里没有物品");
            return;
        }
        sellBuilder.append("你要卖啥")
                .append(inventory.getItems())
                .append("\n");
        System.out.println(sellBuilder);
        String thingToSell = Constants.SCANNER.nextLine();
        for(Item item : inventory.getItems()){
            if(item.getName().equals(thingToSell)){
                item.setCount(item.getCount() - 1);
                player.setMoney(player.getMoney() + item.getPrice());
                System.out.println("已出售" + item.getName() + "拿到" + item.getPrice() + "元");
                break;
            }
        }
    }

    public void doBuy(){
        StringBuilder buyBuilder = new StringBuilder();
        buyBuilder.append("你想要啥：");
        System.out.println(buyBuilder);
        Game game = Game.getGame();
        String what = !Game.isAutoMode() ? Constants.SCANNER.nextLine() : game.calcAutoChoice(Game.AutoState.PRODUCT_NAME_TYPING);
        System.out.println("要多少：");
        try {
            int howMany = !Game.isAutoMode() ? Integer.parseInt(Constants.SCANNER.nextLine()) : game.calcAutoChoice(Game.AutoState.HOW_MUCH_TYPING);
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
