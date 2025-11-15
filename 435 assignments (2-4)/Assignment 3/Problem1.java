import java.io.*;
 
class Problem1
{
     
    
    public static int localminimum(int[] A)
    {

	int start = 0;
	int end = A.length-1;
		if(A.length <3)
			return -1;
		else		
			return localminimum(A, start, end);
        
    }
	
	public static int localminimum(int[] A, int start, int end)
    {
		// A length-n array A[] is called good 
		// if A[0] >= A[1] and A[n-2] <= A[n-1].
		// The input array A[] is a good array (indicated by the problem)
		// Any good array has a local minimum. 
		
		int mid = (start + end)/2;
		
		if(end == start || end == start+1)
			return -1;

		if(A[mid]<=A[mid+1] && A[mid]<=A[mid-1])
			return mid;
		else if (A[mid] >= A[mid-1])
			return localminimum(A, start, mid);
		else
			return localminimum(A, mid, end);
    
    }
	
     
     
    public static void main (String[] args)
    {
       int A[] = {3, 1, 7, 7, 7, 2, 11};
        int index = localminimum(A);
        int testarray2[] = {23, 8, 15, 17, 3};

        int testarray3[] = {3, 2, 3};
        System.out.println("The local minimum: " + A[index]);
        index = localminimum(testarray2);
        
        System.out.println("The local minimum: " + testarray2[index]);
        
        index = localminimum(testarray3);
        
        System.out.println("The local minimum: " + testarray3[index]);
	}
    
}
 