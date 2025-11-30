package game;

public class Property {

    private String name;
    private int price;
    private int rent;
    private Player owner; 
    private int position;

    public Property(String name, int price, int rent, int position) {
        this.name = name;
        this.price = price;
        this.rent = rent;
        this.position = position;
        this.owner = null;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getRent() {
        return rent;
    }

    public void setRent(int rent) {
        this.rent = rent;
    }

    public Player getOwner() {
        return owner;
    }

    public void setOwner(Player owner) {
        this.owner = owner;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public boolean isOwned() {
        return owner != null;
    }
}
