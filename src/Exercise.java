public class Exercise {
 public static void main(String[] args) {
        // 1. Create an Array
        int[] numbers = {1,2,3,4,5};
 
        // 2. Access and Print
        System.out.println("First element: " + numbers[0]);
        System.out.println("Last element: " + numbers[numbers.length - 1]); 
 
        // 3. Reverse Order
        System.out.println("Elements in reverse order: ");
        for (int i = numbers.length - 1; i >= 0; i--) {
            System.out.println(numbers[i]);
        }
        
        // 4. Bonus: Element Count
        System.out.println("Total elements in the array: " + numbers.length);
    }
}