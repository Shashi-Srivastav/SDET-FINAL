import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import java.util.Stack;
import java.util.stream.Collectors;

public class Practice {
    static int n = 10;

    // Printing the pattern 1
    // Printing the pattern 2
    // Printing the pattern 3
    // Printing the pattern 4
    // Printing the pattern 5
    // Printing the pattern 6
    // Reverse a string
    // Swapping two Strings with using third variable
    // swapping two Strings with out using third variable
    // Fibonacci series
    // Sum of digits
    // Count the number of occurrences of each character in a string
    // Swapping two numbers without using third variable
    // Check whether a number is prime or not
    // Count the number of characters in a String
    // Reverse an Array
    // Find the longest consecutive occurrence of integers in an array
    // Generate aabbbcccc from input a2b3c4
    // Print the product of an array except self
    // Reverse a number using Stack
    // Find the maximum consecutive ones in an array
    // Find the first and last position of a number in an array
    // Print numbers 1 to 100 without any loop
    // Shift all zeros to the right
    // Remove duplicates from an array
    // Check whether two Strings are anagrams
    // Remove spaces from a String
    // Find the smallest number in an array
    // Find the largest and smallest numbers together
    // Find common elements in two arrays
    // Rotate an array to the right by one position
    // Find pairs whose sum equals a target
    // Check whether a number is even or odd
    // Check given string is palindrome or not without using StringBuilder
    // find the factorial of a number using recursion
    // count the number of vowels in a string
    // implement the quicksort algorithm
    // remove duplicate characters from a string
    // merge two sorted arrays into a single sorted array
    // find the intersection of two arrays
    // Find the missing number in an array
    // sort an array of 0s, 1s, and 2s without using any sorting algorithm
    // find the longest substring without repeating characters
    // find the first non-repeating character in a string
    // find the maximum sum subarray using Kadane's algorithm
    // find the longest palindromic substring in a string
    // implement a binary search algorithm
    // find the peak element in an array
    // find the maximum product subarray
    // find the minimum number of coins needed to make a certain amount
    // find the longest increasing subsequence in an array
    // find the maximum length of a contiguous subarray with equal number of 0s and 1s
    // 
    public static void main(String[] args) {
        // Printing the pattern 1
        // ----------------------------------------------------------------------
        System.out.println("Printing the pattern 1");
        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();
        // Printing the pattern 2
        // ---------------------------------------------------------------------
        System.out.println("Printing the pattern 2");
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();
        // Printing the pattern 3
        // -------------------------------------------------------------------------
        System.out.println("Printing the pattern 3");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= i; k++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();
        // Printing the pattern Inverted Pyramid patter 4
        // -------------------------------------------------------------------------
        System.out.println("Printing the pattern Inverted Pyramid");
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= i; k++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();
        // Printing the pattern Diamond pattern 5
        // -------------------------------------------------------------------------
        System.out.println("Printing the pattern Diamond");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= 2 * i - 1; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for (int i = n - 1; i >= 1; i--) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= 2 * i - 1; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println();
        // Reverse a string
        // -----------------------------------------------------------------------
        System.out.println("Reverse a string");
        String str = "Shashi";
        String rev = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            rev = rev + str.charAt(i);
        }
        System.out.println("Original String: " + str);
        System.out.println("Reversed String: " + rev);
        System.out.println();
        // Swapping two Strings with using third variable
        // -----------------------------------------------------------------------
        System.out.println("Swapping two Strings with using third variable");
        String a = "Shashi";
        String b = "Rae";
        String temp = a;
        a = b;
        b = temp;
        System.out.println("a: " + a);
        System.out.println("b: " + b);
        System.out.println();
        // swapping two Strings with out using third variable
        // ------------------------------------------------------------------------
        System.out.println("Swapping two Strings without using third variable");
        String x = "Shashi";
        String y = "Rae";
        x = x + y; // ShashiRae
        y = x.substring(0, x.length() - y.length()); // Shashi
        x = x.substring(y.length()); // Rae
        System.out.println("x: " + x);
        System.out.println("y: " + y);
        System.out.println();
        // Fibonacci series
        // ------------------------------------------------------------------------
        System.out.println("Printing fibonacci series");
        int a1 = 0, b1 = 1;
        int n = 10;
        int c1;
        for (int i = 0; i < n; i++) {
            System.out.print(a1 + " ");
            c1 = a1 + b1;
            a1 = b1;
            b1 = c1;
        }
        System.out.println();
        // Sum of digits
        // -----------------------------------------------------------------------
        System.out.println("Sum of digits");
        int num = 123456;
        int sum = 0;
        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        System.out.println("Sum of digits: " + sum);
        System.out.println();
        // Count the number of occurrences of each character in a string
        // -----------------------------------------------------------------------
        System.out.println("Count the number of occurrences of each character in a string");
        String sttr = "programing";

