//Logan Kahn November 2022, CMPT 435

public class Problem2 
{
	
	
	
	//The original partition function
	public static int partition(int[] A, int s, int e)
	{
		int pivot = A[s];
		int i = s + 1;
		int j = e;

		while (i<=j)
		{
			while (i < e & A[i] < pivot) 
				i = i + 1;
		
			while(j > s & A[j] >= pivot) 
				j = j - 1;
		
			if (i >= j) 
				break;
		
			swap(A, i, j);			
			
		}

			swap(A, s, j);
			return j;

	}
	
	
	
	//The original quicksort function
	public static void quicksort(int[] A, int s, int e)
	{
		if ( s < e ) 
		{
			int p = partition(A, s, e);
			
			quicksort(A, s, p-1);
			quicksort(A, p+1, e);
			
		}
	}
	
	
	public static void swap(int[] A, int i, int j)
	{
		int temp = A[i];
		A[i] = A[j];
		A[j] = temp;
		
	}
	
	
	
	
	
	public static int[] partition_2pivots(int[] A, int s, int e)
	{
	 if (A[s] > A[e])
        swap(A, s, e);
         

    int j = s + 1;
    int g = e - 1, k = s + 1,
        p = A[s], q = A[e];
         
    while (k <= g)
    {
         
        if (A[k] < p)
        {
            swap(A, k, j);
            j++;
        }
         
        else if (A[k] >= q)
        {
            while (A[g] > q && k < g)
                g--;
                 
            swap(A, k, g);
            g--;
             
            if (A[k] < p)
            {
                swap(A, k, j);
                j++;
            }
        }
        k++;
    }
    j--;
    g++;
         swap(A, s, j);
    swap(A, e, g);
 
    return new int[] { j, g };
}
		
		
	public static void quicksort_2pivots(int[] A, int s, int e)
	{

		if (s < e)
    {
         
        int[] piv;
        piv = partition_2pivots(A, s, e);
         
        quicksort_2pivots(A, s, piv[0] - 1);
        quicksort_2pivots(A, piv[0] + 1, piv[1] - 1);
        quicksort_2pivots(A, piv[1] + 1, e);
    }
}
		
	
	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub

		// Test 
		
		int[] testAay1 = {2, 4, 1, 6, 3, 7, 8};
		
		int[] testAay2 = {6, 3, 4, 5, 1};
		
		quicksort_2pivots(testAay1, 0, testAay1.length-1);
		quicksort_2pivots(testAay2, 0, testAay2.length-1);
		
		//Output sorted Aays
		for(int i = 0; i < testAay1.length; i++)
		{
			System.out.print(testAay1[i] + " ");
		}
		
		System.out.println();
		
		for(int i = 0; i < testAay2.length; i++)
		{
			System.out.print(testAay2[i] + " ");
		}
		
	}//main
}//Problem2
