import java.util.Scanner;
class Array2D
{
	public static void main(String[] args)
	{
		int arr[][] = new int[3][3];
		Scanner scan = new Scanner(System.in);
		int i,j;
		for(i=0;i<3;i++)
		{
			for(j=0;j<3;j++)
			{
				System.out.print("Enter new Element : ");
				arr[i][j] = scan.nextInt();
			}
		}
		for(i=0;i<3;i++)
		{
			for(j=0;j<3;j++)
			{
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
	}
}
//Merge two 1d arrays

//2d based question
//Sum of all Elements
//Sum of First row
//Sum of First Column
//Sum of First Left diagonal
//Sum of First Right diagonal
//Transpose Matrix
//Multiplication of Matrix