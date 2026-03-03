package Kha02;
import java.util.Scanner;

public class ToanTuSoHoc {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);

        //Nhập sô nguyên thứ nhất
        System.out.print("Nhập số thứ nhất (firstNumber): ");
        int firstNumber = sc.nextInt();

        //Nhập số nguyên thứ hai
        System.out.print("Nhập số thứ haoi (secondNumber): ");
        int secondNumber = sc.nextInt();

        //Tính tổng
        int tong = firstNumber + secondNumber;

        //Tính hiệu
        int hieu = firstNumber - secondNumber;

        //Tính tích
        int tich = firstNumber * secondNumber;

        //Tính thương
        int thuong = firstNumber / secondNumber;

        //Tính phần dư
        int phanDu = firstNumber % secondNumber;

        //In ra kết quả
        System.out.println("\n--- Kết quả ---");
        System.out.println("firstNumber = " + firstNumber);
        System.out.println("secondNumber = " + secondNumber);
        System.out.println("Tổng = " + tong);
        System.out.println("Hiệu = " + hieu);
        System.out.println("Tích = " + tich);
        System.out.println("Thương = " + thuong);
        System.out.println("Phần dư = " + phanDu);

        sc.close();
    }
}
