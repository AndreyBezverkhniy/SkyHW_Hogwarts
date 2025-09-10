package application.hogwarts.faculty;

import application.hogwarts.Hogwarts;

public class Puffinduy extends Hogwarts {
    protected int hardWork; // трудолюбие
    protected int loyalty; // верность
    protected int honesty; // честность

    public Puffinduy(String name, String surname, int magia, int destination, int hardWork, int loyalty, int honesty) {
        super(name, surname, magia, destination);
        this.hardWork = hardWork;
        this.loyalty = loyalty;
        this.honesty = honesty;
    }

    public static void compare(Puffinduy student1, Puffinduy student2) {
        if (student1 == null || student2 == null) {
            System.out.println("Can not compare when student is Null");
            return;
        }
        int sum1;
        sum1 = student1.hardWork + student1.loyalty + student1.honesty;
        int sum2;
        sum2 = student2.hardWork + student2.loyalty + student2.honesty;
        String studentDescription1 = student1.name + " " + student1.surname + " (" + sum1 + ")";
        String studentDescription2 = student2.name + " " + student2.surname + " (" + sum2 + ")";
        if (sum1 > sum2) {
            System.out.println(studentDescription1 + " лучший пуффиндуец, чем " +
                    studentDescription2);
        } else if (sum1 < sum2) {
            System.out.println(studentDescription2 + " лучший пуффиндуец, чем " +
                    studentDescription1);
        } else {
            System.out.println(studentDescription1 + " такой же пуффиндуец, как и " +
                    studentDescription2);
        }
    }

    @Override
    public void print() {
        super.print();
        System.out.println("факультет Пуффиндуй");
        System.out.println("трудолюбие " + hardWork);
        System.out.println("верность " + loyalty);
        System.out.println("честность " + honesty);
    }

    public int getHardWork() {
        return hardWork;
    }

    public void setHardWork(int hardWork) {
        if (isFromZeroToHandred(hardWork)) {
            this.hardWork = hardWork;
        }
    }

    public int getLoyalty() {
        return loyalty;
    }

    public void setLoyalty(int loyalty) {
        if (isFromZeroToHandred(loyalty)) {
            this.loyalty = loyalty;
        }
    }

    public int getHonesty() {
        return honesty;
    }

    public void setHonesty(int honesty) {
        if (isFromZeroToHandred(honesty)) {
            this.honesty = honesty;
        }
    }
}
