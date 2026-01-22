package chapter2;

import java.util.Scanner;

public class lab1Bai3 {
	public static void main(String[] args) {
		System.out.println("Nhap vao canh cua lap phuong:");
		Scanner scanner = new Scanner(System.in);
		int edge = Integer.parseInt(scanner.nextLine());
		// gan int trc Math vi Math tra ve double
		int actual = (int) Math.pow(edge, 3);
		System.out.printf("The tich:%d", actual);
	}
}
