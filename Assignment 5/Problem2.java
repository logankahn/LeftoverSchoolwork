//Logan Kahn November 2022, CMPT 435

public class Problem2
{
	

public static Max2ndMax dcfindmax2ndmax(int[] A, int i, int j)
	{
		// Complete this method to find max and 2nd max in an array A
		// At most 3/2n-2 comparisons
		// Algorithms that make more comparisons will be scored out of 10 points
		// Complete the code from here
		// Feel free to change method type, parameters
		
		// The class Max2ndMax is defined in a seperate Java class in Assignment 5 folder
		
		Max2ndMax minmax = new Max2ndMax();
        Max2ndMax mml = new Max2ndMax();
        Max2ndMax mmr = new Max2ndMax();
        int mid;

        if (i == j) {
            min.max = A[i];
            min.max2nd = A[i];
            return min;
        }

        if (j == i + 1) {
            if (A[i] > A[j]) {
                min.max = A[i];
                min.max2nd = A[j];
            } else {
                min.max = A[j];
                min.max2nd = A[i];
            }
            return min;
        }

        mid = (i + j) / 2;
        left = dcfindmax2ndmax(A, i, mid);
        right = dcfindmax2ndmax(A, mid + 1, j);
        min.max2nd = Math.max(left.max2nd, right.max2nd);
        min.max = Math.max(left.max, right.max);

        return min;
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method
		int[] givenarray = {100,2,3,4,5,6,7,67,2,32};	
		
		// Test your method
		Max2ndMax pair = new Max2ndMax();
		// Java does pass-by-value not by-reference
		// Therefore we create a class of Max2ndMax for max and 2ndmax pair
		pair = dcfindmax2ndmax(givenarray, 0, givenarray.length-1);
		int max2nd = pair.max2nd;
		int max = pair.max;
		System.out.println("The max and 2ndmax of the given array are "+ max + " and "+max2nd+".");
		// Your method should return 100 and 67
		
		
		
	}
}