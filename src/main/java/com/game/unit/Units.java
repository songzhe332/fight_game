package com.game.unit;

import com.game.unit.animal.Bear;
import com.game.unit.animal.Cow;
import com.game.unit.animal.Rabbit;
import com.game.unit.animal.Tiger;
import com.game.unit.debug.Debugger;
import com.game.unit.fairy.Fairy;
import com.game.unit.villager.Villager;

public enum Units {
    RABBIT(Rabbit.class,"兔子",true),
    BEAR(Bear.class,"熊",true),
    VILLAGER(Villager.class,"村民",false),
    COW(Cow.class,"奶牛",true),
    TIGER(Tiger.class,"老虎",true),
    FAIRY(Fairy.class,"妖精",true),
    DEBUGGER(Debugger.class,null,false);
    final Class<? extends Unit> type;
    final String name;
    final boolean canEdit;
    Units(Class<? extends Unit> type,String name,boolean canEdit){
        this.type = type;
        this.name = name;
        this.canEdit = canEdit;
    }

    public String getName() {
        return name;
    }

    public boolean isCanEdit() {
        return canEdit;
    }

    public Class<? extends Unit> getType() {
        return type;
    }
}
