
public class Problem2 {

	public static int count(double[] A, double x)
	{
		// Given sorted array A, and a value x, return the number of times x occurs in A
		// Complete the method count() here
		// O(log n) expected
		// O(n) or slower will be graded out of 5 points
		// Feel free to change the return type, parameters, etc.
		
		int firstindex = findfirstoccurence(A,x);
		int lastindex = findlastoccurence(A,x);
		return( lastindex - firstindex + 1);
		
		
		
	}
	
	public static int findfirstoccurence (double [] A, double x )
	{
	    int start= 0, end = A.length-1, result = -1;
	  
	   while(start<=end)  
	    {
	         int middle = (start + end) / 2;
	         if (A[middle] == x)  
	         { 
	        	 result = middle; 
	        	 end = middle-1;
	         }
	         else if (A[middle] > x )
	         	end = middle-1;
	         else
	              start = middle+1;
	         
	    }
	    return result;
	}
	
	public static int findlastoccurence (double [] A, double x )
	{
	    int start= 0, end = A.length-1, result = -1;
	  
	   while(start<=end)  
	    {
	         int middle = (start + end) / 2;
	         if (A[middle] == x)  
	         { 
	        	 result = middle; 
	        	 start = middle+1;
	         }
	         else if (A[middle] > x )
	         	end = middle-1;
	         else
	              start = middle+1;
	         
	    }
	    return result;
	}
	
	

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// test your count() method here
		
		double[] testarray = {1.3, 2.1, 2.1, 2.1, 2.1, 6.7, 7.5, 7.5, 8.6, 9.0};
		double t1 = 2.1;
		double t2 = 7.5;
		double t3 = 1.3;
		System.out.println(t1+" appears "+ count(testarray, t1) + " times");
		//4
		System.out.println(t2+" appears "+ count(testarray, t2) + " times");
		//2
		System.out.println(t3+" appears "+ count(testarray, t3) + " times");
		//1
		
		
	}

}
