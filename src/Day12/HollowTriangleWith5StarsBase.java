package Day12;

public class HollowTriangleWith5StarsBase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		int n = 5; for(int i = 1; i<=5; i++) {
			for(int k = 1; k<= n-i; k++) {
			System.out.print(" ");	
			}
			
			for(int j = 1; j <= i; j++ ) {
				if(i ==j || j==1 || i==n)
					System.out.print("* ");
				else
					System.out.print("  ");
			
		}
System.out.println();
	}

	}}
