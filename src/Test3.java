

//nested if-else
	/*
	 * if(
	 */
public class Test3 {
	public static void isPositiveOrNegative(int num) {
//		if(num>=0) {
//			if(num%2==0) {
//			System.out.println("Positive even number");
//		}else {
//			System.out.println("Positive odd number");
//		}
//	}else {
//		if(num%2==0) {
//			System.out.println("Negative even number");
//		}else {
//			System.out.println("Negative odd number");
//		}
//	}
//	}
	String val = (num>=0)?(num%2==0)?
			"Positive even number":"Positive odd number"
				:(num%2==0)?"Negative even number":"Negattive odd number";

	public static void main(String[] args) {
      Test3.isPositiveOrNegative(19);
      System.out.println(Test3.val);
	}

}
