package ch01.lab3;

public class StudentDemo {
        public static void main(String[] args) {

                Student student1 = new Student();
                student1.name = "Alice";
                student1.score = 85;
                System.out.println(student1.name + " " + "มีคะแนน " + student1.score + " " + "มีเกรด "
                                + student1.calculateGrade());

                Student student2 = new Student();
                student2.name = "Ao";
                student2.score = 65;
                System.out.println(student2.name + " " + "มีคะแนน " + student2.score + " " + "มีเกรด "
                                + student2.calculateGrade());

                Student student3 = new Student();
                student3.name = "Nig";
                student3.score = 55;
                System.out.println(student3.name + " " + "มีคะแนน " + student3.score + " " + "มีเกรด "
                                + student3.calculateGrade());

        }
}