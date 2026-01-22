package Chapter3;

import java.util.Scanner;

public class bt3 {
	public static void main(String[] args) {
		String passreal = "loclocloc23A";
		Scanner scanner = new Scanner(System.in);
		String pass;
		do {
			System.out.println("Hay nhap mat khau:\n");
			pass = scanner.nextLine();
			System.out.println(!passreal.equals(pass));

			if (!passreal.equals(pass)) {
				System.out.println("Mat khau khong chinh xac!\n");
			}
		} while (!passreal.equals(pass));
		System.out.println("Dang nhap thanh cong");
		System.out.println(!passreal.equals(pass));
		// neu System.out.println(!passreal.equals(pass)); == true vong lap dung chay
		// tiep neu false ngung thoat vong lap

	}
}
