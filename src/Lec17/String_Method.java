package Lec17;

public class String_Method {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "hello";
		String str1 = new String("hello");
		String str2 = "hello";
		String str3 = new String("hello");
//		int a = 9;
//		int b = 9;
//		System.out.println(a == b);
		System.out.println(str == str1);
		System.out.println(str1 == str3);
		System.out.println(str == str2); // yaha pe same Address hai
		
		// Non - primitive  datatype mein address compare hota hai but primitive 
		// datatype mein value compare hota hai == se
		
		System.out.println(str.equals(str2)); // both content same hai
		String s = "hellobyeokayhey";
		System.out.println(s.substring(1, 3)); // third index included nhi hoga
		System.out.println(s.substring(5)); // 5 treated as beginning index
		System.out.println(s.substring(2,2));
	}

}
