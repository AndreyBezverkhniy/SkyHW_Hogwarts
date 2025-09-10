package application.hogwarts.faculty;

import application.hogwarts.Hogwarts;

public class Koktevran extends Hogwarts {
    protected int intelligence; // ум
    protected int wisdom; // мудрость
    protected int wit; // остроумие
    protected int creativity; // творчество

    public Koktevran(String name, String surname, int magia, int destination, int intelligence, int wisdom, int wit, int creativity) {
        super(name, surname, magia, destination);
        this.intelligence = intelligence;
        this.wisdom = wisdom;
        this.wit = wit;
        this.creativity = creativity;
    }

    public static void compare(Koktevran student1, Koktevran student2) {
        if (student1 == null || student2 == null) {
            System.out.println("Can not compare when student is Null");
            return;
        }
        int sum1;
        sum1 = student1.intelligence + student1.wisdom + student1.wit + student1.creativity;
        int sum2;
        sum2 = student2.intelligence + student2.wisdom + student2.wit + student2.creativity;
        String studentDescription1 = student1.name + " " + student1.surname + " (" + sum1 + ")";
        String studentDescription2 = student2.name + " " + student2.surname + " (" + sum2 + ")";
        if (sum1 > sum2) {
            System.out.println(studentDescription1 + " лучший коктевранец, чем " +
                    studentDescription2);
        } else if (sum1 < sum2) {
            System.out.println(studentDescription2 + " лучший коктевранец, чем " +
                    studentDescription1);
        } else {
            System.out.println(studentDescription1 + " такой же коктевранец, как и " +
                    studentDescription2);
        }
    }

    @Override
    public void print() {
        super.print();
        System.out.println("факультет Коктевран");
        System.out.println("ум " + intelligence);
        System.out.println("мудрость " + wisdom);
        System.out.println("остроумие " + wit);
        System.out.println("творчество " + creativity);
    }

    public int getIntelligence() {
        return intelligence;
    }

    public void setIntelligence(int intelligence) {
        if (isFromZeroToHandred(intelligence)) {
            this.intelligence = intelligence;
        }
    }

    public int getWisdom() {
        return wisdom;
    }

    public void setWisdom(int wisdom) {
        if (isFromZeroToHandred(wisdom)) {
            this.wisdom = wisdom;
        }
    }

    public int getWit() {
        return wit;
    }

    public void setWit(int wit) {
        if (isFromZeroToHandred(wit)) {
            this.wit = wit;
        }
    }

    public int getCreativity() {
        return creativity;
    }

    public void setCreativity(int creativity) {
        if (isFromZeroToHandred(creativity)) {
            this.creativity = creativity;
        }
    }
}
