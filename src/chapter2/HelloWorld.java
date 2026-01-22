package chapter2;

import java.util.Scanner;

public class HelloWorld {
	public static void main(String[] args) {
		String name = "Huynh la Tien Loc";
		System.out.println("TOi ten la " + name + "and age: ");

		Scanner scanner = new Scanner(System.in);
		int age = scanner.nextInt();
		System.out.println("gri tuoi la " + age);

	}

}
