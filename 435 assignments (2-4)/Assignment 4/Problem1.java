import java.io.*;
 
class Problem1
{
     
    public static boolean Equal(int[] A, int s, int e)
    {
	if (s == e)
			return true;
		else if (e== s+1 && A[s] != A[e]) 
			return false;
		else if (e== s+1 && A[s] == A[e])
			return true;
		else {
			int mid = s+e/2;
			boolean left = Equal(A, s, mid);
			boolean right = Equal(A, mid+1, e);
			
			if(left&&right)
			{
				if  (A[s] != A[e])
					return false;
				else
					return true;
				
			}
			else
				
				return false;	
		}
        
    }
 
     
    public static void main (String[] args)
    {
        // Test the function 
        int test1[] = {7, 7, 7, 2};
        System.out.println("Are all elements in array test1[] equal?  " + Equal(test1, 0, test1.length -1));
		// False expected
		int test2[] = {5, 5, 5};
        System.out.println("Are all elements in array test2[] equal?  " + Equal(test2, 0, test2.length -1));
		// True expected
    }
    
}
 