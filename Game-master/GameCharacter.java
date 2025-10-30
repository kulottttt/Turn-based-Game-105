public abstract class GameCharacter { //RUN ON BattleGame.java 
    protected String name;  //RUN ON BATTLEGAME.JAVA
    protected int hp; //RUN ON BattleGame.java
    protected int attackDamage;  //if error error: can't find main(String[]) method in class: persist run on battlegame.java

    public GameCharacter(String name, int hp, int attackDamage) {
        this.name = name;
        this.hp = hp;
        this.attackDamage = attackDamage;
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public boolean isAlive() {
        return hp > 0;
    }

    public void takeDamage(int damage) {
        hp -= damage;
        if (hp < 0) hp = 0;
    }

    public int attack() {
        return attackDamage;
    }

    
    public abstract int specialMove();
}
