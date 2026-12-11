public abstract class Item {
    private String name;
    private String description;
    private String type;
    private int maxUses;
    private boolean removeWhenDepleted;
    public Item(String name, String description, String type, int maxUses, boolean removeWhenDepleted){
        this.name = name;
        this.description = description;
        this.type = type;
        this.maxUses = maxUses;
        this.removeWhenDepleted = removeWhenDepleted;
    }
    public String getName() {return name;}
    public String getDescription() {return description;}
    public String getType() {return type;}
    public int getMaxUses() {return maxUses;}
    public boolean getRemoveWhenDepleted() {return removeWhenDepleted;}
    public abstract void use(Character target);
}
