public class HostilePlayer extends Enemy{
    private Inventory inventory = new Inventory();
    public HostilePlayer(String name, int health, int damage){
        super(name, health, damage);
    }
    public Inventory getInventory() {return inventory;}
}
