package com.game.unit;

public abstract class Controllable extends UnitImpl{
    private boolean isInTeam;

    public void setInTeam(boolean inTeam) {
        isInTeam = inTeam;
    }

    public boolean isInTeam() {
        return isInTeam;
    }

    public Controllable(float hp,float damage,String name){
        super(hp,damage,name);
    }
}
