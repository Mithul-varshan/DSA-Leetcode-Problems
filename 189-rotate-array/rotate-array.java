class Solution {
    public void rotate(int[] nums, int k) {
        int n=nums.length;
        int[] arr = new int[n];
        int index=0;
        k=k%n;
        for(int i=n-k;i<n;i++){
            arr[index++] = nums[i];
        }
        for(int i=0;i<n-k;i++){
            arr[index++] = nums[i];
        }
        for(int i=0;i<n;i++){
            nums[i] = arr[i];
        }
    }
}

// int[] nums = {1, 2, 3, 4, 5};
// int k = 7;


// We need to rotate the array to the right by 7 positions.

// But notice:

// The array has only 5 elements.

// Rotating it 5 times brings it back to its original position.
// Observe the rotations
// k = 0
// 1 2 3 4 5


// k = 1
// 5 1 2 3 4


// k = 2
// 4 5 1 2 3


// k = 3
// 3 4 5 1 2


// k = 4
// 2 3 4 5 1


// k = 5
// 1 2 3 4 5



// So rotating 7 times is equivalent to rotating just 2 times.

// Why?
// \[
// 7 \% 5 = 2
// \]