package Lec17;

public class String_Demo_3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "hello";
		System.out.println(10 + s + 30 + 40); // string + anything always gives string
		System.out.println(10 + 30 + 40 + s);
		System.out.println(10 + 30 + s + 40);
		System.out.println(10 + s + (30 + 40));
	}

}
