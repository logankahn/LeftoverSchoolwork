//Logan Kahn November 2022, CMPT 435


public class Problem1 {


	
public static int maxsubsum(int A[])
	{
		// Complete the method to find the maximum sum of the contiguous subsequence in A[]
		// feel free to change the return type, parameters
		// full credits will be awarded to divide and conquer
		
	int size = A.length;
        int curmax = Integer.MIN_VALUE, endmax  = 0;
 
        for (int i = 0; i < size; i++) {
            endmax = endmax + A[i];
				if (curmax < endmax)
					curmax = endmax;
				if (endmax < 0)
					endmax = 0;
			}
        return curmax;
    }
		

	
	public static void main(String[] args)
    {
        
		int A[] = {4,-20,12,5,4,-10,2,5,-5,3,2,1,1,-10,-4,5};
	
        System.out.println("The maximum sum of the contiguous subsequence is " + maxsubsum(A));
		// 21 expected
		/* Another test case
		A[]={10, -20, 3, 4, 5, -1, -1, 12, -3} 
		In the array above, the contiguous subsequence with the largest sum is
		{3, 4, 5, -1, -1, 12}, and it has a sum of
		3+4+5+-1+-1+12 = 22 
		*/
    }
}
