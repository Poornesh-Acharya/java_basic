import java.util.Scanner;
public class Main {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int i,min,n;
		int a[]= new int[100];
		System.out.println("enter the number ");
		n=sc.nextInt();
		System.out.println("enter the element in array ");
		for(i=0;i<n;i++)
		a[i]=sc.nextInt();
		min=a[0];
		
		for(i=1;i<n;i++)
		{
			if(min>a[i])
			{
				min=a[i];
			}
		}
	System.out.println("---------------");
	System.out.println("Min"+min);	
	System.out.println("---------------");
		
	}
}