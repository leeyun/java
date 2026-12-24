package Scanner;

import java.util.Scanner;

public class ScannerNextInt {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Enter a number");
		int num1 = scanner.nextInt();
		System.out.println(num1);
		
		// "\n" 을 없애줘야 함
		scanner.nextLine();
		
		System.out.print("Enter a single line of string: ");
		String lineString = scanner.nextLine();
		System.out.println(lineString);
		
		scanner.close();
		System.out.println("Exit Program");

	}

}
/**
 * [Scanner의 next 계열 메서드가 입력을 받는 시점]
 *
 * 버퍼에 있는 내용만으로 값을 완성할 수 없을 때 System.in에서 더 읽는다.
 * 버퍼에 남은 것이 공백이나 엔터뿐이면 nextInt()는 새 입력을 기다린다.
 *
 * 1. next(), nextInt(), nextDouble() 등
 *    - 동작: 앞의 공백과 엔터를 건너뛰고, 다음 공백 전까지 읽는다.
 *    - 버퍼에 \n만 남아 있을 때: 건너뛰고 새 입력을 기다린다.
 *
 * 2. nextLine()
 *    - 동작: 엔터가 나올 때까지 읽고, 엔터는 버퍼에서 제거한다.
 *    - 버퍼에 \n만 남아 있을 때: 기다리지 않고 빈 문자열 ""을 반환한다.
 */