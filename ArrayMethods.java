import java.util.Arrays;

/**
 * Lab 7 - ArrayMethods class.
 * Has an int array and a bunch of methods that do things with it
 * like counting, adding up, averaging and finding the biggest value.
 *
 * @author Noelle Dang, ndang006@student.sdccd.edu
 * @version 1.0
 */
public class ArrayMethods {

    /** the array all the methods work on */
    private int[] myArray = {7, 8, 8, 3, 4, 9, 8, 7};

    /**
     * Counts how many values are in the array using a for each loop.
     *
     * @return number of values in the array
     */
    public int count() {
        int total = 0;
        for (int num : myArray) {
            total++;
        }
        return total;
    }

    /**
     * Adds up all the values in the array.
     *
     * @return the sum of the array
     */
    public int sum() {
        int total = 0;
        for (int num : myArray) {
            total += num;
        }
        return total;
    }

    /**
     * Finds the average of the array.
     *
     * @return the average as a double
     */
    public double average() {
        return (double) sum() / count();
    }

    /**
     * Finds the biggest value in the array.
     *
     * @return the largest number
     */
    public int findMax() {
        int max = myArray[0];
        for (int i = 1; i < myArray.length; i++) {
            if (myArray[i] > max) {
                max = myArray[i];
            }
        }
        return max;
    }

    /**
     * Finds where the biggest value is in the array.
     *
     * @return the index of the largest number
     */
    public int findIndexOfMax() {
        int maxIndex = 0;
        for (int i = 1; i < myArray.length; i++) {
            if (myArray[i] > myArray[maxIndex]) {
                maxIndex = i;
            }
        }
        return maxIndex;
    }

    /**
     * prints an int array, nicely formatted
     *
     * @param inArray int array to print
     */
    public void print(int[] inArray)
    {
        System.out.print("{");
        int i;
        // print elements before the last, separated by commas
        for (i = 0; i < inArray.length - 1; i++)
            System.out.print(inArray[i] + ", ");
        // print last element. Careful here to handle length 0
        if (inArray.length > 0)
            System.out.print(inArray[i]);
        System.out.println("}");
    }

    // ---------- Lab 7 Part 2 ----------

    /**
     * Finds the last (right most) index of a value in the array.
     * Starts at the end and moves left.
     *
     * @param key the value to look for
     * @return the index of the last match, or -1 if it isn't there
     */
    public int findLast(int key) {
        for (int i = myArray.length - 1; i >= 0; i--) {
            if (myArray[i] == key) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Finds every index where a value shows up in the array.
     * First loop counts the matches, second loop fills a new array
     * with their indexes.
     *
     * @param key the value to look for
     * @return array of indexes (length 0 if there are no matches)
     */
    public int[] findAll(int key) {
        int matches = 0;
        for (int i = 0; i < myArray.length; i++) {
            if (myArray[i] == key) {
                matches++;
            }
        }

        int[] indexes = new int[matches];
        int spot = 0;   // next open spot in indexes[]
        for (int i = 0; i < myArray.length; i++) {
            if (myArray[i] == key) {
                indexes[spot] = i;
                spot++;
            }
        }
        return indexes;
    }

    /**
     * Gets the array.
     *
     * @return myArray
     */
    public int[] getArray() {
        return myArray;
    }

    /**
     * Makes a copy of myArray using Arrays.copyOf().
     *
     * @return a new array with the same values as myArray
     */
    public int[] copyArray() {
        return Arrays.copyOf(myArray, myArray.length);
    }

    /**
     * Reverses an array by copying it backwards into a new array.
     *
     * @param inArray the array to reverse
     * @return a new array with the values in reverse order
     */
    public int[] reverseArray(int[] inArray) {
        int[] newArray = new int[inArray.length];
        for (int i = 0; i < inArray.length; i++) {
            newArray[i] = inArray[inArray.length - 1 - i];
        }
        return newArray;
    }
}
