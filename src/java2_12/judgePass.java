package java2_12;
import java.util.Scanner;

public class judgePass {

	public static void main(String[] args) {
		String CorrectPass = "vamos";
		Scanner sc = new Scanner(System.in);
		Warning warning = new Warning();
		
		
		while(true){
			warning.showPassCaution();
				System.out.println("パスワードを入力してください");	
			String input = sc.nextLine();
			if(input.equals(CorrectPass)) {
				System.out.println("ログインに成功しました");
				break;
			}else {
				warning.showFailPass();
			}
		}
		sc.close();
	}
}
