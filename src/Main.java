import java.util.Scanner;
import java.util.ArrayList;


public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SpravaMazlicku spravaMazlicku = new SpravaMazlicku();
/*
        Mazlicek kocka = new Mazlicek("Pytel", "kočka", 43, 85.6);
        Mazlicek pes = new Mazlicek("Koště", "pes", 63, 25.1);
        Mazlicek kralik = new Mazlicek("Koule", "kralik", 12, 20);
*/
        ArrayList<Mazlicek> mazlici = new ArrayList<>();
        /*
        mazlici.add(kocka);
        mazlici.add(pes);
        mazlici.add(kralik);

        for (Mazlicek m : mazlici) {
            System.out.println(m);
        }

         */
        for (int o = 0; o == 0; o = 0) {


            System.out.println("Zdravím!!!");
            System.out.println("1. Přidat mazlíčka");
            System.out.println("2. Výpis");
            System.out.println("3. Průměrný věk");
            System.out.println("4. Průměrná váha");
            System.out.println("5. Hledej podle jména");
            System.out.println("6. Hledej podle druhu");


            int i = sc.nextInt();
            sc.nextLine();

            switch (i) {
                case 1:
                    System.out.print("Napiš jméno:");
                    String jmeno = sc.nextLine();
                    System.out.print("Napiš druh:");
                    String druh = sc.nextLine();
                    System.out.print("Napiš věk:");
                    int vek = sc.nextInt();
                    System.out.print("Napiš váhu:");
                    double vaha = sc.nextDouble();
                    Mazlicek mazlicek = new Mazlicek(jmeno, druh, vek, vaha);
                    mazlici.add(mazlicek);
                    break;
                case 2:
                    for (Mazlicek m : mazlici) {
                        System.out.println(m);
                    }
                    break;
                case 3:
                    System.out.println(spravaMazlicku.vypocetPrumernehoVeku(mazlici));
                    break;
                case 4:
                    System.out.println(spravaMazlicku.vypocetPrumerneVahy(mazlici));
                    break;
                case 5:
                    System.out.println(spravaMazlicku.najdiMazlickaPodleJmena("Pepa", mazlici));
                    break;
                case 6:
                    System.out.println(spravaMazlicku.filtrujMazlickyPodleDruhu("pes", mazlici));
            }
        }


    }
        }
        /*
    }

         */