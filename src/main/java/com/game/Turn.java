package com.game;

import com.game.field.Field;
import com.game.item.Item;
import com.game.unit.Controllable;
import com.game.unit.Enemy;
import com.game.unit.Healer;
import com.game.unit.UnitImpl;
import com.game.unit.animal.Tiger;
import com.game.unit.enemy.Enemies;
import com.game.unit.enemy.gemini.Gemini;
import com.game.unit.enemy.trio.Trio;
import com.game.unit.enemy.zombie.Zombie;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.*;

public class Turn {
    private int turnCount = 1;
    private boolean isFighting;
    private ArrayList<Enemy> enemies = new ArrayList<>();
    private ArrayList<Controllable> controllables = new ArrayList<>();
    private Controllable currentControllable;
    private boolean isControlling = true;
    private static final Scanner SCANNER = Constants.SCANNER;
    private int diedEnemyCount = 0;
    private ArrayList<Enemy> alReadyDied = new ArrayList<>();
    private Field currentField;

    public Turn(){

    }

    public void setCurrentField(Field currentField) {
        this.currentField = currentField;
    }

    public boolean genEnemy(){
        for(Enemies enemyType : Enemies.values()){
            if(enemyType.isCanSummon()){
                try {
                    if(Constants.RANDOM.nextInt(100) <= enemyType.getRate()) {
                        Constructor<? extends Enemy> constructor = enemyType.getType().getDeclaredConstructor();
                        Enemy enemy = constructor.newInstance();
                        enemies.add(enemy);
                        if(enemy instanceof Gemini gemini){
                            gemini.summonAnother();
                        }
                        return true;
                    }
                } catch (NoSuchMethodException | InstantiationException | IllegalAccessException |
                         InvocationTargetException e) {
                    System.out.println(enemyType.getName() + "生成失败");
                }
            }
        }
        return false;
    }

    public void start(int enemyCount){
        if(!getControllablesInTeam().isEmpty()) {
            currentControllable = getControllablesInTeam().getFirst();
        }
        if(currentControllable == null){
            System.out.println("请先编辑队伍");
            return;
        }
        Zombie placeHolder = new Zombie();
        placeHolder.setPlaceHolder(true);
        int actualCount = 0;
        for(int i = 1; i <= enemyCount;i ++){
            if(genEnemy()) {
                actualCount++;
            }
        }
        if(enemies.isEmpty()){
            enemies.add(placeHolder);
            actualCount ++;
        }
        System.out.println("生成了" + actualCount + "个敌方单位，目前敌方单位表" + enemies);
        isFighting = true;
        while(isFighting){
            if(getControllablesInTeam().isEmpty()){
                System.out.println("全队阵亡！");
                isFighting = false;
            }
            tickDeath();
            if(tickTurn()) {
                enemyMove();
                tickBleeding();
                tickField();
                tickTrio();
            }
        }
        cleanup();
    }

    public void tickTrio() {
        for(Enemy enemy : enemies){
            if(enemy instanceof Trio trio){
                trio.tickTrioDie();
            }
        }
    }

    public Field getCurrentField() {
        return currentField;
    }

    public void tickField() {
        if(currentField != null){
            if(currentField.getFiledMaker().isDied() || (currentField.getFiledMaker() instanceof Controllable controllable && !controllable.isInTeam())){
                currentField = null;
            }
            else {
                currentField.setFieldTimer(currentField.getFieldTimer() - 1);
                if(currentField.getFieldTimer() <= 0){
                    System.out.println(currentField.getName() + "已结束");
                    currentField = null;
                }
                else {
                    System.out.println(currentField.getName() + "已触发，剩余" + currentField.getFieldTimer() + "回合");
                    currentField.giveEffect();
                }
            }
        }
    }

    public void tickBleeding() {
        for(Controllable controllable : getControllablesInTeam()){
            if (controllable instanceof Tiger tiger){
                Map<UnitImpl,Integer> needClear = new HashMap<>();
                tiger.getBleedingUnits().forEach(((unit, bleedTurn) -> {
                    if(bleedTurn == 0){
                        needClear.put(unit,bleedTurn);
                    }
                }));
                needClear.forEach((unit, bleedTurn) -> {
                    tiger.getBleedingUnits().remove(unit,bleedTurn);
                });
            }
        }
        for(Enemy enemy : enemies){
            if(enemy.isBleeding()){
                System.out.println(enemy.getName() + "流血了");
                enemy.setHp(enemy.getHp() - 1);
            }
        }
    }

