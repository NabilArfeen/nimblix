
public class OddOrEven {
	
	public static void main(String[] args) {
		
		int no []= {2,4,3,9,8,6,5};
		//int c[];
		for(int i=0;i<=no.length-1;i++) {
			
			
			
			if(no[i]%2==0) {
				
				System.out.println("Even no is- "+no[i]);
			}
			else {
				
				System.out.println("");
				System.out.println("odd no---"+no[i]);
			}
			
			
		}
	}

}
