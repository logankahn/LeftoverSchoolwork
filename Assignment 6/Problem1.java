//Logan Kahn November 2022, CMPT 435

public class Problem1 {
	
	public static void intersection(int[] s1, int[] s2)
	{
		// complete the intersection() method to output
		// elements that occur in both s1 and s2
		// feel free to change method type and parameters
		// Full credit will awarded to algorithms O(n) and in-place
		
		String s="";
		


		for (int i = 0; i < s1.length; i++)
		{
			for (int j = 0; j < s2.length; j++)
			{
			char c=(char)(s1[i]);
			if(s1[i] == (s2[j])&&s.indexOf(c)==-1)
			{
			System.out.println("Common element is : "+(s1[i]));
			s+=c;
		}
		}
		}
	}
	
	public static void union(int[] s1, int[] s2)
	{
		// complete the union() method to output
		// the union s1 and s2
		// feel free to change method type and parameters
		// Full credit will awarded to algorithms O(n) and in-place
	int s3[]=new int[s1.length+s2.length];

	for(int i=0;i<s1.length;i++){
	s3[i]=s1[i];
	}
		for(int i=0;i<s2.length;i++){
			s3[s1.length+i]=s2[i];
		}
		for(int i=0;i<s3.length;i++)
		{
			for(int j=i+1;j<s3.length;j++)
			{
				if(s3[i]==s3[j])
					s3[j]=99999999; //line 12
			}
		}
			for(int i=0;i<s3.length;i++)
			{
				if(s3[i]!=99999999)
				System.out.print(s3[i]+" ");
			}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Test your intersection() method here
		int[] testarray1 = {0, 0, 0, 1, 2, 3, 97, 98};
		int[] testarray2 = {0, 1, 2, 3, 4, 4, 10, 98, 100, 100};

		
		System.out.println("intersection of testarray1 and testarray2: ");
		intersection(testarray1,testarray2);
		//should output 0, 1, 2, 3, 98
		System.out.println("union of testarray1 and testarray2: ");
		union(testarray1,testarray2);
		//should output 0, 1, 2, 3, 4, 10, 97, 98, 100
	}

}

