package com.game.field;

import com.game.unit.UnitImpl;

public class Field {
    private String name;
    private UnitImpl filedMaker;
    private int fieldTimer;

    public Field(String name,int maxTime){
        this.name = name;
        this.fieldTimer = maxTime;
    }

    public void setFieldTimer(int fieldTimer) {
        this.fieldTimer = fieldTimer;
    }

    public int getFieldTimer() {
        return fieldTimer;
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

    @Override
    public boolean equals(Object obj) {
        if(obj instanceof Field){
            return name.equals(((Field) obj).name);
        }
        return false;
    }
}
