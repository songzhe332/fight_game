package com.game.field;

import com.game.unit.UnitImpl;

public class Field {
    private String name;
    private UnitImpl filedMaker;

    public Field(String name){
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return getName();
    }

    public void giveEffect(){

    }

    public void setFiledMaker(UnitImpl filedMaker) {
        this.filedMaker = filedMaker;
    }

    public UnitImpl getFiledMaker() {
        return filedMaker;
    }
}