        for (int i = 0; i < sttr.length(); i++) {
            char ch = sttr.charAt(i);
            int count = 0;
            for (int j = 0; j < sttr.length(); j++) {
                if (sttr.charAt(j) == ch) {
                    count++;
                }
            }
            if (count > 1) {
                System.out.println(ch + " = " + count);
            }
        }
        System.out.println();
        // Swapping two numbers without using third variable
        // -----------------------------------------------------------------------
        int numA = 5;
        int numB = 10;
        System.out.println("Swapping two numbers without using third variable");
        System.out.println("Before swapping: numA = " + numA + ", numB = " + numB);
        numA = numA + numB; // numA becomes 15
        numB = numA - numB; // numB becomes 5
        numA = numA - numB; // numA becomes 10
        System.out.println("After swapping: numA = " + numA + ", numB = " + numB);
        System.out.println();
        // Check whether a number is prime or
        // not-------------------------------------------------------------------------
        System.out.println("Check whether a number is prime or not");
        // Prime number is a number that is greater than 1 and has no positive divisors other than 1 and itself. it means that a prime number can only be divided evenly by 1 and itself. For example, 2, 3, 5, 7, 11, and 13 are prime numbers, while 4, 6, 8, 9, 10, 11, 17, 19, 
        //    are not prime numbers because they can be divided evenly by numbers other than 1 and themselves.
        int number = 29;
        boolean isPrime = true;
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                isPrime = false;
                break;
            }
        }
        if (isPrime) {
            System.out.println(number + " is a prime number.");
        } else {
            System.out.println(number + " is not a prime number.");
        }
        System.out.println();
        // Count the number of characters in a String
        // -------------------------------------------------------------------------
        System.out.println("Count the number of characters in a String");
        String r = "Hello, World!";
        int count = r.length();
        System.out.println("Number of characters in the string: " + count);
        System.out.println();
        // Swap two numbers
        // --------------------------------------------------------------------------------------------
        System.out.println("Swap two numbers");
        int num1 = 5;
        int num2 = 10;
        System.out.println("Before swapping: num1 = " + num1 + ", num2 = " + num2);
        // Swapping without using a third variable
        num1 = num1 + num2;
        num2 = num1 - num2;
        num1 = num1 - num2;
        System.out.println("After swapping: num1 = " + num1 + ", num2 = " + num2);
        // Swapping using a third variable
        int temp1 = num1;
        num1 = num2;
        num2 = temp1;
        System.out.println("After swapping using a third variable: num1 = " + num1 + ", num2 = " + num2);
        System.out.println();
        // Reverse an array
        // -----------------------------------------------------------------------
        System.out.println("Reverse an array");
        int[] arr = { 1, 2, 3, 4, 5 };
        System.out.println("Original array: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        System.out.println("Reversed array: ");
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        // Also making changes to the original array to reverse it in place
        for (int i = 0; i < arr.length / 2; i++) {
            int temp2 = arr[i];
            arr[i] = arr[arr.length - 1 - i];
            arr[arr.length - 1 - i] = temp2;
        }
        System.out.println("Reversed array in place: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        // Find the longest consecutive occurrence of integers in an array
        // -----------------------------------------------------------------------
        System.out.println("Find the longest consecutive occurrence of integers in an array");
        int[] array = { 1, 2, 2, 3, 3, 3, 4, 4, 4, 4, 5 };
        int maxCount = 1;
        int currentCount = 1;
        int longestNumber = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] == array[i - 1]) {
                currentCount++;
            } else {
                if (currentCount > maxCount) {
                    maxCount = currentCount;
                    longestNumber = array[i - 1];
                }
                currentCount = 1;
            }
        }
        if (currentCount > maxCount) {
            maxCount = currentCount;
            longestNumber = array[array.length - 1];
        }
        System.out.println(
                "The longest consecutive occurrence is " + maxCount + " times for the number " + longestNumber);
        System.out.println();
        // Generate aabbbcccc from input a2b3c4
        // -----------------------------------------------------------------------
        System.out.println("Generate aabbbcccc from input a2b3c4");
        String encodedString = "a2b3c4";
        for (int i = 0; i < encodedString.length(); i += 2) {
            char ch = encodedString.charAt(i);
            int charCount = Character.getNumericValue(encodedString.charAt(i + 1));
            for (int j = 1; j <= charCount; j++) {
                System.out.print(ch);
            }
        }
        System.out.println();
        // Print the product of an array except self
        // -----------------------------------------------------------------------
        System.out.println("Print the product of an array except self");
        int[] nums = { 11, 22, 33, 44 };
        int[] result = new int[nums.length];
        int product = 1;
        for (int i = 0; i < nums.length; i++) {
            product = 1;
            for (int j = 0; j < nums.length; j++) {
                if (i != j) {
                    product *= nums[j];
                }
            }
            result[i] = product;
        }
        System.out.println("Product of array except self: ");
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
        System.out.println();
        System.out.println();
        // Reverse a number using Stack
        // -------------------------------------------------------------------------
        int numm = 12345;
        Stack<Integer> stack = new Stack<>();
        // Push digits into Stack
        while (numm > 0) {
            int digit = numm % 10;
            stack.push(digit);
            numm = numm / 10;
        }
        // Pop digits and create reversed number
        int reverse = 0;
        while (!stack.isEmpty()) {
            reverse = reverse * 10 + stack.pop();
        }
        System.out.println("Reversed number: " + reverse);
        System.out.println();
        // Find the second largest number in an array
        // -----------------------------------------------------------------------
        System.out.println("Find the second largest number in an array");
        int[] arr1 = { 5, 2, 9, 1, 5, 6 };
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] > largest) {
                secondLargest = largest;
                largest = arr1[i];
            } else if (arr1[i] > secondLargest && arr1[i] != largest) {
                secondLargest = arr1[i];
            }
        }
        if (secondLargest == Integer.MIN_VALUE) {
            System.out.println("There is no second largest number in the array.");
        } else {
            System.out.println("The second largest number in the array is: " + secondLargest);
        }
        System.out.println();
        // Find the maximum consecutive ones in an array
        // -----------------------------------------------------------------------
        System.out.println("Find the maximum consecutive ones in an array");
        int[] arr2 = { 1, 1, 0, 1, 1, 1 };
        int maxCount1 = 0;
        int currentCount1 = 0;
        for (int i = 0; i < arr2.length; i++) {
            if (arr2[i] == 1) {
                currentCount1++;
                maxCount1 = Math.max(maxCount1, currentCount1);
            } else {
                currentCount1 = 0;
            }
        }
        System.out.println("The maximum consecutive ones in the array is: " + maxCount1);
        System.out.println();
        // Find the first and last position of a number in an array
        // -----------------------------------------------------------------------
        System.out.println("Find the first and last position of a number in an array");
        int[] arr3 = { 5, 7, 7, 8, 8, 10 };
        int target = 8;
        int firstPosition = -1;
        int lastPosition = -1;
        for (int i = 0; i < arr3.length; i++) {
            if (arr3[i] == target) {
                if (firstPosition == -1) {
                    firstPosition = i;
                }
                lastPosition = i;
            }
        }
        if (firstPosition == -1) {
            System.out.println("The number " + target + " is not found in the array.");
        } else {
            System.out.println("The first position of " + target + " is: " + firstPosition);
            System.out.println("The last position of " + target + " is: " + lastPosition);
        }
        System.out.println();
        // Print numbers 1 to 100 without any loop
        // -----------------------------------------------------------------------
        class NumberPrinter {
            void print(int value) {
                if (value > 100) {
                    return;
                }
                System.out.print(value + " ");
                print(value + 1);
            }
        }
        new NumberPrinter().print(1);
        // Shift all zeros to the right
        // -----------------------------------------------------------------------
        System.out.println("\nShift all zeros to the right");
        int[] arr4 = { 0, 1, 0, 3, 12 };
        int nonZeroIndex = 0;
        for (int i = 0; i < arr4.length; i++) {
            if (arr4[i] != 0) {
                arr4[nonZeroIndex++] = arr4[i];
            }
        }
        while (nonZeroIndex < arr4.length) {
            arr4[nonZeroIndex++] = 0;
        }
        System.out.println("Array after shifting zeros to the right: ");
        for (int i = 0; i < arr4.length; i++) {
            System.out.print(arr4[i] + " ");
        }
        System.out.println();
        // Remove duplicates from an array
        // -----------------------------------------------------------------------
        System.out.println("\nRemove duplicates from an array");
        int[] arr5 = { 1, 2, 2, 3, 4, 4, 5 };
        int[] tempArr = new int[arr5.length];// { 1, 2, 3, 4, 5, };
        int j = 0;
        for (int i = 0; i < arr5.length - 1; i++) {
            if (arr5[i] != arr5[i + 1]) {
                tempArr[j++] = arr5[i];
            }
        }
        tempArr[j++] = arr5[arr5.length - 1];
        int[] resultArr = new int[j];
        for (int i = 0; i < j; i++) {
            resultArr[i] = tempArr[i];
        }
        System.out.println("Array after removing duplicates: ");
        for (int i = 0; i < resultArr.length; i++) {
            System.out.print(resultArr[i] + " ");
        }
        System.out.println();
        // Remove duplicates from an unsorted array
        // -----------------------------------------------------------------------
        System.out.println("\nRemove duplicates from an unsorted array");
        int[] unsortedArr = { 4, 2, 1, 3, 2, 4, 5 };
        int[] tempUnsortedArr = new int[unsortedArr.length];
        int k = 0;
        for (int i = 0; i < unsortedArr.length; i++) {
            boolean isDuplicate = false;
            for (int l = 0; l < k; l++) {
                if (unsortedArr[i] == tempUnsortedArr[l]) {
                    isDuplicate = true;
                    break;
                }
            }
            if (!isDuplicate) {
                tempUnsortedArr[k++] = unsortedArr[i];
            }
        }
        int[] resultUnsortedArr = new int[k];
        for (int i = 0; i < k; i++) {
            resultUnsortedArr[i] = tempUnsortedArr[i];
        }
        System.out.println("Array after removing duplicates from unsorted array: ");
        for (int i = 0; i < resultUnsortedArr.length; i++) {
            System.out.print(resultUnsortedArr[i] + " ");
        }
        System.out.println();
        // Check whether two Strings are anagrams
        // -----------------------------------------------------------------------
        System.out.println("\nCheck whether two Strings are anagrams");
        String str1 = "listen";
        String str2 = "silent";
        boolean isAnagram = true;
        if (str1.length() != str2.length()) {
            isAnagram = false;
        } else {
            for (int anaI = 0; anaI < str1.length(); anaI++) {
                char anaCh = str1.charAt(anaI);
                int countInFirst = 0;
                int countInSecond = 0;

                for (int anaJ = 0; anaJ < str1.length(); anaJ++) {
                    if (str1.charAt(anaJ) == anaCh) {
                        countInFirst++;
                    }
                    if (str2.charAt(anaJ) == anaCh) {
                        countInSecond++;
                    }
                }

                if (countInFirst != countInSecond) {
                    isAnagram = false;
                    break;
                }
            }
        }
        if (isAnagram) {
            System.out.println("The strings \"" + str1 + "\" and \"" + str2 + "\" are anagrams.");
        } else {
            System.out.println("The strings \"" + str1 + "\" and \"" + str2 + "\" are not anagrams.");
        }
        System.out.println();
        // Remove spaces from a String
        // -----------------------------------------------------------------------
        System.out.println("\nRemove spaces from a String");
        String strWithSpaces = "Hello World! This is a test.";
        String strWithoutSpaces = strWithSpaces.replaceAll("\\s+", "");
        System.out.println("Original String: \"" + strWithSpaces + "\"");
        System.out.println("String without spaces: \"" + strWithoutSpaces + "\"");
        // Find the smallest number in an array
        // -----------------------------------------------------------------------
        System.out.println("\nFind the smallest number in an array");
        int[] arr6 = { 5, 2, 9, 1, 5, 6 };
        int smallest = arr6[0];
        for (int i = 1; i < arr6.length; i++) {
            if (arr6[i] < smallest) {
                smallest = arr6[i];
            }
        }
        System.out.println("The smallest number in the array is: " + smallest);
        System.out.println();
        // Find the largest and smallest numbers together
        // -----------------------------------------------------------------------
        System.out.println("\nFind the largest and smallest numbers together");
        int[] arr7 = { 5, 2, 9, 1, 5, 6 };
        int largestt = arr7[0];
        int smallest2 = arr7[0];
        for (int i = 1; i < arr7.length; i++) {
            if (arr7[i] > largestt) {
                largestt = arr7[i];
            }
            if (arr7[i] < smallest2) {
                smallest2 = arr7[i];
            }
        }
        System.out.println("The largest number in the array is: " + largestt);
        System.out.println("The smallest number in the array is: " + smallest2);
        System.out.println();
        // Find common elements in two arrays
        // -----------------------------------------------------------------------
        System.out.println("\nFind common elements in two arrays");
        int[] arr8 = { 1, 2, 3, 4, 5 };
        int[] arr9 = { 4, 5, 6, 7, 8 };
        System.out.print("Common elements: ");
        for (int i = 0; i < arr8.length; i++) {
            for (int ji = 0; ji < arr9.length; ji++) {
                if (arr8[i] == arr9[ji]) {
                    System.out.print(arr8[i] + " ");
                }
            }
        }
        System.out.println();
        // Rotate an array to the right by one position
        // -----------------------------------------------------------------------
        System.out.println("\nRotate an array to the right by one position");
        int[] arr10 = { 1, 2, 3, 4, 5 };
        int lastElement = arr10[arr10.length - 1];
        for (int i = arr10.length - 1; i > 0; i--) {
            arr10[i] = arr10[i - 1];
        }
        arr10[0] = lastElement;
        System.out.println("Array after rotating to the right by one position: ");
        for (int i = 0; i < arr10.length; i++) {
            System.out.print(arr10[i] + " ");
        }
        System.out.println();
        // Find pairs whose sum equals a target
        // -----------------------------------------------------------------------
        System.out.println("\nFind pairs whose sum equals a target");
        int[] arr11 = { 1, 2, 3, 4, 5 };
        int targetSum = 5;
        System.out.println("Pairs whose sum equals " + targetSum + ":");
        for (int i = 0; i < arr11.length; i++) {
            for (int ij = i + 1; ij < arr11.length; ij++) {
                if (arr11[i] + arr11[ij] == targetSum) {
                    System.out.println(arr11[i] + ", " + arr11[ij]);
                }
            }
        }
        // Check whether a number is even or odd
        // -----------------------------------------------------------------------
        System.out.println("\nCheck whether a number is even or odd");
        int numberToCheck = 7;
        if (numberToCheck % 2 == 0) {
            System.out.println(numberToCheck + " is an even number.");
        } else {
            System.out.println(numberToCheck + " is an odd number.");
        }
        // Check given string is palindrome or not without using StringBuilder
        // -----------------------------------------------------------------------
        System.out.println("\nCheck given string is palindrome or not without using StringBuilder");
        int left = 0, right = str.length() - 1;
        boolean isPalindrome = true;
        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }
        System.out.println(str + (isPalindrome ? " is a palindrome." : " is not a palindrome."));
        // find the factorial of a number using recursion
        // ----------------------------------------------------------------------
        System.out.println("\nFind the factorial of a number using recursion");
        int factorialNumber = 5;
        class FactorialCalculator {
            int factorial(int n) {
                if (n == 0 || n == 1) {
                    return 1;
                } else {
                    return n * factorial(n - 1);
                }
            }
        }
        int factorialResult = new FactorialCalculator().factorial(factorialNumber);
        System.out.println("Factorial of " + factorialNumber + " is: " + factorialResult);

        // count the number of vowels in a string
        // ----------------------------------------------------------------------
        System.out.println("\nCount the number of vowels in a string");
        String stringToCheck = "Hello World";
        int vowelCount = 0;
        for (int vowelIndex = 0; vowelIndex < stringToCheck.length(); vowelIndex++) {
            char ch = Character.toLowerCase(stringToCheck.charAt(vowelIndex));
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                vowelCount++;
            }
        }
        System.out.println("Number of vowels in the string \"" + stringToCheck + "\": " + vowelCount);
        System.out.println();
        // implement the quicksort algorithm
        // ----------------------------------------------------------------------
        System.out.println("\nImplement the quicksort algorithm");
        class QuickSorter {
            void sort(int[] data, int lo, int hi) {
                if (lo < hi) {
                    int pivotIndex = partition(data, lo, hi);
                    sort(data, lo, pivotIndex - 1);
                    sort(data, pivotIndex + 1, hi);
                }
            }

            int partition(int[] data, int lo, int hi) {
                int pivot = data[hi];
                int p = lo - 1;
                for (int q = lo; q < hi; q++) {
                    if (data[q] < pivot) {
                        p++;
                        int swapTmp = data[p];
                        data[p] = data[q];
                        data[q] = swapTmp;
                    }
                }
                int swapTmp2 = data[p + 1];
                data[p + 1] = data[hi];
                data[hi] = swapTmp2;
                return p + 1;
            }
        }
        int[] quickArr = { 10, 7, 8, 9, 1, 5 };
        new QuickSorter().sort(quickArr, 0, quickArr.length - 1);
        System.out.println("Array after quicksort: ");
        for (int qi = 0; qi < quickArr.length; qi++) {
            System.out.print(quickArr[qi] + " ");
        }
        System.out.println();

        // remove duplicate characters from a string
        // ----------------------------------------------------------------------
        System.out.println("\nRemove duplicate characters from a string");
        String FullString = "programming";
        StringBuilder uniqueString = new StringBuilder();
        for (int i = 0; i < FullString.length(); i++) {
            char currentChar = FullString.charAt(i);
            if (uniqueString.indexOf(String.valueOf(currentChar)) == -1) {
                uniqueString.append(currentChar);
            }
        }
        System.out.println("String after removing duplicates: " + uniqueString.toString());
        System.out.println();
        // merge two sorted arrays into a single sorted array
        // ----------------------------------------------------------------------
        System.out.println("\nMerge two sorted arrays into a single sorted array");
        int[] sortedArr1 = { 1, 3, 5, 7 };
        int[] sortedArr2 = { 2, 4, 6, 8 };
        int[] mergedArray = new int[sortedArr1.length + sortedArr2.length];
        int index1 = 0, index2 = 0, mergedIndex = 0;
        while (index1 < sortedArr1.length && index2 < sortedArr2.length) {
            if (sortedArr1[index1] < sortedArr2[index2]) {
                mergedArray[mergedIndex++] = sortedArr1[index1++];
            } else {
                mergedArray[mergedIndex++] = sortedArr2[index2++];
            }
        }
        while (index1 < sortedArr1.length) {
            mergedArray[mergedIndex++] = sortedArr1[index1++];
        }
        while (index2 < sortedArr2.length) {
            mergedArray[mergedIndex++] = sortedArr2[index2++];
        }
        System.out.println("Merged sorted array: ");
        for (int mergedIndexPrint = 0; mergedIndexPrint < mergedArray.length; mergedIndexPrint++) {
            System.out.print(mergedArray[mergedIndexPrint] + " ");
        }
        System.out.println();
        // find the intersection of two arrays
        // ----------------------------------------------------------------------
        System.out.println("\nFind the intersection of two arrays");
        int[] arr12 = { 1, 2, 3, 4, 5 };
        int[] arr13 = { 4, 5, 6, 7, 8 };
        System.out.print("Intersection of the two arrays: ");
        for (int indexA = 0; indexA < arr12.length; indexA++) {
            for (int indexB = 0; indexB < arr13.length; indexB++) {
                if (arr12[indexA] == arr13[indexB]) {
                    System.out.print(arr12[indexA] + " ");
                }
            }
        }
        System.out.println();
        // Find the missing number in an array
        // ----------------------------------------------------------------------
        System.out.println("\nFind the missing number in an array");
        int[] arr14 = { 1, 2, 4, 5, 6 };
        int n1 = arr14.length + 1; // Since one number is missing
        int expectedSum = n1 * (n1 + 1) / 2; // Sum of first n natural numbers
        int actualSum = 0;
        for (int index = 0; index < arr14.length; index++) {
            actualSum += arr14[index];
        }
        int missingNumber = expectedSum - actualSum;
        System.out.println("The missing number in the array is: " + missingNumber);
        System.out.println();
        // sort an array of 0s, 1s, and 2s without using any sorting algorithm
        // ----------------------------------------------------------------------
        System.out.println("\nSort an array of 0s, 1s, and 2s without using any sorting algorithm");
        int[] arr15 = { 0, 1, 2, 1, 0, 2, 1 };
        int count0 = 0, count1 = 0, count2 = 0;
        for (int index = 0; index < arr15.length; index++) {
            if (arr15[index] == 0) {
                count0++;
            } else if (arr15[index] == 1) {
                count1++;
            } else if (arr15[index] == 2) {
                count2++;
            }
        }
        int pos = 0;
        for (int i = 0; i < count0; i++) {
            arr15[pos++] = 0;
        }
        for (int i = 0; i < count1; i++) {
            arr15[pos++] = 1;
        }
        for (int i = 0; i < count2; i++) {
            arr15[pos++] = 2;
        }
        System.out.println("Sorted array of 0s, 1s, and 2s: ");
        for (int indexPrint = 0; indexPrint < arr15.length; indexPrint++) {
            System.out.print(arr15[indexPrint] + " ");
        }
        System.out.println();
        // find the longest substring without repeating characters
        // ----------------------------------------------------------------------
        System.out.println("\nFind the longest substring without repeating characters");
        String inputString = "abcabcbb";
        int maxLength = 0;
        String longestSubstring = "";
        for (int start = 0; start < inputString.length(); start++) {
            StringBuilder currentSubstring = new StringBuilder();
            for (int end = start; end < inputString.length(); end++) {
                char currentChar = inputString.charAt(end);
                if (currentSubstring.indexOf(String.valueOf(currentChar)) == -1) {
                    currentSubstring.append(currentChar);
                    if (currentSubstring.length() > maxLength) {
                        maxLength = currentSubstring.length();
                        longestSubstring = currentSubstring.toString();
                    }
                } else {
                    break;
                }
            }
        }
        System.out.println("The longest substring without repeating characters is: \"" + longestSubstring
                + "\" with length " + maxLength);
        System.out.println();
        // find the first non-repeating character in a string
        // ----------------------------------------------------------------------
        System.out.println("\nFind the first non-repeating character in a string");
        String strToCheck = "swiss";
        char firstNonRepeatingChar = '\0';
        for (int index = 0; index < strToCheck.length(); index++) {
            char currentChar = strToCheck.charAt(index);
            if (strToCheck.indexOf(currentChar) == strToCheck.lastIndexOf(currentChar)) {
                firstNonRepeatingChar = currentChar;
                break;
            }
        }
        if (firstNonRepeatingChar != '\0') {
            System.out.println("The first non-repeating character is: " + firstNonRepeatingChar);
        } else {
            System.out.println("There are no non-repeating characters in the string.");
        }
        System.out.println();
        // find the maximum sum subarray using Kadane's algorithm
        // ----------------------------------------------------------------------
        System.out.println("\nFind the maximum sum subarray using Kadane's algorithm");
        int[] kadaneArr = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };
        int maxSoFar = kadaneArr[0];
        int maxEndingHere = kadaneArr[0];
        for (int index = 1; index < kadaneArr.length; index++) {
            maxEndingHere = Math.max(kadaneArr[index], maxEndingHere + kadaneArr[index]);
            maxSoFar = Math.max(maxSoFar, maxEndingHere);
        }
        System.out.println("The maximum subarray sum is: " + maxSoFar);
        System.out.println();
        // find the longest palindromic substring in a string
        // ----------------------------------------------------------------------
        System.out.println("\nFind the longest palindromic substring in a string");
        String strToCheckPalindrome = "babad";
        String longestPalindrome = "";
        for (int start = 0; start < strToCheckPalindrome.length(); start++) {
            for (int end = start; end < strToCheckPalindrome.length(); end++) {
                String substring = strToCheckPalindrome.substring(start, end + 1);
                boolean substringIsPalindrome = true;
                int subLeft = 0, subRight = substring.length() - 1;
                while (subLeft < subRight) {
                    if (substring.charAt(subLeft) != substring.charAt(subRight)) {
                        substringIsPalindrome = false;
                        break;
                    }
                    subLeft++;
                    subRight--;
                }
                if (substringIsPalindrome && substring.length() > longestPalindrome.length()) {
                    longestPalindrome = substring;
                }
            }
        }
        System.out.println("The longest palindromic substring is: \"" + longestPalindrome + "\"");
        System.out.println();
        // find the longest common prefix among an array of strings
        // ----------------------------------------------------------------------
        System.out.println("\nFind the longest common prefix among an array of strings");
        String[] stringArray = { "flower", "flow", "flight" };
        String longestCommonPrefix = stringArray[0];
        for (int index = 1; index < stringArray.length; index++) {
            while (stringArray[index].indexOf(longestCommonPrefix) != 0) {
                longestCommonPrefix = longestCommonPrefix.substring(0, longestCommonPrefix.length() - 1);
                if (longestCommonPrefix.isEmpty()) {
                    break;
                }
            }
        }
        System.out.println("The longest common prefix is: \"" + longestCommonPrefix + "\"");
        System.out.println();
        // implement a binary search algorithm
        // ----------------------------------------------------------------------
        System.out.println("\nImplement a binary search algorithm");
        int[] binaryArr = { 1, 3, 5, 7, 9, 11 };
        int searchTarget = 7;
        int low = 0, high = binaryArr.length - 1;
        int foundIndex = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (binaryArr[mid] == searchTarget) {
                foundIndex = mid;
                break;
            } else if (binaryArr[mid] < searchTarget) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        if (foundIndex != -1) {
            System.out.println("Element " + searchTarget + " found at index: " + foundIndex);
        } else {
            System.out.println("Element " + searchTarget + " not found in the array.");
        }
        System.out.println();
        // find the peak element in an array
        // ----------------------------------------------------------------------
        System.out.println("\nFind the peak element in an array");
        int[] peakArr = { 1, 3, 20, 4, 1, 0 };
        int peakIndex = -1;
        for (int index = 0; index < peakArr.length; index++) {
            int leftNeighbor = (index == 0) ? Integer.MIN_VALUE : peakArr[index - 1];
            int rightNeighbor = (index == peakArr.length - 1) ? Integer.MIN_VALUE : peakArr[index + 1];
            if (peakArr[index] > leftNeighbor && peakArr[index] > rightNeighbor) {
                peakIndex = index;
                break;
            }
        }
        System.out.println("Peak element is: " + peakArr[peakIndex] + " at index " + peakIndex);
        System.out.println();
        // find the maximum product subarray
        // ----------------------------------------------------------------------
        System.out.println("\nFind the maximum product subarray");
        int[] prodArr = { 2, 3, -2, 4 };
        int maxProd = prodArr[0];
        int minProd = prodArr[0];
        int bestProd = prodArr[0];
        for (int index = 1; index < prodArr.length; index++) {
            int cur = prodArr[index];
            if (cur < 0) {
                int swapTemp = maxProd;
                maxProd = minProd;
                minProd = swapTemp;
            }
            maxProd = Math.max(cur, maxProd * cur);
            minProd = Math.min(cur, minProd * cur);
            bestProd = Math.max(bestProd, maxProd);
        }
        System.out.println("The maximum product of a subarray is: " + bestProd);
        System.out.println();
        // find the minimum number of coins needed to make a certain amount
        // ----------------------------------------------------------------------
        System.out.println("\nFind the minimum number of coins needed to make a certain amount");
        int[] coins = { 1, 2, 5 };
        int amount = 11;
        int[] dp = new int[amount + 1];
        for (int index = 1; index <= amount; index++) {
            dp[index] = Integer.MAX_VALUE;
            for (int coinIndex = 0; coinIndex < coins.length; coinIndex++) {
                if (coins[coinIndex] <= index && dp[index - coins[coinIndex]] != Integer.MAX_VALUE) {
                    dp[index] = Math.min(dp[index], dp[index - coins[coinIndex]] + 1);
                }
            }
        }
        if (dp[amount] == Integer.MAX_VALUE) {
            System.out.println("Amount " + amount + " cannot be made with the given coins.");
        } else {
            System.out.println("Minimum coins needed to make " + amount + " is: " + dp[amount]);
        }
        System.out.println();
        // find the longest increasing subsequence in an array
        // ----------------------------------------------------------------------
        System.out.println("\nFind the longest increasing subsequence in an array");
        int[] lisArr = { 10, 9, 2, 5, 3, 7, 101, 18 };
        int[] lis = new int[lisArr.length];
        int lisMax = 0;
        for (int index = 0; index < lisArr.length; index++) {
            lis[index] = 1;
            for (int prev = 0; prev < index; prev++) {
                if (lisArr[prev] < lisArr[index] && lis[prev] + 1 > lis[index]) {
                    lis[index] = lis[prev] + 1;
                }
            }
            lisMax = Math.max(lisMax, lis[index]);
        }
        System.out.println("Length of the longest increasing subsequence is: " + lisMax);
        System.out.println();
        // find the maximum length of a contiguous subarray with equal number of 0s and
        // 1s
        // ----------------------------------------------------------------------
        System.out.println("\nFind the maximum length of a contiguous subarray with equal number of 0s and 1s");
        int[] binArr = { 0, 1, 0, 0, 1, 1, 0 };
        int maxLen = 0;
        for (int start = 0; start < binArr.length; start++) {
            int zeros = 0, ones = 0;
            for (int end = start; end < binArr.length; end++) {
                if (binArr[end] == 0) {
                    zeros++;
                } else {
                    ones++;
                }
                if (zeros == ones) {
                    maxLen = Math.max(maxLen, end - start + 1);
                }
            }
        }
        System.out.println("Maximum length of subarray with equal 0s and 1s is: " + maxLen);
        // here what happning is that we are checking all possible contiguous subarrays
        // and counting the number of 0s and 1s in each subarray. If the count of 0s and
        // 1s is equal, we update the maximum length.
        System.out.println();
        // convert hashmap to arraylist
        // ----------------------------------------------------------------------
        System.out.println("\nConvert hashmap to arraylist");
        HashMap<String, Integer> map = new HashMap<>();
        map.put("apple", 1);
        map.put("banana", 2);
        map.put("cherry", 3);
        ArrayList<Map.Entry<String, Integer>> list = new ArrayList<>(map.entrySet());
        System.out.println("ArrayList from HashMap: " + list);
        System.out.println();
        // print missing numbers in an array
        // ----------------------------------------------------------------------
        System.out.println("\nPrint missing numbers in an array");
        int[] arr16 = { 6, 7, 10 };
        int n2 = 10; // Assuming the range is from 1 to 10
        System.out.print("Missing numbers: ");
        for (int index = 1; index <= n2; index++) {
            boolean found = false;
            for (int valueIndex = 0; valueIndex < arr16.length; valueIndex++) {
                if (arr16[valueIndex] == index) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                System.out.print(index + " ");
            }
        }
        System.out.println();
        // itrate over a hashmap
        // ----------------------------------------------------------------------
        System.out.println("\nIterate over a hashmap");
        Map<String, Integer> dataSet = new HashMap<>();
        dataSet.put("A", 1);
        dataSet.put("B", 2);
        dataSet.put("C", 3);
        for (Map.Entry<String, Integer> i : dataSet.entrySet()) {
            System.out.println("Key: " + i.getKey() + ", Value: " + i.getValue());
        }
        System.out.println();
        // list in java
        // ----------------------------------------------------------------------
        System.out.println("\nList in Java");
        ArrayList<String> listExample = new ArrayList<>();
        listExample.add("Apple");
        listExample.add("Banana");
        listExample.add("Cherry");
        System.out.println("List elements: " + listExample);
        System.out.println();
        // hasmap in java
        // ----------------------------------------------------------------------
        System.out.println("\nHashMap in Java");
        HashMap<String, Integer> hashMapExample = new HashMap<>();
        hashMapExample.put("One", 1);
        hashMapExample.put("Two", 2);
        hashMapExample.put("Three", 3);
        System.out.println("HashMap elements: " + hashMapExample);
        // Check if number is an Armstrong number
        // ----------------------------------------------------------------------
        System.out.println("\nCheck if number is an Armstrong number");
        // What is an Armstrong number? An Armstrong number of three digits is an integer such that the sum of the cubes of its digits is equal to the number itself. For example, 153 is an Armstrong number since 1^3 + 5^3 + 3^3 = 153.
        int armstrongNumber = 153;
        int originalNumber = armstrongNumber;
        int summ = 0;
        while (originalNumber != 0) {
            int digit = originalNumber % 10;
            summ += digit * digit * digit;
            originalNumber /= 10;
        }
        if (summ == armstrongNumber) {
            System.out.println(armstrongNumber + " is an Armstrong number.");
        } else {
            System.out.println(armstrongNumber + " is not an Armstrong number.");
        }
        System.out.println();
        // Count the capital and small letters in a string
        // ----------------------------------------------------------------------
        System.out.println("\nCount the capital and small letters in a string");
        String stringToCount = "Hello World!";
        int capitalCount = 0;
        int smallCount = 0;
        for (int index = 0; index < stringToCount.length(); index++) {
            char ch = stringToCount.charAt(index);
            if (Character.isUpperCase(ch)) {
                capitalCount++;
            } else if (Character.isLowerCase(ch)) {
                smallCount++;
            }
        }
        System.out.println("Number of capital letters: " + capitalCount);
        System.out.println("Number of small letters: " + smallCount);
        System.out.println();
        


        // ===== PART 2: add these under the comment list above main =====
    // Count vowels and consonants in a string
    // Reverse words in a sentence
    // String compression aaabbc to a3b2c1
    // Check valid parentheses using Stack
    // Check whether a number is palindrome or not
    // Find GCD and LCM of two numbers
    // Check leap year
    // FizzBuzz
    // Find duplicates in an array
    // Rotate an array to the right by k positions
    // Two Sum using HashMap
    // Matrix transpose
    // implement a linear search algorithm
    // implement bubble, selection, insertion and merge sort
    // Fibonacci, sum of array, reverse string and power using recursion
    // ArrayList add, get, set and remove
    // BFS using Queue
    // Kth largest element using PriorityQueue
    // Java 8 Streams
    // finally block and custom exception

