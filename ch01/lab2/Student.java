package ch01.lab2;

public class Student {
    public static void main(String[] args) {
        class testStudent {
            String name;
            double score;

            String calculateGrade() {
                if (score >= 80) {
                    return "A";
                } else if (score >= 70) {
                    return "B";
                } else if (score >= 60) {
                    return "C";
                } else if (score >= 50) {
                    return "D";
                } else {
                    return "F";
                }
            }
        }
        testStudent student1 = new testStudent();
        student1.name = "Alice";
        student1.score = 85;
        System.out.println(
                student1.name + " " + "มีคะแนน " + student1.score + " " + "มีเกรด " + student1.calculateGrade());

        testStudent student2 = new testStudent();
        student2.name = "Ao";
        student2.score = 85;
        System.out.println(
                student2.name + " " + "มีคะแนน " + student2.score + " " + "มีเกรด " + student2.calculateGrade());

        testStudent student3 = new testStudent();
        student3.name = "Nig";
        student3.score = 85;
        System.out.println(
                student3.name + " " + "มีคะแนน " + student3.score + " " + "มีเกรด " + student3.calculateGrade());

    }
}