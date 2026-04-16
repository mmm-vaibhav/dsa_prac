package arrays.searching;

public class LinearSearch {
	
	public static void main(String[] args) {
		int[] arr = {10, 43, 87, 12, 26, 38, 11, 58};
		int element = 121;
		boolean found = false;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == element) {
				System.out.println("Element found at " + i + "th index");
				found = true;
				break;
			}
		}
		if (!found) {
			System.out.println("Element not found.");
		}
	}

}
