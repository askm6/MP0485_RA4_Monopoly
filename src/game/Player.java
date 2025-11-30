package game;

public class Player {

    private String name="NPC";
    private int money;
    private int position;
    private boolean bankrupt;

    public Player(String name, int startingMoney) {
        this.name = this.name.toUpperCase();       
        this.money = startingMoney;
        this.position = 0;
        this.bankrupt = false;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMoney() {
        return money;
    }

    public void setMoney(int money) {
        this.money = money;        
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public boolean isBankrupt() {
        return bankrupt;
    }

    public void setBankrupt(boolean bankrupt) {
        this.bankrupt = bankrupt;
    }

    public void move(int steps, int boardSize) {
        position = (position + steps) % boardSize;
    }

    public void pay(int amount) {
        setMoney(this.money - amount);
    }

    public void receive(int amount) {
        setMoney(this.money + amount);
    }

    @Override
    public String toString() {
        return "Player with name=" + name + ", has money=" + money + " euros, " + "bankrupt status=" + bankrupt + ", and his/her position is =" + position + ",";
    }
    
    
}
