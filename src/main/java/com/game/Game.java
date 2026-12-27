package com.game;

import com.game.place.*;
import com.game.unit.*;
import com.game.unit.debug.Debugger;
import com.game.unit.zombie.Zombie;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Game {
    private static final Scanner SCANNER = Constants.SCANNER;
    private Turn turn = new Turn();
    private boolean isRunning;
    private Place currentPlace;
    private Place[] places = {
            new Market("超市"),
            new MoneyTree("摇钱树"),
            new Forest("森林"),
            new Village("村庄")
    };
    private Player player = new Player(new Inventory());
    private static Game game;
    private Enemy[] enemiesCanAddToTeam = {
            new Zombie()
    };
    public static void main(String[] args) {
        Game game = new Game();
        game.run();
    }

    public Game(){
        game = this;
    }

    public void validateItem(){
        Inventory inv = Game.getGame().getPlayer().getInventory();
        inv.clearCountZeroItem();
    }

    public void tickNuke(){
        if(currentPlace instanceof Forest forest){
            if(forest.isNuked() && !forest.hasClothe()){
                getTurn().getControllablesInTeam().forEach(controllable -> controllable.setHp(controllable.getHp() - 1.5f));
                System.out.println("此处有辐射！");
            }
        }
    }

    public void run(){
        isRunning = true;
        currentPlace = places[0];
        while(isRunning) {
            validateItem();
            tickNuke();
            System.out.println("请选择操作，1 开始战斗、2 编辑编队、3 查看敌我信息、4 与场景交互、5 前往某处场景、6 更多、7 退出");
            try {
                int input = Integer.parseInt(SCANNER.nextLine());
                switch (input) {
                    case 1 -> startFighting();
                    case 2 -> editTeam();
                    case 3 -> viewStatus();
                    case 4 -> interactWithPlace();
                    case 5 -> enterPlace();
                    case 6 -> viewMore();
                    case 7 -> isRunning = false;
                    default -> noImpl();
                }
            } catch (NumberFormatException e) {
                badInput();
            }
        }
    }

    public void startFighting(){
        int enemyCount = Constants.RANDOM.nextInt(1,3);
        turn.start(enemyCount);
    }

    public static void badInput(){
        System.out.println("输入非法，请重新输入！");
    }

    public void removeWhenFullTeam(){
        if(turn.getControllablesInTeam().size() >= 4){
            System.out.println("队伍已达上限，请从中移除一个角色" + turn.getControllablesInTeam());
            String needRemove = SCANNER.nextLine();
            for(Controllable controllable : turn.getControllablesInTeam()){
                if(controllable.getName().equals(needRemove)){
                    controllable.setInTeam(false);
                }
            }
            System.out.println("清理完毕，请继续角色加入");
        }
    }

    public void editTeam(){
        removeWhenFullTeam();
        ArrayList<String> controllableNames = new ArrayList<>();
        ArrayList<Class<? extends Unit>> controllableTypes = new ArrayList<>();
        for(Units unit : Units.values()){
            if(Controllable.class.isAssignableFrom(unit.getType())) {
                if(unit.isCanEdit()) {
                    controllableNames.add(unit.getName());
                    controllableTypes.add(unit.getType());
                }
            }
        }
        ArrayList<Controllable> controllables = new ArrayList<>();
        for(Class<? extends Unit> type : controllableTypes){
            if(Controllable.class.isAssignableFrom(type)){
                try {
                    Constructor<? extends Unit> constructor = type.getDeclaredConstructor();
                    Unit unit = constructor.newInstance();
                    if(unit instanceof Controllable controllable){
                        controllables.add(controllable);
                    }
                } catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException | InstantiationException e) {
                    System.err.println("这不可能：" + e);
                }
            }
        }
        turn.getControllables().addAll(controllables);
        System.out.println("请从中选择：" + controllableNames);
        String name = SCANNER.nextLine();
        for(Controllable controllable : turn.getControllables()){
            if(controllable.getName().equals(name)){
                if(!controllable.isInTeam()){
                    controllable.setInTeam(true);
                }
                else {
                    System.out.println("该角色已在场");
                }
                break;
            }
        }
    }

    public void viewStatus(){
        //未实现
        noImpl();
    }

    public static void noImpl(){
        System.out.println("该功能未实现");
    }

    public void interactWithPlace(){
        if(currentPlace != null) {
            currentPlace.doAction();
        }
        else {
            System.out.println("请先前往一处地点");
        }
    }

    public Turn getTurn() {
        return turn;
    }

    public void enterPlace(){
        StringBuilder placeBuilder = new StringBuilder();
        placeBuilder.append("当前场景：")
                .append(currentPlace != null ? currentPlace : "初始场景")
                .append("\n")
                .append("你要去哪")
                .append(Arrays.toString(places));
        System.out.println(placeBuilder);
        String where = SCANNER.nextLine();
        for(Place place : places){
            if(where.equals(place.getName())){
                if(currentPlace != null){
                    currentPlace.quit();
                }
                currentPlace = place;
                place.enter();
                break;
            }
        }
    }

    public Player getPlayer() {
        return player;
    }

    public static Game getGame() {
        return game;
    }

    public Place[] getPlaces() {
        return places;
    }

    public void viewMore(){
        StringBuilder moreBuilder = new StringBuilder();
        moreBuilder.append("1 查看玩家信息、2 作弊菜单");
        System.out.println(moreBuilder);
        int input = Integer.parseInt(SCANNER.nextLine());
        switch (input){
            case 1 -> showPlayerInfo();
            case 2 -> showCheatMenu();
        }
    }

    public Place getPlace(Class<?> clazz){
        for(Place place : places){
            if(clazz.isAssignableFrom(place.getClass())){
                return place;
            }
        }
        return null;
    }

    public void makeSin(int sin,boolean override){
        Village village = (Village) getPlace(Village.class);
        village.setSin(override ? sin : village.getSin() + sin);
    }

    public void showCheatMenu(){
        if(!player.isCheater()) {
            System.out.println("真的要作弊吗？");
            String input = SCANNER.nextLine();
            if ("是".equals(input) || "对".equals(input)) {
                player.setCheater(true);
                System.out.println("已开启作弊");
                makeSin(100,true);
            }
            else {
                System.out.println("未开启作弊");
            }
        }
        else {
            System.out.println("1 获取10000金币、2 获取100罪恶值、3 强制取消作弊、4 海量僵尸对战、5 创建实体");
            int input = Integer.parseInt(SCANNER.nextLine());
            switch (input){
                case 1 -> player.setMoney(player.getMoney() + 10000);
                case 2 -> makeSin(100,false);
                case 3 -> player.setCheater(false);
                case 4 -> {
                    System.out.println("你想打几只僵尸：");
                    int zombieCount = Integer.parseInt(SCANNER.nextLine());
                    turn.start(zombieCount);
                }
                case 5 -> {
                    System.out.println("名字：");
                    String name = SCANNER.nextLine();
                    System.out.println("血量：");
                    float hp = Float.parseFloat(SCANNER.nextLine());
                    System.out.println("伤害：");
                    float damage = Float.parseFloat(SCANNER.nextLine());
                    Debugger debugger = new Debugger(hp,damage,name);
                    System.out.println("是否突破队伍上限：");
                    String hitLimit = SCANNER.nextLine();
                    if("否".equals(hitLimit)){
                        removeWhenFullTeam();
                    }
                    System.out.println("是否视为我方单位：");
                    String isControllable = SCANNER.nextLine();
                    if("是".equals(isControllable)){
                        turn.getControllables().add(debugger);
                    }
                    System.out.println("是否加入队伍：");
                    String addToTeam = SCANNER.nextLine();
                    if("是".equals(addToTeam)){
                        debugger.setInTeam(true);
                    }
                    System.out.println("是否强制加入队伍：");
                    String mustAddToTeam = SCANNER.nextLine();
                    if("是".equals(mustAddToTeam)){
                        turn.getControllablesInTeam().add(debugger);
                    }
                    System.out.println("是否设为当前单位");
                    String isCurrent = SCANNER.nextLine();
                    if("是".equals(isCurrent)){
                        turn.setCurrentControllable(debugger);
                    }
                    System.out.println("已创建实体！");
                }
            }
        }
    }

    public void showPlayerInfo(){
        StringBuilder infoBuilder = new StringBuilder();
        infoBuilder.append("钱：")
                .append(player.getMoney())
                .append("\n")
                .append("是否作弊：")
                .append(player.isCheater() ? "是" : "否")
                .append("\n")
                .append("罪恶值：")
                .append(((Village)getPlace(Village.class)).getSin());
        System.out.println(infoBuilder);
    }
}
