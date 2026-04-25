package sec01.exam04;

public class IfDiceExample {
	public static void main(String[] args) {
		
		while (true){
			int num1 = (int)(Math.random() * 5)+1;
			int num2 = (int)(Math.random() *5)+1;
			int num3 = num1 + num2;

			if (num3 == 5){
				System.out.printf("%d과 %d의 합은 %d입니다. 성공했습니다.", num1, num2, num3);
				break;
			} else {
				System.out.printf("%d과 %d의 합은 %d입니다. 실패했습니다.\n", num1, num2, num3);
			}
		}
		
	}
}