    public void cleanup(){
        //战斗结束后清理敌方
        enemies.clear();
        diedEnemyCount = 0;
        alReadyDied.clear();
        turnCount = 1;
    }

    public void tickDeath(){
        for(Enemy enemy : enemies){
            if(enemy.getHp() <= 0){
                if(!alReadyDied.contains(enemy)) {
                    if(enemy instanceof Gemini gemini){
                        if(gemini.getAnother() != null && gemini.getAnother().getHp() > 0 && !gemini.getAnother().isFakeDied()){
                            gemini.setHp(1);
                            gemini.setFakeDied(true);
                            continue;
                        }
                        else if(gemini.getAnother() != null && gemini.getAnother().isFakeDied()){
                            gemini.getAnother().setHp(0);
                            if(!gemini.getAnother().isDied()){
                                gemini.getAnother().setHp(0);
                                diedEnemyCount++;
                                alReadyDied.add(gemini.getAnother());
                                gemini.getAnother().setDied(true);
                            }
                            System.out.println("双子全部阵亡");
                        }
                    }
                    diedEnemyCount++;
                    alReadyDied.add(enemy);
                    enemy.setDied(true);
                }
            }
        }
        enemies.removeAll(alReadyDied);
        for(Controllable controllable : getControllablesInTeam()){
            if(controllable.getHp() <= 0.0){
                System.out.println(controllable.getName() + "已死亡");
                controllable.setInTeam(false);
                controllable.setDied(true);
            }
        }
        if(diedEnemyCount >= enemies.size() && enemies.isEmpty()){
            System.out.println("敌方单位均已死亡，战斗结束");
            isFighting = false;
        }
    }

    public boolean tickTurn(){
        turnCount ++;
        if(isControlling) {
            try {
                Game game = Game.getGame();
                System.out.println("你要进行什么操作 1 " + (currentControllable instanceof Healer ? "治疗" : "攻击") + "、2 防御、3 查看状态、4 逃跑、5 背包、6 作弊");
                int action = !Game.isAutoMode() ? Integer.parseInt(SCANNER.nextLine()) : game.calcAutoChoice(Game.AutoState.FIGHT);
                switch (action) {
                    case 1 -> {
                        attack();
                        Controllable current = currentControllable;
                        int index = getControllablesInTeam().indexOf(current);
                        if(!getControllablesInTeam().isEmpty()) {
                            if (index < getControllablesInTeam().size() - 1) {
                                setCurrentControllable(getControllablesInTeam().get(index + 1));
                            } else {
                                setCurrentControllable(getControllablesInTeam().get(0));
                            }
                        }
                    }
                    case 3 -> {
                        viewStatus();
                        return false;
                    }
                    case 4 -> {
                        isFighting = false;
                        return false;
                    }
                    case 5 -> showInventory();
                    case 6 -> {
                        if(game.getPlayer().isCheater()){
                            game.showCheatMenu();
                        }
                        else {
                            System.out.println("请先成为作弊者！");
                        }
                    }
                    default -> {
                        Game.noImpl();
                        return false;
                    }
                }
            }
            catch (NumberFormatException e){
                Game.badInput();
                return false;
            }
        }

        if(turnCount >= 999){
            System.out.println("胜负未分！");
            isFighting = false;
        }
        return true;
    }

    public void showInventory(){
        StringBuilder inventoryBuilder = new StringBuilder();
        inventoryBuilder.append("物品栏：")
                .append(Game.getGame().getPlayer().getInventory().getItems())
                .append("\n");
        System.out.println(inventoryBuilder);
        System.out.println("你想使用哪个");
        Game game = Game.getGame();
        String itemName = !Game.isAutoMode() ? SCANNER.nextLine() : game.calcAutoChoice(Game.AutoState.USE_ITEM);
        for(Item item : Game.getGame().getPlayer().getInventory().getItems()){
            if(item.getName().equals(itemName)){
                if(item.isCanUse()) {
                    item.use();
                    break;
                }
                else {
                    System.out.println("该物品不可使用");
                }
            }
        }
    }

    public Controllable getCurrentControllable() {
        return currentControllable;
    }

