public class Character {
    private String name;
    private int health;
    private int maxHealth;
    private int damage;
    private boolean isPoisoned;
    private int poisonTurns;
    public Character(String name, int health, int damage){
        this.name = name;
        this.health = health;
        this.maxHealth = health;
        this.damage = damage;
    }
    public String getName() {return name;}
    public int getHealth() {return health;}
    public int getDamage() {return damage;}
    public void attack(Character target){
        if(health <= 0) {
            System.out.println(name + " has already fallen");
            return;
        }
        if(target.health <= 0){
            System.out.println(target.name + " has already fallen");
            return;
        }
        target.takeDamage(damage);
    }
    public void takeDamage(int dmg){
        if(health <= 0) {
            System.out.println(name + " has already fallen");
            return;
        }
        if(dmg < 0){
            System.out.println("The attack failed");
            return;
        }
        if(dmg >= health) {
            health = 0;
            System.out.println(name + " has fallen!");
        }
        else {health -= dmg;}
    }
    public void poison(){
        if(health <= 0){
            System.out.println(name + " has already fallen");
            return;
        }
        if(isPoisoned){
            System.out.println("Already poisoned");
            return;
        }
        isPoisoned = true;
        poisonTurns = 3;
    }
    public void processPoison(){
        if(!isPoisoned) {return;}
        takeDamage(2);
        if(health <= 0){
            poisonTurns = 0;
            isPoisoned = false;
            return;
        }
        poisonTurns -= 1;
        if(poisonTurns == 0) {isPoisoned = false;}
    }
    public void heal(int amount){
        if(health <= 0){
            System.out.println(name + " has already fallen");
            return;
        }
        if(amount < 0){
            System.out.println("Heal failed");
            return;
        }
        if(amount + health > maxHealth) {health = maxHealth;}
        else {health += amount;}
    }
}
