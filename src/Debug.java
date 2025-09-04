
public class Debug {
	
	static int x =10;
	int y=20;
	
	public static void m1(String name) {
		
		System.out.println(name);
		System.out.println(x);
		Debug d = new Debug();
		d.m2();
		}
	
	public void m2() {
		System.out.println(y);
		
	}
   public static void main(String[] args) {
	   m1("Raju");
	
	
	
}
}
