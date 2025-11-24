
public class CoreJavaBrushUp {
	
	public static void main(String args[]) {
		
		int myNum=5;
		System.out.println(myNum);
		
		String Web="Lavanya Academy";
		char c='F';
		float f=5484.23f;
		long l=5674894;
		boolean b=true;
		
			System.out.println("Character is " + c + "& long value is "+ l + "& boolean b is "+ b);	
			System.out.println("Float is "+f);
			System.out.println("we is"+Web);
			
			
		//Arrays
			
			int[] arr = new int[5];
			arr[0]=1;
			arr[1]=2;
			arr[2]=3;
			arr[3]=4;
			arr[4]=5;
			
			int[] arr2= {1,2,4,5,6};
			
			System.out.println(arr2[1]);
			
			//for loop
			
			for(int i=0; i<arr.length;i++) {
				
				System.out.println(i+" Index value is " + arr[i]);
				
				}
			for(int i=0;i<arr2.length;i++) {
				
				System.out.println(arr2[i]);
			}
			
			
			String[] name= {"Lavanya", "Esambadu", "Automation" , "Test"};
			
			for(int i=0; i<name.length;i++) {
				
				System.out.println(name[i]);
			}
			
			//enhanced loop
			for(String s:name) {
				System.out.println("enhance for loop "+s);
			}
				
	}

}
