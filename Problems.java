//Merging of 1 D array 
//Sum of 1st row
//Sum of 1st colmn
//Sum of 1st dia

import java.util.Scanner;
class Problems
{
	public static void main(String[] args)
	{
		int arr[][] = new int[3][3];
		int i,j,sum=0, r1=0, c1=0, d1=0, d2=0;
		Scanner scan = new Scanner(System.in);
		for(i=0;i<3;i++)
		{
			for(j=0;j<3;j++)
			{
				System.out.print("Enter new Element : ");
				arr[i][j] = scan.nextInt();
				sum = sum + arr[i][j];
				if(i==0)
				{
					r1=r1+arr[i][j];
				}
				if(j==0)
				{
					c1 = c1 + arr[i][j];
				}
				if(i==j)
				{
					d1 = d1 + arr[i][j];
				}
				if(i+j==2)
				{
						d2=d2+arr[i][j];
				}
			}
		}
		
		for(i=0;i<3;i++)
		{
			for(j=0;j<3;j++)
			{
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}
		
		
		System.out.println("Sum of All Elements : "+sum);
		System.out.println("Sum of First Row : "+r1);
		System.out.println("Sum of First Column : "+c1);
		System.out.println("Sum of Left Diagonal : "+d1);
		System.out.println("Sum of Right Diagonal: "+d2);
	}
}