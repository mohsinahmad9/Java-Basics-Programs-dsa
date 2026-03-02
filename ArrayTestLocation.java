import java.util.Scanner;
class ArrayTestLocation
{
    public static void main(String[] abc) 
	{
        int arr[] = {2,8,3,4,8,5,6,8,4,7,8};
        int n ;
        boolean flag = false;
		int locs[] = new int[10]; 
        Scanner scan = new Scanner(System.in);
		int i,j=0;
		System.out.print("Enter a number to find : ");
		n = scan.nextInt();
        for ( i = 0; i < arr.length; i++) 
		{
            if (arr[i] == n) 
			{
                locs[j++] = i;
                flag = true;
            }
        }
        if (!flag) 
		{
            System.out.println("Not Found");
        }
		for(i=0;i<j; i++)
		{
			System.out.println(n+" found at "+ locs[i]);
		}
    }
}