    public void attackOrHeal(){
        boolean needStop = false;
        while(!needStop) {
            boolean isHealer = currentControllable instanceof Healer;
            if (isHealer ? getControllablesInTeam().isEmpty() : enemies.isEmpty()) {
                System.out.println("当前没有" + (isHealer ? "我方" : "敌方") + "单位");
                return;
            }
            StringBuilder whoBuilder = new StringBuilder();
            HashMap<String, Integer> targets = new HashMap<>();
            for (UnitImpl unit : isHealer ? getControllablesInTeam() : enemies) {
                String name = unit.getName();
                if (!targets.containsKey(name)) {
                    targets.put(unit.getName(), isHealer ? getControllablesInTeam().indexOf(unit) : enemies.indexOf(unit));
                } else {
                    try {
                        Game game = Game.getGame();
                        System.out.println("存在具有相同名称的" + (isHealer ? "我方" : "敌方") + "单位，你要选第几个：");
                        int index = !Game.isAutoMode() ? Integer.parseInt(SCANNER.nextLine()) : game.calcAutoChoice(Game.AutoState.SAME_NAME);
                        UnitImpl target = isHealer ? getControllablesInTeam().get(index - 1) : enemies.get(index - 1);
                        if (isHealer) {
                            ((Healer) currentControllable).heal(currentControllable,target);
                        } else {
                            currentControllable.attack(target);
                        }
                        return;
                    } catch (IndexOutOfBoundsException e) {
                        System.out.println("没有那么多" + (isHealer ? "我方" : "敌方") + "单位");
                        return;
                    }
                }
            }
            whoBuilder.append("你要")
                    .append(isHealer ? "治疗" : "攻击")
                    .append("谁")
                    .append(targets.keySet());
            System.out.println(whoBuilder);

            Game game = Game.getGame();

            String which = !Game.isAutoMode() ? SCANNER.nextLine() : isHealer ? game.calcAutoChoice(Game.AutoState.HEAL) : game.calcAutoChoice(Game.AutoState.ATTACK);
            try {
                if (isHealer) {
                    Controllable controllable = getControllablesInTeam().get(targets.get(which));
                    ((Healer) currentControllable).heal(currentControllable,controllable);
                } else {
                    Enemy target = enemies.get(targets.get(which));
                    currentControllable.attack(target);
                }
            } catch (NullPointerException e) {
                System.out.println("不存在的单位，请重新选择");
                continue;
            }
            needStop = true;
        }
    }

    public void attack(){
        if(currentControllable != null){
            attackOrHeal();
        }
    }

    public void enemyMove(){
        for(Enemy enemy : enemies){
            if(enemy.isDied()){continue;}
            if(!getControllablesInTeam().isEmpty()) {
                ArrayList<Controllable> team = getControllablesInTeam();
                enemy.attack(team.get(Constants.RANDOM.nextInt(0, team.size())));
            }
        }
    }

    public boolean isFighting() {
        return isFighting;
    }

    public void setCurrentControllable(Controllable currentControllable) {
        this.currentControllable = currentControllable;
    }

    public ArrayList<Controllable> getControllablesInTeam(){
        ArrayList<Controllable> controllableInTeam = new ArrayList<>();
        for(Controllable controllable : controllables){
            if(controllable.isInTeam()){
                controllableInTeam.add(controllable);
            }
        }
        return controllableInTeam;
    }

    public ArrayList<Controllable> getControllables() {
        return controllables;
    }

    //显示双方状态
    public void viewStatus(){
        StringBuilder statusBuilder = new StringBuilder();
        statusBuilder.append("我方：")
                .append("\n");
        for(Controllable controllable : getControllablesInTeam()){
            statusBuilder.append("名字：")
                    .append(controllable.getName())
                    .append("\t")
                    .append("血量： ")
                    .append(controllable.getHp())
                    .append("\t")
                    .append("攻击力：")
                    .append(controllable.getDamage());
        }
        statusBuilder.append("\n")
                .append("敌方：")
                .append("\n");
        for(Enemy enemy : getEnemies()){
            statusBuilder.append("名字：")
                    .append(enemy.getName())
                    .append("\t")
                    .append("血量： ")
                    .append(enemy.getHp())
                    .append("\t")
                    .append("攻击力：")
                    .append(enemy.getDamage());
        }

        System.out.println(statusBuilder);
    }

    public ArrayList<Enemy> getEnemies() {
        return enemies;
    }
}
