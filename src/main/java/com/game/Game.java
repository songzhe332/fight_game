package com.game;

import com.game.item.Apple;
import com.game.item.Item;
import com.game.place.*;
import com.game.unit.*;
import com.game.unit.animal.Bear;
import com.game.unit.animal.Rabbit;
import com.game.unit.animal.Tiger;
import com.game.unit.debug.Debugger;
import com.game.unit.enemy.Enemies;
import com.game.unit.enemy.trio.Trio;
import com.game.unit.enemy.trio.TrioPart;
import com.game.unit.fairy.Fairy;
import com.game.unit.enemy.zombie.Zombie;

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
            new Village("村庄"),
            new FlowerForest("花朵森林")
    };
    private Player player = new Player(new Inventory());
    private static Game game;
    private static boolean isAutoMode;
    private static boolean vsZombie;
    private static boolean needEnterCount;
    private static boolean isAutoFightWithCheat;
    private static int autoZombieCount;
    private Enemy[] enemiesCanAddToTeam = {
            new Zombie()
    };

    private boolean hasTiger;
    private boolean hasFairy;
    private boolean hasBear;
    private boolean hasRabbit;
    private boolean willAskCheat;
    public static void main(String[] args) {
        for(String arg : args){
            if(arg.equals("--help")){
                StringBuilder helpBuilder = new StringBuilder();
                helpBuilder.append("--help可用于显示这些文本");
                helpBuilder.append("--auto可以自动游玩");
                helpBuilder.append("--vs-zombie <数量> 可以让自动游玩打多只僵尸");
                System.out.println(helpBuilder);
            }
            if(arg.equals("--auto")){
                isAutoMode = true;
            }
            if (arg.equals("--vs-zombie")) {
                vsZombie = true;
            }
            if(vsZombie){
                try {
                    autoZombieCount = Integer.parseInt(arg);
                } catch (NumberFormatException e) {}
            }
        }
        game = new Game();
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

    public Place getCurrentPlace() {
        return currentPlace;
    }

    public enum AutoState{
        MAIN,
        TEAM,
        FIGHT,
        SAME_NAME,
        HEAL,
        ATTACK,
        ENTER_PLACE,
        MONEY_TREE,
        MARKET,
        PRODUCT_NAME_TYPING,
        HOW_MUCH_TYPING,
        USE_ITEM,
        MORE,
        CHEAT,
        REALLY_CHEAT
    }

    public <T> T calcAutoChoice(AutoState state){
        switch (state){
            case MAIN -> {
                if(vsZombie && !player.isCheater()){
                    if(turn.getControllablesInTeam().size() < 4){
                        return (T)Integer.valueOf(2);
                    }
                    return (T)Integer.valueOf(6);
                }
                if(vsZombie && player.isCheater()){
                    return (T)Integer.valueOf(6);
                }
                if(currentPlace instanceof MoneyTree && player.getMoney() < 5
                || currentPlace instanceof Market && player.getMoney() >= 5){
                    return (T)Integer.valueOf(4);
                }
                if(getPlayer().getInventory().getItems().isEmpty()){
                    return (T)Integer.valueOf(5);
                }
                if(turn != null && turn.getControllablesInTeam().size() < 4){
                    return (T)Integer.valueOf(2);
                }
                if(!player.getInventory().getItems().isEmpty()) {
                    return (T)Integer.valueOf(1);
                }
            }
            case TEAM -> {
                if(turn != null){
                    for(Controllable controllable : turn.getControllablesInTeam()){
                        if(controllable instanceof Tiger){
                            hasTiger = true;
                        }
                        if(controllable instanceof Fairy){
                            hasFairy = true;
                        }
                        if(controllable instanceof Bear){
                            hasBear = true;
                        }
                        if(controllable instanceof Rabbit){
                            hasRabbit = true;
                        }
                    }
                    if(!hasBear){
                        return (T) Units.BEAR.getName();
                    }
                    if(!hasFairy){
                        return (T) Units.FAIRY.getName();
                    }
                    if(!hasTiger){
                        return (T)Units.TIGER.getName();
                    }
                    if(!hasRabbit) {
                        return (T) Units.RABBIT.getName();
                    }
                    System.out.println("队伍中存在意料外的队友！");
                    isAutoMode = false;
                    return (T)"";
                }
            }
            case FIGHT -> {
                if(turn.getCurrentControllable().getHp() > turn.getCurrentControllable().getMaxHp() / 2){
                    return (T)Integer.valueOf(1);
                }
                else if(!player.getInventory().getItems().isEmpty()){
                    return  (T)Integer.valueOf(5);
                }
                else if (!isAutoFightWithCheat){
                    return (T)Integer.valueOf(4);
                }
                else {
                    if(turn.getControllablesInTeam().isEmpty()){
                        break;
                    }
                    return (T)Integer.valueOf(1);
                }
            }
            case SAME_NAME -> {
                Enemy lowHp = turn.getEnemies().get(0);
                for(Enemy enemy : turn.getEnemies()){
                    if(enemy.getHp() < lowHp.getHp()){
                        lowHp = enemy;
                    }
                }
                return (T) Integer.valueOf(turn.getEnemies().indexOf(lowHp) + 1);
            }
            case HEAL -> {
                Controllable lowHp = turn.getControllablesInTeam().get(0);
                for(Controllable controllable : turn.getControllablesInTeam()){
                    if(controllable.getHp() < lowHp.getHp()){
                        lowHp = controllable;
                    }
                }
                return (T)lowHp.getName();
            }
            case ATTACK -> {
                Enemy lowHp = turn.getEnemies().get(0);
                for(Enemy enemy : turn.getEnemies()){
                    if(enemy.getHp() < lowHp.getHp()){
                        lowHp = enemy;
                    }
                }
                return (T)lowHp.getName();
            }
            case ENTER_PLACE -> {
                if(!(currentPlace instanceof MoneyTree) && player.getInventory().getItems().isEmpty() && player.getMoney() < 5){
                    return (T)getPlace(MoneyTree.class).getName();
                }
                else {
                    return (T)getPlace(Market.class).getName();
                }
            }
            case MONEY_TREE -> {
                if(player.getMoney() < 5){
                    return (T)"是";
                }
                else {
                    return (T)"否";
                }
            }
            case MARKET -> {
                if(player.getInventory().getItems().isEmpty()){
                    return (T)Integer.valueOf(1);
                }
            }
            case PRODUCT_NAME_TYPING -> {
                return (T)"苹果";
            }
            case HOW_MUCH_TYPING -> {
                return (T)Integer.valueOf(1);
            }
            case USE_ITEM -> {
                for(Item item : player.getInventory().getItems()){
                    if(item instanceof Apple apple){
                        return (T)apple.getName();
                    }
                }
            }
            case MORE -> {
                if(vsZombie){
                    return (T)Integer.valueOf(2);
                }
            }
            case CHEAT -> {
                if(needEnterCount){
                    needEnterCount = false;
                    isAutoFightWithCheat = true;
                    return (T)Integer.valueOf(autoZombieCount);
                }
                if(vsZombie){
                    needEnterCount = true;
                    return (T)Integer.valueOf(4);
                }
            }
            case REALLY_CHEAT -> {
                return (T)"是";
            }
        }
        isAutoMode = false;
        System.out.println("自动模式已停止");
        return (T)Integer.valueOf(0);
    }

    public void tickFlowerForest(){
        if(currentPlace instanceof FlowerForest flowerForest){
            flowerForest.growFlower();
        }
    }

    public void run(){
        isRunning = true;
        currentPlace = places[0];
        while(isRunning) {
            validateItem();
            tickNuke();
            tickFlowerForest();
            System.out.println("请选择操作，1 开始战斗、2 编辑编队、3 查看敌我信息、4 与场景交互、5 前往某处场景、6 更多、7 退出");
            try {
                int input = !isAutoMode ? Integer.parseInt(SCANNER.nextLine()) : calcAutoChoice(AutoState.MAIN);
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

    public static boolean isAutoMode() {
        return isAutoMode;
    }

    public void startFighting(){
        int enemyCount = Constants.RANDOM.nextInt(1,4);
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
        String name = !isAutoMode ? SCANNER.nextLine() : calcAutoChoice(AutoState.TEAM);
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
        String where = !isAutoMode() ? SCANNER.nextLine() : calcAutoChoice(AutoState.ENTER_PLACE);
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
        moreBuilder.append("1 查看玩家信息、2 作弊菜单、3 boss列表");
        System.out.println(moreBuilder);
        int input = !isAutoMode() ? Integer.parseInt(SCANNER.nextLine()) : calcAutoChoice(AutoState.MORE);
        switch (input){
            case 1 -> showPlayerInfo();
            case 2 -> showCheatMenu();
            case 3 -> noImpl();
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
            String input = !isAutoMode() ? SCANNER.nextLine() : calcAutoChoice(AutoState.REALLY_CHEAT);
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
            System.out.println("1 获取10000金币、2 获取100罪恶值、3 强制取消作弊、4 海量僵尸对战、5 创建实体、6 开启自动模式、7 设置三位一体的三个部位的血量、8 加入新敌方单位");
            int input = !isAutoMode() ? Integer.parseInt(SCANNER.nextLine()) : calcAutoChoice(AutoState.CHEAT);
            switch (input){
                case 1 -> player.setMoney(player.getMoney() + 10000);
                case 2 -> makeSin(100,false);
                case 3 -> player.setCheater(false);
                case 4 -> {
                    System.out.println("你想打几只僵尸：");
                    int zombieCount = !isAutoMode() ? Integer.parseInt(SCANNER.nextLine()) : calcAutoChoice(AutoState.CHEAT);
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
                case 6 -> {
                    isAutoMode = true;
                    System.out.println("是否自动打海量僵尸");
                    String autoZombie = SCANNER.nextLine();
                    if("是".equals(autoZombie)){
                        vsZombie = true;
                        System.out.println("要打多少");
                        autoZombieCount = Integer.valueOf(SCANNER.nextLine());
                    }
                }
                case 7 -> {
                    System.out.println("血量：");
                    float hp = Float.parseFloat(SCANNER.nextLine());
                    for(Enemy enemy : turn.getEnemies()){
                        if(enemy instanceof Trio trio){
                            for(TrioPart part : trio.getTrioParts()){
                                part.setHpAndMaxHp(hp);
                                System.out.println("已将" + part.getName() + "的血量设置为" + hp);
                            }
                        }
                    }
                }
                case 8 -> {
                    System.out.println("类型");
                    String type = SCANNER.nextLine();
                    for(Enemies enemy : Enemies.values()){
                        if(enemy.toString().toLowerCase().equals(type)) {
                            try {
                                Constructor<? extends Enemy> constructor;
                                Enemy e;
                                if(enemy.isHasParameter()){
                                    constructor = enemy.getType().getDeclaredConstructor(float.class,float.class,String.class);
                                    System.out.println("血量：");
                                    float hp = Float.parseFloat(SCANNER.nextLine());
                                    System.out.println("伤害：");
                                    float damage = Float.parseFloat(SCANNER.nextLine());
                                    System.out.println("名字：");
                                    String name = SCANNER.nextLine();
                                    e = constructor.newInstance(hp,damage,name);
                                }
                                else {
                                    constructor = enemy.getType().getDeclaredConstructor();
                                    e = constructor.newInstance();
                                }
                                turn.getEnemies().add(e);
                                System.out.println("创建成功");
                                break;
                            } catch (NoSuchMethodException | InvocationTargetException | InstantiationException | IllegalAccessException e) {
                                System.err.println("创建失败！");
                            }
                        }
                    }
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
