public class GestoreGioco {
    private final int numeroVincente;
    public GestoreGioco() {
        numeroVincente = 67;
    }
    public GestoreGioco(GestoreGioco gg){
        numeroVincente = gg.numeroVincente;
    }
    public void verifica(int num) {
        if (num == numeroVincente) {
            //verifica num
            System.out.println("hai vinto turista per sempre");
        }else
            System.out.println("hai perso (come dovevi aspettarti)");
    }
}
