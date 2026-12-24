package com.game;

import com.game.unit.Controllable;
import com.game.unit.Enemy;
import com.game.unit.Zombie;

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

    public Turn(){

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
        for(int i = 0; i < enemyCount;i ++){
            if(Constants.RANDOM.nextInt(100) <= 30){
                enemies.add(new Zombie());
            }
        }
        if(enemies.isEmpty()){
            enemies.add(placeHolder);
        }
        System.out.println("生成了" + enemyCount + "个敌方单位，目前敌方单位表" + enemies);
        isFighting = true;
        while(isFighting){
            tickDeath();
            if(tickTurn()) {
                enemyMove();
            }
        }
    }

    public void tickDeath(){
        for(Enemy enemy : enemies){
            if(enemy.getHp() <= 0){
                diedEnemyCount ++;
            }
        }
        if(diedEnemyCount >= enemies.size()){
            System.out.println("敌方单位均已死亡，战斗结束");
            isFighting = false;
        }
    }

    public boolean tickTurn(){
        turnCount ++;
        if(isControlling) {
            try {
                System.out.println("你要进行什么操作 1 攻击、2 防御、3 逃跑");
                int action = Integer.parseInt(SCANNER.nextLine());
                switch (action) {
                    case 1 -> attack();
                    case 3 -> isFighting = false;
                    default -> Game.noImpl();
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

    public void attack(){
        boolean needStop = false;
        if(currentControllable != null){
            while(!needStop) {
                if (enemies.isEmpty()) {
                    System.out.println("当前没有地方单位");
                    return;
                }
                StringBuilder whoBuilder = new StringBuilder();
                HashMap<String, Integer> targets = new HashMap<>();
                for (Enemy enemy : enemies) {
                    targets.put(enemy.getName(), enemies.indexOf(enemy));
                }
                whoBuilder.append("你要攻击谁")
                        .append(targets);
                System.out.println(whoBuilder);
                String which = SCANNER.nextLine();
                try {
                    Enemy target = enemies.get(targets.get(which));
                    currentControllable.attack(target);
                } catch (NullPointerException e) {
                    System.out.println("不存在的单位，请重新选择");
                    continue;
                }
                needStop = true;
            }
        }
    }

    public void enemyMove(){
        for(Enemy enemy : enemies){
            ArrayList<Controllable> team = getControllablesInTeam();
            enemy.attack(team.get(Constants.RANDOM.nextInt(0,team.size())));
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
}
