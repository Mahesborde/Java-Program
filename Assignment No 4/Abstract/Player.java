abstract class Player1 {

    public abstract void fitness();

    public void game() {
        System.out.println("Cricket");
    }
}

public class Player extends Player1 {

    public void fitness() {
        System.out.println("Good");
    }

    public static void main(String[] args) {
        Player p = new Player();
        p.fitness();
        p.game();
    }
}