public class Main{
    public static void main(String[] args) {
    Player p1 = new Player("Tamzid", 6, 2);
    Monster m1 = new Monster("Slime", 20, 0);
    HostilePlayer h1 = new HostilePlayer("Jess", 100, 10);
    System.out.println("Player spawned!");
    System.out.println("Name: " + p1.getName());
    System.out.println("Health: " + p1.getHealth());
    System.out.println("Name: " + m1.getName());
    System.out.println("Health: " + m1.getHealth());
    System.out.println("Name: " + h1.getName());
    System.out.println("Health: " + h1.getHealth());
    // p1.tick();
    // p1.tick();
    // p1.tick();
    // p1.tick();
    // System.out.println(p1.getName() + " : " + p1.getHealth());
    // p1.poison();
    // p1.tick();
    // p1.tick();
    // p1.tick();
    // System.out.println(p1.getName() + " : " + p1.getHealth());
    //System.out.println(p1.getName() + " : " + p1.getHealth());
    // p1.poison();
    // for(int i = 1; i <= 3; i++){
    //     p1.tick();
    //     System.out.println("Tick " + i + " | HP: " + p1.getHealth());
    // }
    // System.out.println(p1.getName() + " : " + p1.getHealth());
    // System.out.println(m1.getName() + " : " + m1.getHealth());
    // p1.poison();
    // m1.poison();
    // round.endRound();
    // round.endRound();
    // round.endRound();
    // System.out.println(p1.getName() + " : " + p1.getHealth());
    // System.out.println(m1.getName() + " : " + m1.getHealth());
    RoundManager round = new RoundManager(p1, m1);
//     for(int i = 1; i <= 5; i++){
//     System.out.println("--- Round " + i + " ---");
//     round.startRound();

//     System.out.println(p1.getName() + " : " + p1.getHealth());
//     System.out.println(m1.getName() + " : " + m1.getHealth());
// }
int roundCount = 1;
p1.poison();
while(!round.getIsOver()){
    System.out.println("--- Round " + roundCount + " ---");
    round.startRound();

    System.out.println(p1.getName() + " : " + p1.getHealth());
    System.out.println(m1.getName() + " : " + m1.getHealth());

    roundCount++;
}
    }
}