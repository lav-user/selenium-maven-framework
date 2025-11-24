
public class MethodsDemo {

	
	public static void main(String[] args) {
		MethodsDemo d=new MethodsDemo();
		String name= d.getData();
		System.out.println(name);
		
		
		MethodsDemo2 d2=new MethodsDemo2();
		System.out.println(d2.userData());
	
		System.out.println(sgetData());
		
	}
	
	public String getData() {
		
		System.out.println("hello World");
		return "Lavanya";
	}
	
	public static String sgetData() {
		return "Iam Static method";
		
	}
	
}
