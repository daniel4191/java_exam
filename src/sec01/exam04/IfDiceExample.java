package sec01.exam04;

public class IfDiceExample {
	public static void main(String[] args) {
		
		while (true){
			int num1 = (int)(Math.random() * 10)+1;
			int num2 = (int)(Math.random() *10)+1;
			int num3 = (4* num1) + (5* num2);
			
			if (num3 == 60){
				System.out.printf("%d와 %d의 합인 %d은 60입니다. 축하합니다", num1, num2, num3);
				break;
			} else {
				System.out.printf("%d와 %d의 합인 %d는 60이 아닙니다. 다시 시도해주세요.\n", num1, num2, num3);
			}			
		}
		
	}
}
