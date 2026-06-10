import java.util.*;
public class day7{
    public static void main(String[] args){
        //  Question 1 -> (Second largest Element in array)

        int[] arr={30,60,40,60,20,5};

        int n=arr.length;

        // Approach 1
        Arrays.sort(arr);
        
        int largest=arr[n-1];
        int secondLargest=-1;
        
        for(int i=n-2; i>=0; i--){
            if(arr[i]!=largest){
                secondLargest=arr[i];
                break;
            }
        }
        
        System.err.println("Second Largest Element not found " + secondLargest);


        // Approach 2
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
            } else if (arr[i] > secondLargest && arr[i] < largest) {
                secondLargest = arr[i];
            }
        }
        if (secondLargest == Integer.MIN_VALUE) {
            System.err.println("Second Largest Element not found "+ -1);
        }
        System.err.println("Second Largest Element not found " + secondLargest);
        
       
        // Question 2 -> (Second largest Element in array) -> leetcode(1752)

        int n = nums.length;

        int cnt = 0;

        for (int i = 0; i < n - 1; i++) {
            if (nums[i] > nums[i + 1]) {
                cnt++;
            }
            if (cnt > 1) {
                return false;
            }
        }

        if (cnt != 0 && nums[n - 1] > nums[0]) {
            return false;
        }
        return true;

    }
}