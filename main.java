//Joshua Sanchez
//Sorting Lab
//3/23/26

import java.util.Arrays;
import java.util.Scanner;

public class MyProgram
{
    public static void main(String[] args)
    {
        //Bubble sort - descending
        int[] nums = {65, 45, 34, 12, 99, 54, 39, 2, 88, 18};
        System.out.println("Array before: " + Arrays.toString(nums));
        bubbleSortDescending(nums);
        System.out.println("Array after: " + Arrays.toString(nums));
        
        //Extra - printing first and last element after sorting
        System.out.println("First number: " + nums[0]);
        System.out.println("Last number: " + nums[nums.length - 1]);
        
        //Exchange sort - ascending
        double[] doubles = {43.2, 13.6, 91.4, 23.6, 72.1};
        System.out.println("\nArray before: " + Arrays.toString(doubles));
        exchangeSortAscending(doubles);
        System.out.println("Array after: " + Arrays.toString(doubles));
        
        //Character Sort
        char[] chars = {'a', 'g', 'k', 'j', 't', 'i', 'f', 's', 'w', 'b'};
        System.out.println("\nChar array before: " + Arrays.toString(chars));
        charSort(chars);
        System.out.println("\nChar array after: " + Arrays.toString(chars));
        
        //String sort
        String[] animals = {"camel", "ant", "dog", "cat", "horse", "mule", "java", "goose"};
        System.out.println("\nAnimal list before: " + Arrays.toString(animals));
        stringsort(animals);
        System.out.println("Animal list after: " + Arrays.toString(animals));
        
        Scanner input = new Scanner(System.in);
        
        //User names and Sequential Search
        String[] friends = new String[5];
        System.out.println("\nEnter 5 friend names:");
        for(int i = 0; i < friends.length; i++){
            friends[i] = input.nextLine();
        }
        
        System.out.println("Before sorting: " + Arrays.toString(friends));
        stringsort(friends);
        System.out.println("After sorting: " + Arrays.toString(friends));
        
        int index = sequentialSearch(friends, "Oscar");
        if(index != -1){
            System.out.println("Oscar found at index: " + index);
        }
        else{
            System.out.println("Oscar not found.");
        }
        
        //Computer Terms + Binary Search
        String[] terms = new String[10];
        System.out.println("\nEnter 10 computer terms: ");
        for(int i = 0; i < terms.length; i++){
            terms[i] = input.nextLine();
        }
        
        System.out.println("Before sorting: " + Arrays.toString(terms));
        stringsort(terms);
        System.out.println("After sorting: " + Arrays.toString(terms));
        
        int result = binarySearch(terms, "mouse");
        if(result != -1){
            System.out.println("Mouse found at index: " + result);
        }
        else{
            System.out.println("Mouse not found");
        }
}

//Bubble sort descending
public static void bubbleSortDescending(int[] arr){
    for(int i = 0; i < arr.length - 1; i++){
        for(int j = 0; j < arr.length - 1 - i; j++){
            if(arr[j] < arr[j + 1]){
                int temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
            }
        }
    }
}

//Exchange Sort Ascending
public static void exchangeSortAscending(double[] arr){
    for(int i = 0; i < arr.length - 1; i++){
        for(int j = i + 1; j < arr.length; j++){
            if(arr[i] > arr[j]){
                double temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
    }
}

//Character sort
public static void charSort(char[] arr){
    for(int i = 0; i < arr.length - 1; i++){
        for(int j = 0; j < arr.length - 1 - i; j++){
            if(arr[j] > arr[j + 1]){
                char temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
            }
        }
    }
}

//String sort
public static void stringsort(String[] arr){
    for(int i = 0; i < arr.length - 1; i++){
        for(int j = 0; j < arr.length - 1 - i; j++){
            if(arr[j].compareTo(arr[j + 1]) > 0){
                String temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
            }
        }
    }
}

//Sequential Search
public static int sequentialSearch(String[] arr, String target){
    for(int i = 0; i < arr.length; i++){
        if(arr[i].equalsIgnoreCase(target)){
            return i;
        }
    }
    return -1;
}

//Binary Search
public static int binarySearch(String[] arr, String target){
    int low = 0;
    int high = arr.length - 1;
    
    while(low <= high){
        int mid = (low + high) / 2;
        int comparison = arr[mid].compareToIgnoreCase(target);
        
        if(comparison == 0){
            return mid;
        }
        else if(comparison < 0){
            low = mid + 1;
        }
        else{
            high = mid - 1;
        }
    }
    
    return -1;
}
}
