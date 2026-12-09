package ch01.lab1;

import java.util.Scanner;

public class lab1_684259019 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("ระบุชื่อของคุณ");
        String name = sc.nextLine();

        System.out.println("ระบุคะแนนเก็บ");
        int accPoint = sc.nextInt();

        System.out.println("ระบุคะแนนกลางภาค");
        int midPoint = sc.nextInt();

        System.out.println("ระบุคะแนนปลายภาค");
        int finalPoint = sc.nextInt();

        int sum = accPoint + midPoint + finalPoint;

        System.out.println("คะแนนรวมทั้งหมด = " + sum);

        if (sum >= 80) {
            System.out.println("คุณได้เกรด A");
        } else if (sum >= 70) {
            System.out.println("คุณได้เกรด B");
        } else if (sum >= 60) {
            System.out.println("คุณได้เกรด C");
        } else if (sum >= 50) {
            System.out.println("คุณได้เกรด D");
        } else {
            System.out.println("คุณได้เกรด F");
        }

        sc.close();

    }
}