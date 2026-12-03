import java.time.LocalDateTime;

public class Auto implements Runnable  {
    private int pocetKol; //pocet kol, ktera ma auto ujet
    private String name;
    private int ujete = 0; //pocet uz ujetych kol
    private LocalDateTime casDokonceni;

    public Auto (int pocetKol, String name){
        this.pocetKol = pocetKol;
        this.name = name;
    }
    public LocalDateTime getCasDokonceni(){
        return casDokonceni;
    }

    public String getName() {
        return name;
    }
    @Override
    public void run() {
        for(int i=0; i<pocetKol; i++){
            int celkem = Zavod.pridejKolo();
            ujete++;
            System.out.println(name + " dokonocilo sve" + (i+1) + ". kolo. Celkovy pocet kol je " + celkem + ".");
        }
        casDokonceni = LocalDateTime.now();
    }
}