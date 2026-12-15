package Arrays;

public class MinPrimeElements {
	 public static boolean isPrime(int num){
            if (num <= 1){
	        return false;
	        }
            for (int i = 2; i < num; i++){
            if (num % i == 0) {
	        return false;
	            }
	        }
            return true;
	    }

	 public static int findMinimumPrime(int[] arr) {
		 	int minPrime = Integer.MAX_VALUE;
		 	for (int i = 0; i < arr.length; i++) {
		 		int num = arr[i];
		 		if (isPrime(num) && num < minPrime) {
		 			minPrime = num;
        }
    }

    return minPrime;
}
}