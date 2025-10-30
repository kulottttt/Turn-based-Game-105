public class Warrior extends GameCharacter { //RUN ON BattleGame.java  //RUN ON BattleGame.java //RUN ON BattleGame.java    
    public Warrior(String name) {
        super(name, 100, 15);  //if error error: can't find main(String[]) method in class: persist run on battlegame.java
    }

    @Override
    public int specialMove() {
        return 30; 
    }

    public int secretMove() {
        return 35; 
    }
}
