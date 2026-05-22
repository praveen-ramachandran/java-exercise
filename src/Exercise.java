

/*
totalTime =?
coffeeServingCapacity = 7
// Time logic
// 1 second - move forward | 3 seconds to fill a coffee |30 seconds for refill | Atebdabt will go back row 1 - 1 sec
// refill if capacity < 1 && pointer != n
// O(n)
 */
public class Exercise {
    public static void main(String[] args) {
        // Original problem
        int n = 30; // 1 - 31
       int[] i = {3, 4, 5, 7, 10, 13, 18, 20, 24, 25};
       int totalTime = calculateTimeForServing(n,i,7);
       System.out.println(" Time taken -> "+totalTime+" seconds");

       // Testing with a smaller subset for testing
        int n2 = 30; // 1 - 31
        int[] i2 = {2,4,5};
        int totalTime2 = calculateTimeForServing(n2,i2,7);
        System.out.println(" Time taken -> "+totalTime2+" seconds");

    }

    private static int calculateTimeForServing( int numberOfrows,int[] passangers,int capacity){
        int N = numberOfrows;
        int totalTime = 0;
        int currentRow = 1;
        int coffeeServingCapacity = capacity;
        for(int passangerRow : passangers){
            totalTime += (passangerRow - currentRow);
            totalTime += 3;
            coffeeServingCapacity --;
            currentRow = passangerRow;

            if(coffeeServingCapacity < 1 && currentRow != N){
                coffeeServingCapacity = capacity;
                totalTime += 30;
            }
        }
        totalTime += (currentRow - 1);

        return totalTime;
    }
}
