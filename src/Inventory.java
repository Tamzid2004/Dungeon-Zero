import java.util.ArrayList;
public class Inventory {
    private ArrayList<InventoryEntry> items = new ArrayList<>();
    public void addItem(Item item){
        items.add(new InventoryEntry(item));
    }
    public void showInventory(){
        if(items.isEmpty()){
            System.out.println("The inventory is empty.");
            return;
        }
        for(InventoryEntry entry: items){
            System.out.println(entry.getItemName() + " | Uses left: " + entry.getRemainingUses());
        }
    }
    public boolean useItem(int idx, Character target){
        if(idx < 0 || idx >= items.size()){
            System.out.println("Invalid item selection");
            return false;
        }
        InventoryEntry entry = items.get(idx);
        if(!entry.use(target)){ return false;}
        if(entry.getRemainingUses() == 0 && entry.getItem().getRemoveWhenDepleted()){ items.remove(idx);}
        return true;
    }
    public void testConsume(int idx) {items.get(idx).consume();}
}
