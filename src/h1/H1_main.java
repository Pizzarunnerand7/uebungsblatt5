package h1;

public class H1_main {

	public static void main(String[] args) {
		int[] myArray = {1,2,3,4,5,6};
		int length = myArray.length;
		int [] y;
		y = new int[myArray.length];
		for(int i=0; i < length;i++) {
			y[length-i-1]=myArray[i];
		}
		myArray=y;
		for(int j=0; j < length ; j++) {
			System.out.println(myArray[j]);
		}

	}

}
