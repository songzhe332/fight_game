package com.game.unit;

public abstract class UnitImpl implements Unit{
    private float hp;
    private float maxHp;
    private float damage;
    private String name;
    private boolean isPlaceHolder;
    private boolean isDied;
    private boolean bleeding;

    public UnitImpl(){
        this(0.0f,0.0f,"");
    }

    public UnitImpl(float hp,float damage,String name){
        this.hp = hp;
        this.maxHp = hp;
        this.damage = damage;
        this.name = name;
    }

    @Override
    public void attack(UnitImpl target) {
        Skills.attack(this,target,damage);
        System.out.println(name + "攻击了" + target.name);
    }

    public void setHp(float hp) {
        this.hp = Math.min(hp,maxHp);
    }

    public void setHpAndMaxHp(float hp) {
        this.maxHp = hp;
        setHp(hp);
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getHp() {
        return hp;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name;
    }

    public boolean isPlaceHolder() {
        return isPlaceHolder;
    }

    public void setPlaceHolder(boolean placeHolder) {
        isPlaceHolder = placeHolder;
    }

    public float getDamage() {
        return damage;
    }

    public void setDied(boolean died) {
        isDied = died;
    }

    public boolean isDied() {
        return isDied;
    }

    public void setBleeding(boolean bleeding) {
        this.bleeding = bleeding;
    }

    public boolean isBleeding() {
        return bleeding;
    }

    public float getMaxHp() {
        return maxHp;
    }
}
