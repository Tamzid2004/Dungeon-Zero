public class RoundManager {
    private Player player;
    private Enemy enemy;
    private boolean isOver;
    public RoundManager(Player player, Enemy enemy){
        this.player = player;
        this.enemy = enemy;
    }
    public boolean getIsOver() {return isOver;}
    public void playerAtk(){player.attack(enemy);}
    public void enemyAtk(){enemy.attack(player);}
    public void startRound(){
        if(isOver) {return;}
        playerAtk();
        enemyAtk();
        endRound();
        if(player.getHealth() <= 0 || enemy.getHealth() <= 0) {isOver = true;}
        if(isOver) {result();}
    }
    public void endRound(){
        player.tick();
        enemy.tick();
        if(player.getHealth() <= 0 || enemy.getHealth() <= 0){
            isOver = true;
            result();
        }
    }
    private void result(){
        if(player.getHealth() <= 0) {System.out.println("Defeat");}
        else if(enemy.getHealth() <= 0) {System.out.println("Victory");}
    }
}
