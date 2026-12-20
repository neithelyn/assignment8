import java.util.Scanner;

class Student {
    String name;
    int mathScore;
    int physicsScore;
    int chemistryScore;

    Student(String name, int mathScore, int physicsScore, int chemistryScore) {
        this.name = name;
        this.mathScore = mathScore;
        this.physicsScore = physicsScore;
        this.chemistryScore = chemistryScore;
    }

    double average() {
        return (mathScore + physicsScore + chemistryScore) / 3.0;
    }

    boolean hasPassed() {
        return mathScore >= 50 && physicsScore >= 50 && chemistryScore >= 50;
    }
}

public class task7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            Student s = new Student(sc.next(), sc.nextInt(), sc.nextInt(), sc.nextInt());
            if (s.hasPassed()) {
                System.out.println(s.name + " " + s.average());
            }
        }
    }
}