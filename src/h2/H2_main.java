package h2;

public class H2_main {

	public static void main(String[] args) {
		int [] a = {0,0,0,0,0,0,0,0,0};
		int n = 3845123;
		int digits = 0;
		for (int i = 1; i<10; i++) {
			if(n<Math.pow(10, i)) {
				digits = i;
				break;
			}
		}
		for(int j=1; j<=digits; j++) {
			a[9-j]=((n% (int) Math.pow(10, j))-(n% (int) Math.pow(10, j-1)))/ (int)Math.pow(10, j-1);
		}
		for(int k = 0; k<9; k++) {
			System.out.println(a[k]);
		}

	}

}
