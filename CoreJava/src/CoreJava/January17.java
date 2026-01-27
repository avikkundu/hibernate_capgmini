package CoreJava;

import java.util.Arrays;

public class January17 {
    public static void main(String[] args) {
        int[] arr = {10, 2, 33, 4, 10, 5, 2};

        // 1-5. Basics: Print, Even/Odd Index, Sum, Product
        int sum = 0; long prod = 1;
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Element: " + arr[i]); // Q1
            if (i % 2 == 0) System.out.println("Even Index: " + arr[i]); // Q2
            sum += arr[i]; // Q4
            prod *= arr[i]; // Q5
        }

        // 6. Reverse Without New Array (In-place)
        for (int i = 0; i < arr.length / 2; i++) {
            int temp = arr[i];
            arr[i] = arr[arr.length - 1 - i];
            arr[arr.length - 1 - i] = temp;
        }

        // 9-10. Largest and Second Largest
        int max = Integer.MIN_VALUE, secMax = Integer.MIN_VALUE;
        for (int x : arr) {
            if (x > max) { secMax = max; max = x; }
            else if (x > secMax && x != max) secMax = x;
        }

        // 11-14. Frequency, Duplicates, and Unique Elements
        boolean[] visited = new boolean[arr.length];
        for (int i = 0; i < arr.length; i++) {
            if (visited[i]) continue;
            int count = 1;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) { count++; visited[j] = true; }
            }
            if (count > 1) System.out.println("Duplicate: " + arr[i]); // Q12
            if (count == 1) System.out.println("Unique: " + arr[i]); // Q14
        }

        // 19-20. Rotation (Right/Left)
        // Right Rotate (Q19)
        int last = arr[arr.length - 1];
        for (int i = arr.length - 1; i > 0; i--) arr[i] = arr[i - 1];
        arr[0] = last;

        // 26. Bubble Sort
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int t = arr[j]; arr[j] = arr[j + 1]; arr[j + 1] = t;
                }
            }
        }
        
        // 30. All Pairs with Targeted Sum
        int target = 15;
        for(int i=0; i<arr.length; i++) {
            for(int j=i+1; j<arr.length; j++) {
                if(arr[i] + arr[j] == target) System.out.println(arr[i] + "+" + arr[j]);
            }
        }
        
        int[][] mat = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};

        // 6. Main and Secondary Diagonals
        int n = mat.length;
        for (int i = 0; i < n; i++) {
            System.out.println("Main: " + mat[i][i] + " Sec: " + mat[i][n - 1 - i]);
        }

        // 12. Trace of square matrix
        int trace = 0;
        for (int i = 0; i < n; i++) trace += mat[i][i];

        // 14. Rotate 90 Degrees Clockwise
        // Transpose first
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                int temp = mat[i][j]; mat[i][j] = mat[j][i]; mat[j][i] = temp;
            }
        }
        // Reverse rows
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n / 2; j++) {
                int temp = mat[i][j]; mat[i][j] = mat[i][n - 1 - j]; mat[i][n - 1 - j] = temp;
            }
        }
     // Q1-3: Print All, Even, and Odd Indices
        for (int i = 0; i < arr.length; i++) {
            System.out.println("All: " + arr[i]);
            if (i % 2 == 0) System.out.println("Even Index: " + arr[i]);
            else System.out.println("Odd Index: " + arr[i]);
        }

        // Q4-5: Sum and Product
         sum = 0;  prod = 1;
        for (int x : arr) { sum += x; prod *= x; }

    }

    // 8. Spiral Order
    public static void printSpiral(int[][] matrix) {
        int top = 0, bottom = matrix.length - 1, left = 0, right = matrix[0].length - 1;
        while (top <= bottom && left <= right) {
            for (int i = left; i <= right; i++) System.out.print(matrix[top][i] + " ");
            top++;
            for (int i = top; i <= bottom; i++) System.out.print(matrix[i][right] + " ");
            right--;
            if (top <= bottom) {
                for (int i = right; i >= left; i--) System.out.print(matrix[bottom][i] + " ");
                bottom--;
            }
            if (left <= right) {
                for (int i = bottom; i >= top; i--) System.out.print(matrix[i][left] + " ");
                left++;
            }
        }
    }

    // 15. Prime check
    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) if (n % i == 0) return false;
        return true;
    }
}
class MatrixMaster {
    // Q8: Spiral Order
    public static void printSpiral(int[][] matrix) {
        int top = 0, bottom = matrix.length - 1, left = 0, right = matrix[0].length - 1;
        while (top <= bottom && left <= right) {
            for (int i = left; i <= right; i++) System.out.print(matrix[top][i] + " ");
            top++;
            for (int i = top; i <= bottom; i++) System.out.print(matrix[i][right] + " ");
            right--;
            if (top <= bottom) {
                for (int i = right; i >= left; i--) System.out.print(matrix[bottom][i] + " ");
                bottom--;
            }
            if (left <= right) {
                for (int i = bottom; i >= top; i--) System.out.print(matrix[i][left] + " ");
                left++;
            }
        }
    }

