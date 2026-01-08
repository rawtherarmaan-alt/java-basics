

//else if
public class Test4 {
     public static void getGrade(int marks) {
    	 if(marks>=80)System.out.println("Distinction");
    	 else if(marks>=60 && marks<80)System.out.println("1st division");
    	 else System.out.println("third division");
     }
	public static void main(String[] args) {
        Test4.getGrade(56);
	}

}
