//import java.lang.reflect.Array;
import java.util.Arrays;

//Merge sort demo taken from my 214 class
//all thats left to do is come up with a scenario for this
public class Main {
    public static void main(String[] args) {
//        int [] data = {100, 90, 80, 70, 60, 50, 40, 30, 20, 10};
        int [] data = {100, 90, 80, 70, 60, 50, 40, 30, 20, 10};
//        System.out.println(Arrays.toString(data));
        MergeSort(data, 0, data.length-1);
    }

    public static void MergeSort(int [] A, int low, int high) {
        System.out.println(Arrays.toString(A));
        System.out.println("Low: " + low);
        System.out.println("High: " + high);
        System.out.println("---------------------------");
        if (low < high) {
            int mid = (low+high)/2;
            MergeSort(A, low, mid);
            MergeSort(A, mid+1, high);
            Merge (A, low, mid, high);
        }
    }
    public static void Merge (int [] A, int low, int mid, int high) {
        // How to get two sorted lists from the array using the low, mid and high indices

        // Prepare list A
        // Consider scenarios to merge two lists of size 2
        int [] m = new int[((low+high)/2) + 1];
        int [] n = new int[((low+high)/2) + 1];

        // How to copy array elements?
        
        int j = 0;
        for (int i = low; i<= mid; i++){
            m[j++] = A[i];
        }

        // Prepare list B
    }
}