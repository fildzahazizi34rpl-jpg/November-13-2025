public class Soloist extends Artist {
    String debutSong;

    Soloist(String n, int a, String g, String ds) {
        super(n, a, g);
        debutSong = ds;
    }

    void showInfo() {
        super.showInfo();
        System.out.println("Lagu Debut: " + debutSong);
    }
}