public class Monster extends Enemy{
    public Monster(String name, int health, int damage){
        super(name, health, damage);
    }
    public void corrosiveSpit(Character target){
        if(getHealth() <= 0) {
            System.out.println(getName() + " has already fallen");
            return;
        }
        if(target.getHealth() <= 0){
            System.out.println(target.getName() + " has already fallen");
            return;
        }
        target.takeDamage(getDamage() * 2);
    }
    public void regenerate(){
        heal(3);
    }
}
