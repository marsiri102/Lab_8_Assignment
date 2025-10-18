import java.util.Scanner;

public class PrimeLinkedListApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter n (less than 1,000,000): ");
        int n = scanner.nextInt();


        if (n >= 1000000 || n < 0) { //If true will send prompt
            System.out.println("Please enter a number between 0 and 999,999."); //prompt
            return; //Will exit if wrong input
        }

        SinglyLinkedList primeList = new SinglyLinkedList();
        SinglyLinkedList primesWith3List = new SinglyLinkedList();

        // Generate primes and add to primeList
        boolean[] isPrime = generatePrime(n);
        for (int i = 2; i <= n; i++) { // i = 2 because 0 and 1 are not prime
            if (isPrime[i]) {
                primeList.add(i); // puts i into a list of prime numbers
            }
        }

        // Move primes containing the digit 3 into the prime list
        Element present = primeList.getHead();
        while (present != null) {
            if (containsDigit3(present.info)) { //Looking for digit 3
                primesWith3List.add(present.info); //if a digit of 3 is found will be added to the info
            }
            present = present.next;
        }

        // Sum of primes with a digit of 3
        int sum = 0; //holder
        present = primesWith3List.getHead(); //changing present value
        while (present != null) {
            sum += present.info; //adding all primes with digit of 3
            present = present.next; //updating present value
        }

        System.out.println("Sum of prime numbers with a digit of 3 between 0 and " + n + " is: " + sum); //outputting the sum between 0 and n
    }

    private static boolean[] generatePrime(int n) {
        boolean[] prime = new boolean[n + 1]; //array that verifies the prime numbers from 0 to n.

        for (int i = 2; i <= n; i++) { //Make numbers from 2 to n marked as true
            prime[i] = true;
        }

        for (int j = 2; j * j <= n; j++) { //Make number from 2 to n marked as false
            if (prime[j]) {
                for (int i = j * j; i <= n; i += j) {
                    prime[i] = false;
                }
            }
        }
        return prime;
    }

    // Checks if the number contains a digit of 3
    private static boolean containsDigit3(int num) {
        while (num > 0) {
            if (num % 10 == 3) return true; //verify the digit 3 is in the number
            num /= 10; //divides num by 10
        }
        return false;
    }
}
