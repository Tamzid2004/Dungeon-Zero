public class Player extends Character{
    private Inventory inventory = new Inventory();
    public Player(String name, int health, int damage){
        super(name, health, damage);
    }
    public Inventory getInventory() {return inventory;}
}
