package JavaSumOfArrayElements; // project made in eclipse

public class SumOfArrayElements {// public class 'SumOfArrayElements'

	public static void main(String[] args) {// reads runs and executes
		
	// array set '10,20,30,40,50' , sum is set to 0
	// for loop int i = 0 and it goes up to the number before the last in the array
	// sum += num[i], sum = 0 + 10 in the array, sum = 10, 10+20=30, sum = 30 and so on,
	// sum will then equal to 150
	// num[i] is how many times the variable 'num' will keep looking for numbers in the array
		int[] num = {10, 20, 30, 40, 50};
		int sum = 0;
		
		for(int i = 0; i<num.length; i=i+1) {
			sum += num[i]; // num[i], is int i is less than the amount of numbers in the array 
		}
		System.out.println(sum); // display the amount added in the array
	}

}

//Result: 
//150