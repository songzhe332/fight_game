package com.game;

import com.game.unit.Controllable;
import com.game.unit.Unit;
import com.game.unit.Units;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Scanner;

public class Game {
    private static final Scanner SCANNER = Constants.SCANNER;
    private Turn turn = new Turn();
    private boolean isRunning;
    public static void main(String[] args) {
        Game game = new Game();
        game.run();
    }

    public void run(){
        isRunning = true;
        while(isRunning) {
            System.out.println("请选择操作，1 开始战斗、2 编辑编队、3 查看敌我信息、4 退出");
            try {
                int input = Integer.parseInt(SCANNER.nextLine());
                switch (input) {
                    case 1 -> startFighting();
                    case 2 -> editTeam();
                    case 3 -> viewStatus();
                    case 4 -> isRunning = false;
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

    public void editTeam(){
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
        ArrayList<String> controllableNames = new ArrayList<>();
        ArrayList<Class<? extends Unit>> controllableTypes = new ArrayList<>();
        for(Units unit : Units.values()){
            if(Controllable.class.isAssignableFrom(unit.getType())) {
                controllableNames.add(unit.getName());
                controllableTypes.add(unit.getType());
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
}
