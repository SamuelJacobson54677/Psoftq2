public class StringTest {

	public static void main(String[] args) {
		String a = new String("dog");
		String b = new String("dog");
		
		String c = b;

		System.out.println(a);
		
		// what does this output?
		System.out.println(a == b);
		System.out.println(c == b);
		
		System.out.print(a.equals(b));
	}
}
