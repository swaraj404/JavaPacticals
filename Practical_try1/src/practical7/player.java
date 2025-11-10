package practical7;

class Player {
    String gname;

    Player(String gname) {
        this.gname = gname;
    }
}

// ---------------- Cricket Player ----------------
class Cricket_Player extends Player {
    int no_of_player;

    Cricket_Player(String gname, int no_of_player) {
        super(gname);
        this.no_of_player = no_of_player;
    }

    void display() {
        System.out.println("Game Name       : " + gname);
        System.out.println("Number of Player: " + no_of_player);
        System.out.println("--------------------------------");
    }
}

// ---------------- Football Player ----------------
class Football_Player extends Player {
    int no_of_player;

    Football_Player(String gname, int no_of_player) {
        super(gname);
        this.no_of_player = no_of_player;
    }

    void display() {
        System.out.println("Game Name       : " + gname);
        System.out.println("Number of Player: " + no_of_player);
        System.out.println("--------------------------------");
    }
}

// ---------------- Hockey Player ----------------
class Hockey_Player extends Player {
    int no_of_player;

    Hockey_Player(String gname, int no_of_player) {
        super(gname);
        this.no_of_player = no_of_player;
    }

    void display() {
        System.out.println("Game Name       : " + gname);
        System.out.println("Number of Player: " + no_of_player);
        System.out.println("--------------------------------");
    }
}


// ---------------- Main Class ----------------
public class player {

    public static void main(String[] args) {

        Cricket_Player c = new Cricket_Player("Cricket", 11);
        Football_Player f = new Football_Player("Football", 11);
        Hockey_Player h = new Hockey_Player("Hockey", 6);

        c.display();
        f.display();
        h.display();
    }
}
