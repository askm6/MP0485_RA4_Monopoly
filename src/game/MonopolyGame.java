package game;

import java.util.ArrayList;
import java.util.List;

public class MonopolyGame {

    private Board board;
    private Bank bank;
    private Dice dice;
    private List<Player> players;
    private int currentPlayerIndex;

    public MonopolyGame() {
        this.board = new Board();
        this.bank = new Bank(100000); // bank reserve
        this.dice = new Dice(6);
        this.players = new ArrayList<>();
        this.currentPlayerIndex = 0;
    }

    public void setupSimpleBoard() {
        // build small board with 8 properties
        board.addProperty(new Property("Carrer Pelai (Start)", 0, 0, 0));
        board.addProperty(new Property("Carrer de Balmes", 60, 2, 1));
        board.addProperty(new Property("Community Chest", 0, 0, 2));
        board.addProperty(new Property("Carrer d'Arago", 100, 4, 3));
        board.addProperty(new Property("Income Tax", 0, 0, 4));
        board.addProperty(new Property("Passeig de Gracia", 0, 30, 5));
        board.addProperty(new Property("Parc de la Ciutadella (Free Parking)", 0, 0, 6));
        board.addProperty(new Property("Avinguda Diagonal", 350, 35, 7));
    }

    public void addPlayer(Player p) {
        players.add(p);
    }

    public void playTurn() {
        if (players.isEmpty()) {
            return;
        }
        Player p = players.get(currentPlayerIndex);
        if (p.isBankrupt()) {
            advancePlayer();
            return;
        }

        int roll = dice.roll() + dice.roll(); // two dice
        System.out.println(p.getName() + " rolls " + roll);
        p.move(roll, board.size());
        Property landed = board.getSpace(p.getPosition());
        System.out.println(p.getName() + " lands on " + (landed != null ? landed.getName() : "an empty space"));

        if (landed != null) {
            if (!landed.isOwned() && landed.getPrice() > 0) {
                // automatic buy attempt for simplicity
                boolean bought = bank.sellProperty(landed, p);
                if (bought) {
                    System.out.println(p.getName() + " buys " + landed.getName() + " for " + landed.getPrice());
                } else {
                    System.out.println(p.getName() + " cannot afford " + landed.getName());
                }
            } else if (landed.isOwned() && landed.getOwner() != p) {
                Player owner = landed.getOwner();
                int rent = landed.getRent();
                System.out.println(p.getName() + " pays rent " + rent + " to " + owner.getName());
                p.pay(rent);
                owner.receive(rent);
            } else if (landed.getPrice() == 0 && "Income Tax".equals(landed.getName())) {
                int tax = 50;
                System.out.println(p.getName() + " pays income tax " + tax);
                p.pay(tax);
                bank.setMoneyReserve(bank.getMoneyReserve() + tax);
            }
        }

        if (p.getMoney() < 0) {
            p.setBankrupt(true);
            System.out.println(p.getName() + " is bankrupt!");
            // release properties (very simple logic)
            for (Property prop : board.getSpaces()) {
                if (prop.isOwned() && prop.getOwner() == p) {
                    prop.setOwner(null);
                }
            }
        }

        advancePlayer();
    }

    private void advancePlayer() {
        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
    }

    public boolean isGameOver() {
        int active = 0;
        for (Player p : players) {
            if (!p.isBankrupt()) {
                active++;
            }
        }
        return active <= 1;
    }

    public void printStatus() {
        System.out.println("---- Game status ----");
        System.out.println("Bank has " + bank.getMoneyReserve() + " euros");
        System.out.println("---------------------");
        for (Player p : players) {            
            System.out.println(p + ""+ this.board.getSpaces().get(p.getPosition()));
        }
        System.out.println("---------------------");
    }

    public static void main(String[] args) throws InterruptedException {
        MonopolyGame game = new MonopolyGame();
        game.setupSimpleBoard();

        game.addPlayer(new Player("Alice", 500));
        game.addPlayer(new Player("Bob", 500));
        game.addPlayer(new Player("Carol", 500));

        int turn = 0;
        while (!game.isGameOver() && turn < 50) { // limit turns for demo
            System.out.println("\nTurn " + (turn + 1));
            game.playTurn();
            game.printStatus();
            Thread.sleep(3000); // slight pause to read output
            turn++;
        }

        System.out.println("\nGame finished after " + turn + " turns.");
        for (Player p : game.players) {
            if (!p.isBankrupt()) {
                System.out.println("Winner candidate: " + p.getName() + " with " + p.getMoney());
            }
        }
    }
}
