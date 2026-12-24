package com.game.unit;

public enum Units {
    RABBIT(Rabbit.class,"兔子");
    final Class<? extends Unit> type;
    final String name;
    Units(Class<? extends Unit> type,String name){
        this.type = type;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Class<? extends Unit> getType() {
        return type;
    }
}
