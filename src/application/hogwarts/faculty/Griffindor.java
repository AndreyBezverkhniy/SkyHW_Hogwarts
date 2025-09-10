package application.hogwarts.faculty;

import application.hogwarts.Hogwarts;

public class Griffindor extends Hogwarts {
    protected int nobility; // благородство
    protected int honor; // честь
    protected int courage; // храбрость

    public Griffindor(String name, String surname, int magia, int destination, int nobility, int honor, int courage) {
        super(name, surname, magia, destination);
        this.nobility = nobility;
        this.honor = honor;
        this.courage = courage;
    }

    public static void compare(Griffindor student1, Griffindor student2) {
        if (student1 == null || student2 == null) {
            System.out.println("Can not compare when student is Null");
            return;
        }
        int sum1;
        sum1 = student1.courage + student1.nobility + student1.honor;
        int sum2;
        sum2 = student2.courage + student2.nobility + student2.honor;
        String studentDescription1 = student1.name + " " + student1.surname + " (" + sum1 + ")";
        String studentDescription2 = student2.name + " " + student2.surname + " (" + sum2 + ")";
        if (sum1 > sum2) {
            System.out.println(studentDescription1 + " лучший гриффиндорец, чем " +
                    studentDescription2);
        } else if (sum1 < sum2) {
            System.out.println(studentDescription2 + " лучший гриффиндорец, чем " +
                    studentDescription1);
        } else {
            System.out.println(studentDescription1 + " такой же гриффиндорец, как и " +
                    studentDescription2);
        }
    }

    @Override
    public void print() {
        super.print();
        System.out.println("факультет Гриффиндор");
        System.out.println("благородство " + nobility);
        System.out.println("честь " + honor);
        System.out.println("храбрость " + courage);
    }

    public int getNobility() {
        return nobility;
    }

    public void setNobility(int nobility) {
        if (isFromZeroToHandred(nobility)) {
            this.nobility = nobility;
        }
    }

    public int getHonor() {
        return honor;
    }

    public void setHonor(int honor) {
        if (isFromZeroToHandred(honor)) {
            this.honor = honor;
        }
    }

    public int getCourage() {
        return courage;
    }

    public void setCourage(int courage) {
        if (isFromZeroToHandred(courage)) {
            this.courage = courage;
        }
    }
}
