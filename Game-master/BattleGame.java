import javax.swing.JOptionPane; //RUN HERE RUN HERE 
                           //RUN HERE RUN HERE
                           //RUN HERE RUN HERE
public class BattleGame {
    public static void main(String[] args) {
        
        String mageName = JOptionPane.showInputDialog("Enter Mage's name:");
        String warriorName = JOptionPane.showInputDialog("Enter Warrior's name:");

        Mage mage = new Mage(mageName);
        Warrior warrior = new Warrior(warriorName);

        JOptionPane.showMessageDialog(null, "Game starts! Both have 100 HP!");

        int turn = 1;

       
        while (mage.isAlive() && warrior.isAlive()) {
            
            int mageChoice = getValidChoice(
                    "Turn " + turn + ":\n" + mage.getName() + "'s move:\n(1) Fireball\n(2) Secret Power"
            );

            int mageDamage;
            if (mageChoice == 1) {
                mageDamage = mage.specialMove();
                JOptionPane.showMessageDialog(null, mage.getName() + " casts Fireball! (" + mageDamage + " damage)");
            } else {
                mageDamage = mage.secretPower();
                JOptionPane.showMessageDialog(null, mage.getName() + " unleashes Secret Power! (" + mageDamage + " damage)");
            }

            warrior.takeDamage(mageDamage);
            if (!warrior.isAlive()) break;

          
            int warriorChoice = getValidChoice(
                    warrior.getName() + "'s move:\n(1) Sword Slash\n(2) Special Move"
            );

            int warriorDamage;
            if (warriorChoice == 1) {
                warriorDamage = warrior.specialMove();
                JOptionPane.showMessageDialog(null, warrior.getName() + " slashes with his sword! (" + warriorDamage + " damage)");
            } else {
                warriorDamage = warrior.secretMove();
                JOptionPane.showMessageDialog(null, warrior.getName() + " performs Special Move! (" + warriorDamage + " damage)");
            }

            mage.takeDamage(warriorDamage);

            
            JOptionPane.showMessageDialog(
                    null,
                    "HP Status:\n" +
                            mage.getName() + " (Mage): " + mage.getHp() + " HP\n" +
                            warrior.getName() + " (Warrior): " + warrior.getHp() + " HP"
            );

            turn++;
        }

        
        String winner = mage.isAlive() ? mage.getName() : warrior.getName();
        JOptionPane.showMessageDialog(null, "🎉 " + winner + " wins the battle!");
    }

    
    private static int getValidChoice(String message) {
        while (true) {
            String input = JOptionPane.showInputDialog(message);

            
            if (input == null) {
                JOptionPane.showMessageDialog(null, "Game cancelled!");
                System.exit(0);
            }

            try {
                int choice = Integer.parseInt(input);
                if (choice == 1 || choice == 2) {
                    return choice; 
                } else {
                    JOptionPane.showMessageDialog(null, "❌ Invalid choice! Please enter 1 or 2 only.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "⚠ Please enter a valid number!");
            }
        }
    }
}
