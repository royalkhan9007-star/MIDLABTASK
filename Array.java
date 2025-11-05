package Midlabtask1;

public class Array{

    public static void main(String[] args) {

        int[] scores = new int[10]; // max size = 10
        int n = 5; // current number of elements

        // initial scores
        scores[0] = 70;
        scores[1] = 85;
        scores[2] = 60;
        scores[3] = 95;
        scores[4] = 50;

        System.out.println("Initial Scores:");
        for(int x=0; x<n; x++){
            System.out.println(scores[x]);

        }


        // task 1:part 2
        for (int i = n; i > 2; i--) {
            scores[i] = scores[i - 1];
        }
        scores[2] = 90;
        n++;

        System.out.println("After inserting 90 at index 2:");
        for(int x=0; x<n; x++){
            System.out.println(scores[x]);

        }


        // task 1:part 3
        for (int i = 4; i < n - 1; i++) {
            scores[i] = scores[i + 1];
        }
        n--;

        System.out.println("After deleting index 4:");
        for(int x=0; x<n; x++){
            System.out.println(scores[x]);

        }

        // task 1: part 4
        scores[n] = 100;
        n++;

        System.out.println("After inserting 100 at end:");
        for(int x=0; x<n; x++){
            System.out.println(scores[x]);

        }

        //task 1: part 5
        int highest = scores[0];
        int lowest = scores[0];

        for (int i = 0; i < n; i++) {
            if (scores[i] > highest) {
                highest = scores[i];
            }
            if (scores[i] < lowest) {
                lowest = scores[i];
            }
        }

        System.out.println("Highest Score: " + highest);
        System.out.println("Lowest Score: " + lowest);
    }

}

