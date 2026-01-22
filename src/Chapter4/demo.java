package Chapter4;

import java.util.Scanner;

public class demo {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Nhap so luong gtri cho mang");
		int n = Integer.parseInt(scanner.nextLine());

		int[] a = new int[n];
		int sum = 0;
		int max = Integer.MIN_VALUE;
		for (int i = 0; i < a.length; i++) {
			System.out.println("Nhap gtri thu " + (i + 1) + " cua mang");
			int num = Integer.parseInt(scanner.nextLine());
			sum += num;
			a[i] = num;
			if (num > max)
				max = num;
		}
		System.out.println("Cac phan tu cua mang la:\n ");
		for (int i = 0; i < a.length; i++) {
			System.out.println(a[i]);
		}
		System.out.println("Gia tri lon nhat cua mang la :" + max + "\nTong cua mang la:" + sum);

	}
}