    // Q14: Rotate 90 Degrees Clockwise
    public static void rotate90(int[][] matrix) {
        // Step 1: Transpose
        for (int i = 0; i < matrix.length; i++) {
            for (int j = i; j < matrix[0].length; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        // Step 2: Reverse each row
        for (int i = 0; i < matrix.length; i++) {
            int l = 0, r = matrix[i].length - 1;
            while (l < r) {
                int temp = matrix[i][l];
                matrix[i][l] = matrix[i][r];
                matrix[i][r] = temp;
                l++; r--;
            }
        }
    }
}
class MatrixPro {
    public static void main(String[] args) {
        int[][] mat = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        
        System.out.println("Spiral Order:");
        printSpiral(mat);
        
        System.out.println("\nSaddle Point:");
        findSaddlePoint(mat);
    }

    static void printSpiral(int[][] matrix) {
        int rTop = 0, rBot = matrix.length - 1;
        int cLef = 0, cRig = matrix[0].length - 1;
        while (rTop <= rBot && cLef <= cRig) {
            for (int i = cLef; i <= cRig; i++) System.out.print(matrix[rTop][i] + " ");
            rTop++;
            for (int i = rTop; i <= rBot; i++) System.out.print(matrix[i][cRig] + " ");
            cRig--;
            if (rTop <= rBot) {
                for (int i = cRig; i >= cLef; i--) System.out.print(matrix[rBot][i] + " ");
                rBot--;
            }
            if (cLef <= cRig) {
                for (int i = rBot; i >= rTop; i--) System.out.print(matrix[i][cLef] + " ");
                cLef++;
            }
        }
    }

    static void findSaddlePoint(int[][] mat) {
        for (int i = 0; i < mat.length; i++) {
            int minRow = mat[i][0], colIdx = 0;
            for (int j = 1; j < mat[i].length; j++) {
                if (mat[i][j] < minRow) { minRow = mat[i][j]; colIdx = j; }
            }
            boolean isSaddle = true;
            for (int k = 0; k < mat.length; k++) {
                if (mat[k][colIdx] > minRow) { isSaddle = false; break; }
            }
            if (isSaddle) System.out.println("Saddle Point found: " + minRow);
        }
    }
}

 class OneDArrayPro {
    public static void main(String[] args) {
        int[] arr = {2, 3, 5, 8, 13, 2, 5};
        
        // Q15 & Q16: Prime and Fibonacci Check
        System.out.println("Primes in array:");
        for(int n : arr) if(isPrime(n)) System.out.print(n + " ");

        // Q17: Insert element 99 at index 2
        int[] inserted = insertAt(arr, 2, 99);
        System.out.println("\nAfter Insertion: " + Arrays.toString(inserted));

        // Q19: Right Rotate
        rightRotate(arr);
        System.out.println("Right Rotated: " + Arrays.toString(arr));
        
        // Q29: Zig-Zag Merge
        int[] a = {1, 3, 5}, b = {2, 4, 6};
        System.out.println("Zig-Zag Merge: " + Arrays.toString(zigZag(a, b)));
    }

    static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) if (n % i == 0) return false;
        return true;
    }

    static int[] insertAt(int[] arr, int idx, int val) {
        int[] res = new int[arr.length + 1];
        for (int i = 0, j = 0; i < res.length; i++) {
            if (i == idx) res[i] = val;
            else res[i] = arr[j++];
        }
        return res;
    }

    static void rightRotate(int[] arr) {
        int last = arr[arr.length - 1];
        for (int i = arr.length - 1; i > 0; i--) arr[i] = arr[i - 1];
        arr[0] = last;
    }

    static int[] zigZag(int[] a, int[] b) {
        int[] res = new int[a.length + b.length];
        int i = 0, j = 0, k = 0;
        while (i < a.length || j < b.length) {
            if (i < a.length) res[k++] = a[i++];
            if (j < b.length) res[k++] = b[j++];
        }
        return res;
    }
}
 class ArrayMaster {
	    public static void main(String[] args) {
	        int[] arr = {10, 20, 20, 30, 40, 50, 10};

	        // Q11 & 12: Frequency and Duplicates
	        printFrequency(arr);

	        // Q19: Right Rotate Array
	        rightRotate(arr);

	        // Q26: Bubble Sort
	        bubbleSort(arr);
	    }

	    // Q11, 12, 14 Logic
	    static void printFrequency(int[] arr) {
	        boolean[] visited = new boolean[arr.length];
	        for (int i = 0; i < arr.length; i++) {
	            if (visited[i]) continue;
	            int count = 1;
	            for (int j = i + 1; j < arr.length; j++) {
	                if (arr[i] == arr[j]) {
	                    count++;
	                    visited[j] = true;
	                }
	            }
	            System.out.println(arr[i] + " appears " + count + " times");
	        }
	    }

	    // Q19: Right Rotation
	    static void rightRotate(int[] arr) {
	        int last = arr[arr.length - 1];
	        for (int i = arr.length - 1; i > 0; i--) {
	            arr[i] = arr[i - 1];
	        }
	        arr[0] = last;
	    }

	    // Q26: Bubble Sort
	    static void bubbleSort(int[] arr) {
	        for (int i = 0; i < arr.length - 1; i++) {
	            for (int j = 0; j < arr.length - 1 - i; j++) {
	                if (arr[j] > arr[j + 1]) {
	                    int temp = arr[j];
	                    arr[j] = arr[j + 1];
	                    arr[j + 1] = temp;
	                }
	            }
	        }
	    }
	}
 class ArrayBasics {
	    public static void main(String[] args) {
	        int[] arr = {10, 21, 30, 43, 50};

	        // 1. Print all elements
	        for (int x : arr) System.out.print(x + " ");

	        // 2. Even index elements (0, 2, 4...)
	        for (int i = 0; i < arr.length; i += 2) System.out.print(arr[i] + " ");

	        // 3. Odd index elements (1, 3, 5...)
	        for (int i = 1; i < arr.length; i += 2) System.out.print(arr[i] + " ");

	        // 4. Sum of elements
	        int sum = 0;
	        for (int x : arr) sum += x;

	        // 5. Product of elements
	        long prod = 1;
	        for (int x : arr) prod *= x;
	    }
	}
