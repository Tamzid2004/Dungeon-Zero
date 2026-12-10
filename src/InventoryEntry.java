public class InventoryEntry {
    private Item item;
    private int remainingUses;
    public InventoryEntry(Item item){
        this.item = item;
        this.remainingUses = item.getMaxUses();
    }
    public Item getItem() {return item;}
    public int getRemainingUses() {return remainingUses;}
    public String getItemName() {return item.getName();}
    public boolean consume(){
        if(remainingUses == -1){ return true;}
        if(remainingUses <= 0) {return false;}
        remainingUses--;
        return true;
    }
    public boolean use(Character target){
        if(!consume()) {return false;}
        item.use(target);
        return true;
    }
}
