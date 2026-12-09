public class Main{
    public static void main(String[] args) {
    Player p1 = new Player("Tamzid", 10, 10);
    Monster m1 = new Monster("Slime", 10, 2);
    HostilePlayer h1 = new HostilePlayer("Jess", 100, 10);
    System.out.println("Player spawned!");
    System.out.println("Name: " + p1.getName());
    System.out.println("Health: " + p1.getHealth());
    System.out.println("Name: " + m1.getName());
    System.out.println("Health: " + m1.getHealth());
    System.out.println("Name: " + h1.getName());
    System.out.println("Health: " + h1.getHealth());
    // p1.attack(m1);
    // m1.attack(p1);
    // System.out.println(p1.getName() + " : " + p1.getHealth());
    // System.out.println(m1.getName() + " : " + m1.getHealth());
    // m1.corrosiveSpit(p1);
    // p1.attack(m1);
    // m1.regenerate();
    // System.out.println(m1.getName() + " : " + m1.getHealth());
    System.out.println(p1.getName() + " : " + p1.getHealth());
    m1.corrosiveSpit(p1);
    p1.poison();
    p1.processPoison();
    p1.processPoison();
    p1.processPoison();
    p1.processPoison();
    System.out.println(p1.getName() + " : " + p1.getHealth());
    p1.poison();
    p1.processPoison();
    p1.processPoison();
    p1.processPoison();
    System.out.println(p1.getName() + " : " + p1.getHealth());
    }
}