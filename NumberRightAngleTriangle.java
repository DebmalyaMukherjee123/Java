//The pattern is given below : -
// 2 
// 8 7
// 13 12 10
// 17 16 14 11
// 20 19 17 14 10



import java.util.Scanner;

class NumberRightAngleTriangle
{
	public static void main(String[] args)
	{
		int a=2,b,c=6;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number of rows : ");
		int n = sc.nextInt();

		for(int i=0;i<n;i++)
		{
			b = a;
			for(int j=0;j<=i;j++)
			{
				System.out.print(b+"\t");
				b-=(j+1);
			}
			a+=c;
			c--;
			System.out.print("\n");
		}

	}
}