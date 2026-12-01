package org.example;

import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);
        /*
        1.Write a program to find all of the longest word in a given dictionary.
        Example:
        { "cat", "dog", "red", "is", "am" } Expected
        Output:
        "cat", "dog", "red"
         */
        String[] words = {"cat", "dog", "red", "is", "am"};
        int cou = 0;
        for (int i = 0; i < words.length; i++) {
            if (words[0].length() > cou) {
                cou = words[i].length();
            }
        }
        for (int i = 0; i < words.length; i++) {
            if (words[i].length() == cou) {
                System.out.print(words[i] + "  ");
            }
        /*
        2.Write a program that displays the number of occurrences of an element
         in the array.Original Array:  [1,1,1,3,3,5]
        Sample Output:
        3 occurs 2 times
        1 occurs 3 times
        9 occurs 0 time
         */
            System.out.println("Enter Size Of Array:");
            int size = sc.nextInt();
            int[] number = new int[size];
            int count = 0;
            for (int ii = 0; ii < size; ii++) {
                System.out.println("Enter Number" + (ii + 1));
                number[ii] = sc.nextInt();
            }
            System.out.println("Enter number to search:");
            int search = sc.nextInt();
            for (int j = 0; j < size; j++) {
                if (number[j] == search) {
                    count++;
                }
            }
            System.out.println(search + " occurs " + count + " times");

        /*
        3.Write a program to find the k largest elements in a given array.
         Elements in the array can be in any order.Original Array:
         [1, 4, 17, 7, 25, 3, 100]
         Expected Output:
         3 largest elements of the said array are:
         100 25 17 */
            int[] numbers = {1, 4, 17, 7, 25, 3, 100};
            System.out.println("Enter number size");
            int s = sc.nextInt();
            int max;
            System.out.println(s + " largest ");
            for (int j = 0; j < s; j++) {
                max = numbers[0];
                int maxIndex = 0;
                for (int ia = 1; ia < numbers.length; ia++) {
                    if (numbers[ia] > max) {
                        max = numbers[ia];
                        maxIndex = ia;
                    }
                }
                System.out.print(max + " ");
                numbers[maxIndex] = Integer.MIN_VALUE;
            }
        /*
     4. Create a method to reverse an array of integers.
    Implement the method without creating a new array.  Original Array:[5,4,3,2,1]
    Expected Output:
    Reversed Array:
    1 2 3 4 5
         */
            int[] numberr = {5, 4, 3, 2, 1};
            reverseArray(numberr);
            System.out.println("Reversed Array:");
            for (int ig = 0; ig < numberr.length; ig++) {
                System.out.print(numberr[ig] + " ");
            }
    /*
        5. Write a menu driven Java program with following option:
     1. Accept elements of an array
     2. Display elements of an array
     3. Search the element within array
     4. Sort the array
     5.To Stop the size of the array should be entered by the user.
     */
            System.out.println("Enter size of array:");
            int sizee = sc.nextInt();
            int[] arr = new int[sizee];
            int choice = 0;
            while (choice != 5) {
                System.out.println("\n1- Accept elements");
                System.out.println("2- Display elements");
                System.out.println("3- Search element");
                System.out.println("4- Sort array");
                System.out.println("5- Stop");
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                switch (choice) {
                    case 1:
                        for (int iy = 0; iy < sizee; iy++) {
                            System.out.print("Enter number " + (iy + 1) + ": ");
                            arr[iy] = sc.nextInt();
                        }
                        break;

                    case 2:

                        for (int io = 0; io < sizee; io++) {
                            System.out.print(arr[io] + " ");
                        }
                        System.out.println();
                        break;
                    case 3:
                        System.out.print("Enter number to search: ");
                        int sarch = sc.nextInt();
                        boolean found = false;
                        for (int iw = 0; iw < sizee; iw++) {
                            if (arr[iw] == sarch) {
                                found = true;
                            }
                        }
                        if (found) {
                            System.out.println("Element found");
                        } else {
                            System.out.println("Element not found");
                        }
                        break;

                    case 4:
                        for (int ih = 0; i < sizee - 1; i++) {
                            for (int j = ih + 1; j < sizee; j++) {

                                if (arr[ih] > arr[j]) {
                                    int temp = arr[ih];
                                    arr[ih] = arr[j];
                                    arr[j] = temp;
                                }
                            }
                        }

                        System.out.println("Array sorted");
                        break;
                    case 5:
                        System.out.println(" stop ");
                        break;
                    case 6:
                        System.out.println("Enter size of array:");


                        int[] arry = new int[sizee];

                    default:
                        System.out.println("Invalid choice");
                }
            }

        /*
       6. Create a method that generates a random number within a given range. Allow the user to
        specify the range and call the method to display random numbers.
         Hint: use Random class
         Sample Output:
        Enter the minimum value of the range: 10
        Enter the maximum value of the range: 100
        Enter the number of random numbers to generate: 5 Random
        numbers within the specified range:
        71 - 98 - 96 - 71 - 71
         */
            System.out.println("Enter the minimum value of the range:");
            int min = sc.nextInt();
            System.out.println("Enter the maximum value of the range:");
            int maax = sc.nextInt();
            System.out.println("Enter the number of random numbers to generate:");
            int countt = sc.nextInt();
            System.out.println("Random numbers within the specified range:");
            for (int iv = 0; iv < countt; iv++) {
                int result = randomNumber(min, maax);
                System.out.print(result);
                if (iv < countt - 1) {
                    System.out.print(" - ");
                }
            }
        /*
        7. Write a program that checks the strength of a password.
         Create a method that evaluates a
    password based on criteria like length,
     inclusion of special characters, and
    uppercase/lowercase letters.  - - -
    We have three methods: checkLength, checkSpecialCharacters, and
    checkUpperCaseLowerCase, each of which assigns a score based on specific
     criteria.
    The totalScore is calculated by adding the scores from these methods.
    Classify the password as strong (8 or more), moderately strong (5 or more),
     or weak
    based on the totalScore. -
    The criteria for scoring:
    • Length: 0-5 characters (0 points), 6-7 characters (2 points),
    8 or more characters
    (3 points).
    • Special characters: Absence (0 points), Presence (2 points).
    • Uppercase and lowercase letters: Absence of both (0 points), presence of both (3
    points).
    Example:
    Enter a password: 3456 Expected Output:
    Password is weak.
         */
            System.out.print("Enter password: ");
            String password = sc.nextLine();
            int totalScore = checkLength(password)
                    + checkSpecialCharacters(password)
                    + checkUpperCaseLowerCase(password);
            System.out.println("Score: " + totalScore);
            if (totalScore >= 8) {
                System.out.println("Strong Password");
            } else if (totalScore >= 5) {
                System.out.println("Moderately Strong Password");
            } else {
                System.out.println("Weak Password");
            }

        /*
        8. Create a method that generates the Fibonacci sequence up to a specified
         number of terms.
         Hint: The Fibonacci sequence is a mathematical sequence of numbers
         that starts with 0 and 1,
         and each subsequent number in the sequence is the sum of
          the two preceding ones.

         Example:
         Enter the number of Fibonacci terms to generate: 10
         Expected Output:
         Fibonacci sequence with 10 terms:
         0 1 1 2 3 5 8 13 21 34
         */
            System.out.print("Enter the number of Fibonacci terms to generate: ");
            int n = sc.nextInt();

            fibonacci(n);


        }

    }

    /*
      ***************************
      *           ALL           *
      *         Methods         *
      ***************************

     */

                      /*Methods- Q.َ4*/

    public static void reverseArray(int[] number) {
        int start = 0;
        int end = number.length - 1;
        while (start < end) {
            int temp = number[start];
            number[start] = number[end];
            number[end] = temp;
            start++;
            end--;
        }
    }
    /*Methods- Q.َ6*/
    public static int randomNumber(int min, int max) {
        Random random = new Random();
        int number = random.nextInt(max - min + 1) + min;
        return number;
    }
    /*Methods- Q.َ7*/
    static int checkLength(String password) {
        if (password.length() <= 5) {
            return 0;
        } else if (password.length() <= 7) {
            return 2;
        } else {
            return 3;
        }
    }
    static int checkSpecialCharacters(String password) {
        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            if (!Character.isLetterOrDigit(ch)) {
                return 2;
            }
        }
        return 0;
    }
    static int checkUpperCaseLowerCase(String password) {
        boolean upper = false;
        boolean lower = false;
        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            if (Character.isUpperCase(ch)) {
                upper = true;
            }
            if (Character.isLowerCase(ch)) {
                lower = true;
            }
        }
        if (upper && lower) {
            return 3;
        }
        return 0;
    }
    /*Methods- Q.َ8*/
    public static void fibonacci(int n) {
        int first = 0;
        int second = 1;
        for (int i = 0; i < n; i++) {
            System.out.print(first + " ");
            int next = first + second;
            first = second;
            second = next;
        }
    }
    }





