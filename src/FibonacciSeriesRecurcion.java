
public class FibonacciSeriesRecurcion {
	
  int a=0;
  int b=1;
  
  int c;
  
   void recursion(int i){
	  
	  if (i>=1) {
		   c=a+b;
		   System.out.println(c);
		   
		   a=b;
		   b=c;
		  
		   recursion (i-1) ;
	  }
	  
	  
  }
  
  public static void main(String[] args) {
	
	  FibonacciSeriesRecurcion fr1= new FibonacciSeriesRecurcion();
	  
	  fr1.recursion(10);
}
	
}
