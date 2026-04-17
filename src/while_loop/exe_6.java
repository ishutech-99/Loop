package while_loop;

public class exe_6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		Count Digits in a Number
//		Count how many digits are in a number (e.g., 12345 → 5 digits).
		
		int num = 12345;
		int count = 0;
		
		while(num != 0) {
			num =  num / 10;
			count++;
		}
		
		System.out.println(count);
		
	}

}
