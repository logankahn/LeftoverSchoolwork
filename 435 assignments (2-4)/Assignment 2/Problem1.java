import java.util.Arrays;

public class Problem1 {

	
	
public static int[] removeduplicates(int[] A)
	{	
		// Complete this method
		// Return a new array with all duplicates in A[] removed 	
	Arrays.sort(A);
	int pre = A[0];
	int count = 1;
		 
		 for (int i = 1; i < A.length; i++)
		 {
			 
			 if (A[i] != pre) 
			 {	 
				 pre = A[i];
				 count ++;
			 }
								 
			 
		 }
		 
		 // find the number of distinct elements in A[]
		 
		 int [] result = new int[count];
		 
		 System.out.println("The number of distinct elements " + count);
		 
		 // create a new array
		 
		 result[0] = A[0];
		 count = 1;
		 pre = A[0];
		 
		 for (int i = 1; i < A.length; i++)
		 {
			 
			 if (A[i] != pre) 
			 {	 
				 System.out.println("a new distinct element " + A[i]);
				 pre = A[i];
				 result[count] = A[i];
				 count ++;
			 }
			 
		 }
		 
		return result;
		
	}
	
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Test removeduplicates()
		
		int[] testarray1 = {-5, 2, 3, 1, 2, 2, 1};
		
		System.out.println("The array after removing duplicates "+ Arrays.toString(removeduplicates(testarray1)));
		// expected output: {2, 1, 3, -5}	




		
	}

}
