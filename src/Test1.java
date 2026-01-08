


public class Test1 { 
	public static String isEvenOrOdd(int num) {
////	
		//condition ? exp1:exp2
//		String str = (num%2==0)?"Even":"Odd";
//		System.out.println(str);
		
		if(num%2==0)return "Even";
		return "Odd";
	}

	public static void main(String[] args) {
       Test1.isEvenOrOdd(15);
	}

}
