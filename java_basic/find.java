import java.util.Scanner;
public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int i, min, n;
		int a[] = new int[100];
		System.out.println("enter the number ");
		n = sc.nextInt();
		System.out.println("enter the element in array ");
		for(i=0;i<n;i++)
		a[i]=sc.nextInt();
		System.out.println("Enter the search element");
		int find = sc.nextInt();
		for (i = 0; i < n; i++) {
			if (a[i] == find) {
				System.out.println("Search element is \t "+find+"\tposition is \t" + (i + 1));
				break;
			}
		}

	}
}