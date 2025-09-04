import java.util.ArrayList;
import java.util.List;

public class SpravaMazlicku {

    public int vypocetPrumernehoVeku(List<Mazlicek> mazlici) {
        int i = 0;
        for (Mazlicek m : mazlici) {
            i = i + m.getVek();
        }
        i = i/mazlici.size();
        return i;
    }

    public double vypocetPrumerneVahy(List<Mazlicek> mazlici) {
        double i = 0;
        for (Mazlicek m : mazlici) {
            i = (i + m.getVaha());
        }
        i = i/mazlici.size();
        return i;
    }

    public List<Mazlicek> najdiMazlickaPodleJmena(String jmeno, List<Mazlicek> mazlici) {
        int o = 0;
        ArrayList<Mazlicek> Jmeno = new ArrayList<Mazlicek>();
        for (int i = 0; i < mazlici.size(); i++) {
            if (jmeno.equals(mazlici.get(i).getJmeno())) {
                Jmeno.add(mazlici.get(i));
                o++;
            }
            if (o == 0){
                System.out.println("Mazlíček: " + jmeno + " neexistuje.");
            }
        }
        return Jmeno;
    }

    public List<Mazlicek> filtrujMazlickyPodleDruhu(String druh, List<Mazlicek> mazlici) {
        ArrayList<Mazlicek> Druh = new ArrayList();
        for (int i = 0; i < mazlici.size(); i++) {
            if (druh.equals(mazlici.get(i).getDruh())) {
                Druh.add(mazlici.get(i));
            }
        }
        return Druh;
    }


}
