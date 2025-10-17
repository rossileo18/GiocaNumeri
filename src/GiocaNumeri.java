public class GiocaNumeri {
    public static void main(String[] args) {
        System.out.println("INIZIO!");
        GestoreGioco gestore = new GestoreGioco();
        Giocatore g1 = new Giocatore("Pippo", gestore);
        Giocatore g2 = new Giocatore("Pippi", gestore);
        g1.start();
        g2.start();
        try {
            g1.join();
            g2.join();
        } catch (InterruptedException e) {
            System.out.println("errore");
        }
        System.out.println("FINE GIOCO!");
    }
}
