public class HealingPotion extends Item{
    private int healAmount;
    public HealingPotion(int healAmount){
        super("Healing Potion", "Restores Health", "Consumable", 5, true);
        this.healAmount = healAmount;
    }
    public int getHealAmount() {return healAmount;}
    @Override
    public void use(Character target){
        target.heal(healAmount);
    }
}
