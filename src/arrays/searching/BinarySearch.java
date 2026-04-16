package arrays.searching;

public class BinarySearch {
	
	public static void main(String[] args) {
		
		int[] arr = {11, 23, 34, 38, 51, 76, 81, 99, 100, 101, 111};
		int li = 0;
		int hi = arr.length - 1;
		int element = 121;
		boolean flag = false;
		
		while(hi >= li) {
			int mid = (hi + li) / 2;
			if (arr[mid] == element) {
				System.out.println("Element found at " + mid + "th index");
				flag = true;
				break;
			}
			if (element < arr[mid]) {
				hi = mid - 1;
			} else {
				li = mid + 1;
			}
		}
		
		if (!flag) {
			System.out.println("Element not found..");
		}
	}

}
