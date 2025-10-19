import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Scanner;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);



/*
1.Write a Java program to test if the first and the last element of an array of integers are same. The length of the array must be greater than or equal to 2 Test Data:
array = 50, -20, 0, 30, 40, 60, 10
 */


        int numbers[] = new int[5];

        //count of array  2
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Enter a number");
            numbers[i] = input.nextInt();

        }
        if (numbers[0] == numbers[numbers.length - 1]) {
            System.out.println(" True");
        } else {
            System.out.println("false");
        }
/*
Write a Java program to find the numbers greater than the average of the numbers of a given array.
Original Array:
[1, 4, 17, 7, 25, 3, 100]
 */
        int numbers2[] = {1, 4, 17, 7, 25, 3, 100};
        int sum_of_numbers = 0;
        int avg;

        for (int i = 0; i < numbers2.length; i++) {
            sum_of_numbers = sum_of_numbers + numbers2[i];
        }
        System.out.println("sum of numbers " + sum_of_numbers);
        avg = sum_of_numbers / 7;
        System.out.println("The average of the said array is: " + avg);
        System.out.print("greater than the average are:");
        for (int i = 0; i < numbers2.length; i++) {
            if (numbers2[i] > avg) {
                System.out.print(numbers2[i] + " ");
            }
        }


        /*
        Write a Java program to get the larger value between first and last element of an array of integers.
            Original Array:
            [20, 30, 40]   //20



         */
        System.out.println("");
        int large[] = {20, 30, 40};
        int max1 = large[0]; //20

        if (large[large.length - 1] > max1) {
            System.out.println("Larger value between first and last element: " + large[large.length - 1]);
        } else if (large[large.length - 1] < max1) {
            System.out.println("Larger value between first and last element: " + max1);
        } else {
            System.out.println(" value between first and last element is equal : " + max1);
        }







       /*
       Write a Java program to swap the first and last elements of an array and create a new array.
        Original Array:
            [20, 30, 40]
        */
        ArrayList<Integer> swap = new ArrayList<>();

        swap.add(20);
        swap.add(30);
        swap.add(40);
        swap.set(0, 40);
        swap.set(2, 20);
        System.out.println("New array after swapping the first and last elements: " + swap);




        /*
        Write a program that places the odd elements of an array before the even elements.
        Original Array:
        [2,3,40,1,5,9,4,10,7]
        Sample Output:
        [3,1,5,9,7,2,40,4,10]
         */
        int all_numss[] = {2, 3, 40, 1, 5, 9, 4, 10, 7};
        ArrayList<Integer> odds_before = new ArrayList<>();
        for (int i = 0; i < all_numss.length; i++) {
            if (all_numss[i] % 2 != 0) {
                odds_before.add(all_numss[i]);
            }

        }
        for (int i = 0; i < all_numss.length; i++) {
            if (all_numss[i] % 2 == 0) {
                odds_before.add(all_numss[i]);

            }


        }
        System.out.println(odds_before);




        /*
        6. Write a program that test the equality of two arrays.
          [2,3,6,6,4] [2,3,6,6,4]
         */

        ArrayList <Integer> vov1 = new ArrayList<>();
        ArrayList <Integer> vov2 = new ArrayList<>();
        vov1.add(2);
        vov1.add(3);
        vov1.add(6);
        vov1.add(6);
        vov1.add(4);

        vov2.add(2);
        vov2.add(3);
        vov2.add(6);
        vov2.add(6);
        vov2.add(4);

        System.out.println(vov1);
        System.out.println(vov2);

        if (vov1.equals(vov2)){
                System.out.println("Sample Output: true");
        }
        else{
            System.out.println("Sample Output: False");
        }


    }
}