// ===== PART 3: paste at the end of main, just before the last two closing braces } } =====
        // Count vowels and consonants in a string
        // ----------------------------------------------------------------------
        System.out.println("\nCount vowels and consonants in a string");
        String vcString = "Automation";
        int vowelsTotal = 0, consonantsTotal = 0;
        for (int index = 0; index < vcString.length(); index++) {
            char ch = Character.toLowerCase(vcString.charAt(index));
            if (ch >= 'a' && ch <= 'z') {
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    vowelsTotal++;
                } else {
                    consonantsTotal++;
                }
            }
        }
        System.out.println("Vowels: " + vowelsTotal + ", Consonants: " + consonantsTotal);
        System.out.println();
        // Reverse words in a sentence
        // ----------------------------------------------------------------------
        System.out.println("\nReverse words in a sentence");
        String sentence = "I love Java";
        String[] words = sentence.split(" ");
        String reversedWords = "";
        for (int index = words.length - 1; index >= 0; index--) {
            reversedWords = reversedWords + words[index] + " ";
        }
        System.out.println("Reversed sentence: " + reversedWords.trim());
        System.out.println();
        // String compression aaabbc to a3b2c1
        // ----------------------------------------------------------------------
        System.out.println("\nString compression aaabbc to a3b2c1");
        String toCompress = "aaabbc";
        String compressed = "";
        int repeatCount = 1;
        for (int index = 1; index <= toCompress.length(); index++) {
            if (index < toCompress.length() && toCompress.charAt(index) == toCompress.charAt(index - 1)) {
                repeatCount++;
            } else {
                compressed = compressed + toCompress.charAt(index - 1) + repeatCount;
                repeatCount = 1;
            }
        }
        System.out.println("Compressed String: " + compressed);
        System.out.println();
        // Check valid parentheses using Stack
        // ----------------------------------------------------------------------
        System.out.println("\nCheck valid parentheses using Stack");
        String brackets = "{[()]}";
        Stack<Character> bracketStack = new Stack<>();
        boolean isValid = true;
        for (int index = 0; index < brackets.length(); index++) {
            char ch = brackets.charAt(index);
            if (ch == '(' || ch == '{' || ch == '[') {
                bracketStack.push(ch);
            } else {
                if (bracketStack.isEmpty()) {
                    isValid = false;
                    break;
                }
                char open = bracketStack.pop();
                if ((ch == ')' && open != '(') || (ch == '}' && open != '{') || (ch == ']' && open != '[')) {
                    isValid = false;
                    break;
                }
            }
        }
        if (!bracketStack.isEmpty()) {
            isValid = false;
        }
        System.out.println(brackets + " is valid: " + isValid);
        System.out.println();
        // Check whether a number is palindrome or not
        // ----------------------------------------------------------------------
        System.out.println("\nCheck whether a number is palindrome or not");
        int palNumber = 121;
        int palTemp = palNumber;
        int palReverse = 0;
        while (palTemp != 0) {
            palReverse = palReverse * 10 + palTemp % 10;
            palTemp /= 10;
        }
        System.out.println(palNumber + (palReverse == palNumber ? " is a palindrome number." : " is not a palindrome number."));
        System.out.println();
        // Find GCD and LCM of two numbers
        // ----------------------------------------------------------------------
        System.out.println("\nFind GCD and LCM of two numbers");
        int first = 12, second = 18;
        int gcd = first, remainder = second;
        while (remainder != 0) {
            int holder = remainder;
            remainder = gcd % remainder;
            gcd = holder;
        }
        System.out.println("GCD = " + gcd + ", LCM = " + (first * second / gcd));
        System.out.println();
        // Check leap year
        // ----------------------------------------------------------------------
        System.out.println("\nCheck leap year");
        int year = 2024;
        if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {
            System.out.println(year + " is a leap year.");
        } else {
            System.out.println(year + " is not a leap year.");
        }
        System.out.println();
        // FizzBuzz
        // ----------------------------------------------------------------------
        System.out.println("\nFizzBuzz");
        for (int i = 1; i <= 15; i++) {
            if (i % 15 == 0) {
                System.out.print("FizzBuzz ");
            } else if (i % 3 == 0) {
                System.out.print("Fizz ");
            } else if (i % 5 == 0) {
                System.out.print("Buzz ");
            } else {
                System.out.print(i + " ");
            }
        }
        System.out.println();
        // Find duplicates in an array
        // ----------------------------------------------------------------------
        System.out.println("\nFind duplicates in an array");
        int[] dupArr = { 4, 2, 7, 2, 9, 4, 4 };
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new LinkedHashSet<>();
        for (int index = 0; index < dupArr.length; index++) {
            if (!seen.add(dupArr[index])) {
                duplicates.add(dupArr[index]);
            }
        }
        System.out.println("Duplicates: " + duplicates);
        System.out.println();
        // Rotate an array to the right by k positions
        // ----------------------------------------------------------------------
        System.out.println("\nRotate an array to the right by k positions");
        int[] rotateArr = { 1, 2, 3, 4, 5, 6, 7 };
        int steps = 3;
        int[] rotated = new int[rotateArr.length];
        for (int index = 0; index < rotateArr.length; index++) {
            rotated[(index + steps) % rotateArr.length] = rotateArr[index];
        }
        System.out.println("Array after rotating: " + Arrays.toString(rotated));
        System.out.println();
        // Two Sum using HashMap
        // ----------------------------------------------------------------------
        System.out.println("\nTwo Sum using HashMap");
        int[] twoSumArr = { 2, 7, 11, 15 };
        int twoSumTarget = 9;
        Map<Integer, Integer> indexMap = new HashMap<>();
        for (int index = 0; index < twoSumArr.length; index++) {
            if (indexMap.containsKey(twoSumTarget - twoSumArr[index])) {
                System.out.println("Indices: " + indexMap.get(twoSumTarget - twoSumArr[index]) + ", " + index);
                break;
            }
            indexMap.put(twoSumArr[index], index);
        }
        System.out.println();
        // Matrix transpose
        // ----------------------------------------------------------------------
        System.out.println("\nMatrix transpose");
        int[][] matrix = { { 1, 2, 3 }, { 4, 5, 6 } };
        int[][] transpose = new int[3][2];
        for (int row = 0; row < 2; row++) {
            for (int col = 0; col < 3; col++) {
                transpose[col][row] = matrix[row][col];
            }
        }
        System.out.println("Transpose: " + Arrays.deepToString(transpose));
        System.out.println();
        // implement a linear search algorithm
        // ----------------------------------------------------------------------
        System.out.println("\nImplement a linear search algorithm");
        int[] linearArr = { 2, 5, 8, 12, 16, 23, 38 };
        int key = 23;
        int linearIndex = -1;
        for (int index = 0; index < linearArr.length; index++) {
            if (linearArr[index] == key) {
                linearIndex = index;
                break;
            }
        }
        System.out.println("Element " + key + " found at index: " + linearIndex);
        System.out.println();
        // implement bubble, selection, insertion and merge sort
        // ----------------------------------------------------------------------
        System.out.println("\nImplement bubble, selection, insertion and merge sort");
        int[] unsortedData = { 64, 25, 12, 22, 11, 90, 5 };
        int[] bubble = unsortedData.clone();
        for (int i = 0; i < bubble.length - 1; i++) {
            for (int p = 0; p < bubble.length - 1 - i; p++) {
                if (bubble[p] > bubble[p + 1]) {
                    int holder = bubble[p];
                    bubble[p] = bubble[p + 1];
                    bubble[p + 1] = holder;
                }
            }
        }
        System.out.println("Bubble sort: " + Arrays.toString(bubble));
        int[] selection = unsortedData.clone();
        for (int i = 0; i < selection.length - 1; i++) {
            int minIndex = i;
            for (int p = i + 1; p < selection.length; p++) {
                if (selection[p] < selection[minIndex]) {
                    minIndex = p;
                }
            }
            int holder = selection[i];
            selection[i] = selection[minIndex];
            selection[minIndex] = holder;
        }
        System.out.println("Selection sort: " + Arrays.toString(selection));
        int[] insertion = unsortedData.clone();
        for (int i = 1; i < insertion.length; i++) {
            int current = insertion[i];
            int p = i - 1;
            while (p >= 0 && insertion[p] > current) {
                insertion[p + 1] = insertion[p];
                p--;
            }
            insertion[p + 1] = current;
        }
        System.out.println("Insertion sort: " + Arrays.toString(insertion));
        class MergeSorter {
            void sort(int[] data, int lo, int hi) {
                if (lo >= hi) {
                    return;
                }
                int mid = lo + (hi - lo) / 2;
                sort(data, lo, mid);
                sort(data, mid + 1, hi);
                int[] merged = new int[hi - lo + 1];
                int p = lo, q = mid + 1, m = 0;
                while (p <= mid && q <= hi) {
                    merged[m++] = data[p] <= data[q] ? data[p++] : data[q++];
                }
                while (p <= mid) {
                    merged[m++] = data[p++];
                }
                while (q <= hi) {
                    merged[m++] = data[q++];
                }
                System.arraycopy(merged, 0, data, lo, merged.length);
            }
        }
        int[] mergeArr = unsortedData.clone();
        new MergeSorter().sort(mergeArr, 0, mergeArr.length - 1);
        System.out.println("Merge sort: " + Arrays.toString(mergeArr));
        System.out.println();
        // Fibonacci, sum of array, reverse string and power using recursion
        // ----------------------------------------------------------------------
        System.out.println("\nFibonacci, sum of array, reverse string and power using recursion");
        class RecursionHelper {
            int fib(int value) {
                return value <= 1 ? value : fib(value - 1) + fib(value - 2);
            }

            int sumArray(int[] data, int index) {
                return index == data.length ? 0 : data[index] + sumArray(data, index + 1);
            }

            String reverseText(String text) {
                return text.isEmpty() ? text : reverseText(text.substring(1)) + text.charAt(0);
            }

            double power(double base, int exponent) {
                if (exponent < 0) {
                    return 1 / power(base, -exponent);
                }
                return exponent == 0 ? 1 : base * power(base, exponent - 1);
            }
        }
        RecursionHelper helper = new RecursionHelper();
        System.out.println("Fibonacci of 10: " + helper.fib(10));
        System.out.println("Sum of array: " + helper.sumArray(new int[] { 1, 2, 3, 4, 5 }, 0));
        System.out.println("Reverse string: " + helper.reverseText("automation"));
        System.out.println("power(2, 10): " + helper.power(2, 10));
        System.out.println();
        // ArrayList add, get, set and remove
        // ----------------------------------------------------------------------
        System.out.println("\nArrayList add, get, set and remove");
        ArrayList<Integer> numberList = new ArrayList<>();
        numberList.add(10);
        numberList.add(20);
        numberList.add(30);
        numberList.add(1, 15);
        System.out.println("After add: " + numberList);
        System.out.println("get(2): " + numberList.get(2));
        numberList.set(0, 99);
        numberList.remove(Integer.valueOf(20)); // remove by value
        numberList.remove(0); // remove by index
        System.out.println("After set and remove: " + numberList);
        System.out.println();
        // BFS using Queue
        // ----------------------------------------------------------------------
        System.out.println("\nBFS using Queue");
        Map<Integer, List<Integer>> graph = new HashMap<>();
        graph.put(1, Arrays.asList(2, 3));
        graph.put(2, Arrays.asList(4));
        graph.put(3, Arrays.asList(4, 5));
        Queue<Integer> queue = new LinkedList<>();
        Set<Integer> visited = new HashSet<>();
        queue.offer(1);
        visited.add(1);
        while (!queue.isEmpty()) {
            int node = queue.poll();
            System.out.print(node + " ");
            for (int next : graph.getOrDefault(node, new ArrayList<>())) {
                if (visited.add(next)) {
                    queue.offer(next);
                }
            }
        }
        System.out.println();
        // Kth largest element using PriorityQueue
        // ----------------------------------------------------------------------
        System.out.println("\nKth largest element using PriorityQueue");
        int[] heapArr = { 3, 2, 1, 5, 6, 4 };
        int kth = 3;
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        for (int index = 0; index < heapArr.length; index++) {
            heap.offer(heapArr[index]);
            if (heap.size() > kth) {
                heap.poll();
            }
        }
        System.out.println("Kth largest (k = " + kth + "): " + heap.peek());
        System.out.println();
        // Java 8 Streams
        // ----------------------------------------------------------------------
        System.out.println("\nJava 8 Streams");
        List<Integer> streamList = Arrays.asList(5, 2, 8, 2, 9, 4, 8, 1);
        System.out.println("Even numbers: " + streamList.stream().filter(v -> v % 2 == 0).collect(Collectors.toList()));
        System.out.println("Sorted desc: " + streamList.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList()));
        System.out.println("Distinct: " + streamList.stream().distinct().collect(Collectors.toList()));
        System.out.println("Second highest: " + streamList.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().get());
        System.out.println("Sum: " + streamList.stream().mapToInt(Integer::intValue).sum());
        System.out.println();
        // finally block and custom exception
        // ----------------------------------------------------------------------
        System.out.println("\nfinally block and custom exception");
        class AgeException extends Exception {
            AgeException(String message) {
                super(message);
            }
        }
        try {
            int age = 15;
            if (age < 18) {
                throw new AgeException("Age must be 18+");
            }
        } catch (AgeException e) {
            System.out.println("Caught: " + e.getMessage());
        } finally {
            System.out.println("finally always runs");
        }
        System.out.println();
    }
}