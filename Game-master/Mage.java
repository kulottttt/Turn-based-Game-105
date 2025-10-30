public class Mage extends GameCharacter { //RUN ON BattleGame.java //   RUN ON BattleGame.java //RUN ON BattleGame.java //RUN ON BattleGame.java
    public Mage(String name) {
        super(name, 100, 20);  //if error error: can't find main(String[]) method in class: persist run on battlegame.java
    }

    @Override
    public int specialMove() {
        return 35; 
    }

    public int secretPower() {
        return 40; 
    }
}
