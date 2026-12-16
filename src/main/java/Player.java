public class Player extends Participant {
    public String playerName;
    public long currentBalance;

    public Player(String playerName) { this.playerName = playerName; }

    public long bet(int amount) {
	setCurrentBalance(currentBalance - amount);
	if (currentBalance >= amount) { return amount; }
	else { return currentBalance; }
    }


    public void setCurrentBalance(long currentBalance) { this.currentBalance = Math.max(0, Math.min(currentBalance, Long.MAX_VALUE)); }
}
