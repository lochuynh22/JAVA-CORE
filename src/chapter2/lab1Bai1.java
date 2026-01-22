package chapter2;

import java.util.Scanner;

public class lab1Bai1 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Nhap ten sinh vien");
		String name = scanner.nextLine();
		System.out.print("Nhap tuoi sinh vien ");
		int age = scanner.nextInt();
		System.out.println("Sinh vien ten\t" + name + "\tva\t" + age + "\ttuoi");
	}
}
