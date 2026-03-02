class ArrayTest
{
	public static void main(String[] abc){
		int arr[] =  {2,3,8,4,5,6,8,7};
		int n = 8;
		int i, index=0;
		boolean flag = false;
		for(i=0;i<arr.length;i++)
		{
			if(arr[i]==n)
			{
				flag = true;
				index = i;
				break;
			}
		}
		if(flag)
		{
			System.out.println("Found at index " + index);
		}
		else
		{
			System.out.println("Not Found");
		}
	}
}