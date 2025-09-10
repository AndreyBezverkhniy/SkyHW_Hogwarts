package application.hogwarts;

import application.hogwarts.faculty.Griffindor;
import application.hogwarts.faculty.Koktevran;
import application.hogwarts.faculty.Puffinduy;
import application.hogwarts.faculty.Slizerin;

public class Main {
    public static void main(String[] args) {
        Griffindor GarryPoter = new Griffindor("Garry", "Poter", 50, 40, 60, 90, 80);
        Griffindor GermionaGreynjer = new Griffindor("Germiona", "Greynjer", 40, 60, 50, 70, 60);
        Griffindor RonWisley = new Griffindor("Ron", "Wisley", 30, 40, 50, 70, 70);
        GarryPoter.print();
        Griffindor.compare(GarryPoter, GermionaGreynjer);
        System.out.println();
        Puffinduy ZahariaSmith = new Puffinduy("Zaharia", "Smith", 40, 30, 50, 40, 30);
        Puffinduy SederikDiggery = new Puffinduy("Sederik", "Diggery", 30, 20, 60, 50, 40);
        Puffinduy JastinFinchFletchly = new Puffinduy("Jastin", "FinchFletchly", 40, 30, 40, 50, 30);
        ZahariaSmith.print();
        Puffinduy.compare(ZahariaSmith, SederikDiggery);
        System.out.println();
        Koktevran JoChang = new Koktevran("Jo", "Chang", 60, 50, 40, 30, 20, 10);
        Koktevran PadmaPatil = new Koktevran("Padma", "Patil", 50, 30, 10, 20, 30, 40);
        Koktevran MarcusBelby = new Koktevran("Marcus", "Belby", 50, 40, 10, 20, 30, 20);
        JoChang.print();
        Koktevran.compare(JoChang, PadmaPatil);
        System.out.println();
        Slizerin DrakoMalfoy = new Slizerin("Drako", "Malfoy", 50, 50, 50, 50, 50, 50, 50);
        Slizerin GrehemMontegu = new Slizerin("Grehem", "Montegu", 40, 40, 30, 20, 30, 10, 10);
        Slizerin GregoryGoyl = new Slizerin("Gregory", "Goyl", 10, 20, 40, 30, 40, 20, 10);
        DrakoMalfoy.print();
        Slizerin.compare(GrehemMontegu, GregoryGoyl);
        System.out.println();
        Hogwarts.compareUniversaly(GarryPoter, DrakoMalfoy);
    }
}
