class ArrayCount
{
	public static void main(String[] abc){
		int arr[] =  {2,3,8,4,6,8,5,6,7};
		int n = 8;
		int i, count=0;
		boolean flag = false;
		for(i=0;i<arr.length;i++)
		{
			if(arr[i]==n)
			{
				flag = true;
				count++;
			}
		}
		if(flag)
		{
			System.out.println("Found "+count+" time");
		}
		else
		{
			System.out.println("Not Found");
		}
	}
}