package com.game.place;

public abstract class Place {
    private String name;
    private boolean playerIsInHere;

    public Place(String name){
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void enter(){
        playerIsInHere = true;
    }

    public void quit(){
        playerIsInHere = false;
    }

    public abstract void doAction();

    @Override
    public String toString() {
        return getName();
    }
}
