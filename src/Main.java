import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Player p1 = new Player("Tamzid", 100, 10);
        Monster m1 = new Monster("Slime", 20, 2);
        HostilePlayer h1 = new HostilePlayer("Jess", 100, 10);
        //     roundCount++;
        //}
        // Inventory inventory = new Inventory();
        // HealingPotion potion = new HealingPotion(10);
        // inventory.addItem(potion);
        // inventory.addItem(potion);
        // inventory.testConsume(0);
        // inventory.showInventory();
        // HealingPotion potion = new HealingPotion(10);
        // p1.getInventory().addItem(potion);
        // p1.getInventory().addItem(potion);
        // h1.getInventory().addItem(potion);
        // h1.getInventory().testConsume(0);
        // System.out.println(p1.getName() + ":");
        // p1.getInventory().showInventory();
        // System.out.println(h1.getName() + ":");
        // h1.getInventory().showInventory();
        HealingPotion potion = new HealingPotion(10);
        p1.takeDamage(20);
        System.out.println("Before: " + p1.getHealth());
        p1.getInventory().addItem(potion);
        p1.getInventory().showInventory();
        p1.getInventory().useItem(0, p1);
        System.out.println("After: " + p1.getHealth());
        p1.getInventory().showInventory();
    }
}