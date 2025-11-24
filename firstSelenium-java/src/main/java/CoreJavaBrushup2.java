import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CoreJavaBrushup2 {
	
	public static void main(String args[]) {
		
		
		  int[] arr2 = {1,2,4,5,6,7,8,9,10,122};
		  
		  //2,4,6,8,10,122
		  
		  
		  for(int i=0;i<arr2.length;i++) {
		  
		  if(arr2[i]%2==0) { System.out.println(arr2[i]+" is multiply of 2"); 
		  
		  //to exit
		  }
		//  the for loop once you get your desired output break; }
		  
		  else {
		  
		  System.out.println(arr2[i]+" is not a multiply of 2"); }
		  
		  
		  }
		 
		 int[] numbers={1,2,3,4,5};
		   System.out.println("The First index is "+ numbers[0]);
		   System.out.println("The Last index is :: "+numbers[numbers.length-1]);
		    
		    for(int i=0; i<numbers.length;i++){
		        		      
		        
		        System.out.println(numbers[i]);
		
		    }
		    
		    for ( int j=numbers.length-1; j>=0;j--) {
		    	
		    	System.out.println("The Reverse order is ::"+numbers[j]);
		    }
		    
		    
		    //ArrayList
		    
		    ArrayList<String> a=new ArrayList();
		    a.add("Lavanya");
		    a.add("Esambadu");
		    a.add("Automation");
		    a.add("Selenium");
		    a.add("Java");
		    
		    System.out.println("Get the value of arraylist::"+a.get(0));
		    
		    
		    for(int i=0; i<a.size();i++) {
		    	
		    	System.out.println("For loop Get the value from arraylist::"+a.get(i));
		    }
		    
		    System.out.println("***********************");
		    
		    for(String s: a) {
		    	
		    	System.out.println("For Each loop::"+s);
		    	
		    }
		    
		    //print it in reverse order
			System.out.println("The reverse order");
		    
		    for (int j=a.size()-1;j>=0;j--) {
		    			    
		    	System.out.println(a.get(j));
		    	
		    }
		    
		   System.out.println(a.contains("Selenium"));
		   
		   
		  
		    //Convert array to arralist
		   
		   String sarr[]= {"Jo", "Lavanya","super"};
		   
		   List<String> sarrList = Arrays.asList(sarr);
		   
		   System.out.println(sarrList.contains("Lavanya"));
		   
		   // only one object is created if the values are same though you save in two different reference variables
		   
		   String s1 = "Lavanya";
		   String s2="Lavanya";
		   
		   //it will create different objects 
		   
		   String s3= new String("Super");
		   String s4= new String ("Super");
		   
		   System.out.println(s1 +"is equal to" + s2);
		   System.out.println(s1==s2);

		   System.out.println(s3==s4);
		   System.out.println(s3+ "is not equal to " + s4);
		   
		   
		   String s="Lavanya Esambadu Automation";
		   
		  String[] splitedvalue= s.split("Esambadu");
		  System.out.println(splitedvalue[0]);
		  System.out.println(splitedvalue[1]);
		  System.out.println(splitedvalue[1].trim());
		  
		  for(int i=0; i<s.length();i++) {
			  
			System.out.println( s.charAt(i)); 
		  }
		  
		   for(int i=s.length()-1;i>=0;i--) {
			   System.out.println(s.charAt(i));
		   }
		    
		
	}
	
	

	}
