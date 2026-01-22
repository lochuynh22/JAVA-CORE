package chapter2;

import java.util.Scanner;

public class lab1Bai2 {
	public static void main(String[] args) {
		System.out.println("Nhap lan luot chieu dai rong hinh chu nhat");
		Scanner scanner = new Scanner(System.in);
		int r = Integer.parseInt(scanner.nextLine());
		int d = Integer.parseInt(scanner.nextLine());
		int perimeter = (r + d) * 2;
		int s = r * d;
		System.out.printf("chu vi hinh chu nhat:%d\n", perimeter);
		System.out.printf("Dien tich hinh chu nhat:" + s);
	}
}
