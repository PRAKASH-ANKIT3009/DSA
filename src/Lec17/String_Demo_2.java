package Lec17;

public class String_Demo_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1 = "hey"; // in string pool
		String s2 = "Bye"; // in string pool
		s1 = s1 + s2; // in heap
		String str1 = new String("hello"); // in heap
		String str2 = new String("bye"); // in heap
		str1 = str1 + str2; // in heap
		s2 = s2 + "okey"; // in heap
		String s = "hey" + "bye"; // in string pool
		
		// concatenation fun, + sign, user input , new keyword all are written in heap 
		// except two above cases
		
		// String imutable means same location pe content change nhi hota hai, kisi 
		// dusre location pe copy banta hai uske baad remaining content add kiya jata 
		// hai
		
	}

}
