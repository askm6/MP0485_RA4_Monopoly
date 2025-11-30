package game;

public class Bank {

    private int moneyReserve;

    public Bank(int initialReserve) {
        this.moneyReserve = initialReserve;
    }

    public int getMoneyReserve() {
        return moneyReserve;
    }

    public void setMoneyReserve(int moneyReserve) {
        moneyReserve = this.moneyReserve;
    }

    public boolean sellProperty(Property property, Player buyer) {
        if (property.isOwned()) {
            return false;
        }
        if (buyer.getMoney() < property.getPrice()) {
            return false;
        }

        buyer.pay(property.getPrice());
        property.setOwner(buyer);
        moneyReserve += property.getPrice();
        return true;
    }

    public void payPlayer(Player player, int amount) {
        player.receive(amount);
        moneyReserve -= amount;
    }
}
