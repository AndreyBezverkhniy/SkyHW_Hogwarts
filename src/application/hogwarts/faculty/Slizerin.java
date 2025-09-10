package application.hogwarts.faculty;

import application.hogwarts.Hogwarts;

public class Slizerin extends Hogwarts {
    protected int cunning; // хитрость
    protected int determination; // решительность
    protected int ambition; // амбициозность
    protected int resourcefulness; // находчивость
    protected int lustForPower; // жажда власти

    public Slizerin(String name, String surname, int magia, int destination, int cunning, int determination, int ambition, int resourcefulness, int lustForPower) {
        super(name, surname, magia, destination);
        this.cunning = cunning;
        this.determination = determination;
        this.ambition = ambition;
        this.resourcefulness = resourcefulness;
        this.lustForPower = lustForPower;
    }

    public static void compare(Slizerin student1, Slizerin student2) {
        if (student1 == null || student2 == null) {
            System.out.println("Can not compare when student is Null");
            return;
        }
        int sum1;
        sum1 = student1.cunning + student1.determination + student1.ambition + student1.resourcefulness + student1.lustForPower;
        int sum2;
        sum2 = student2.cunning + student2.determination + student2.ambition + student2.resourcefulness + student2.lustForPower;
        String studentDescription1 = student1.name + " " + student1.surname + " (" + sum1 + ")";
        String studentDescription2 = student2.name + " " + student2.surname + " (" + sum2 + ")";
        if (sum1 > sum2) {
            System.out.println(studentDescription1 + " лучший слизеринец, чем " +
                    studentDescription2);
        } else if (sum1 < sum2) {
            System.out.println(studentDescription2 + " лучший слизеринец, чем " +
                    studentDescription1);
        } else {
            System.out.println(studentDescription1 + " такой же слизеринец, как и " +
                    studentDescription2);
        }
    }

    @Override
    public void print() {
        super.print();
        System.out.println("факультет Слизерин");
        System.out.println("хитрость " + cunning);
        System.out.println("решительность " + determination);
        System.out.println("амбициозность " + ambition);
        System.out.println("находчивость " + resourcefulness);
        System.out.println("жажда власти " + lustForPower);
    }

    public int getCunning() {
        return cunning;
    }

    public void setCunning(int cunning) {
        if (isFromZeroToHandred(cunning)) {
            this.cunning = cunning;
        }
    }

    public int getDetermination() {
        return determination;
    }

    public void setDetermination(int determination) {
        if (isFromZeroToHandred(determination)) {
            this.determination = determination;
        }
    }

    public int getAmbition() {
        return ambition;
    }

    public void setAmbition(int ambition) {
        if (isFromZeroToHandred(ambition)) {
            this.ambition = ambition;
        }
    }

    public int getResourcefulness() {
        return resourcefulness;
    }

    public void setResourcefulness(int resourcefulness) {
        if (isFromZeroToHandred(resourcefulness)) {
            this.resourcefulness = resourcefulness;
        }
    }

    public int getLustForPower() {
        return lustForPower;
    }

    public void setLustForPower(int lustForPower) {
        if (isFromZeroToHandred(lustForPower)) {
            this.lustForPower = lustForPower;
        }
    }
}
