import java.io.File;
import java.util.Scanner;
import java.util.ArrayList;
import java.io.IOException;

public class ReadFiles {

    public static void printFirstRecord(String filename) throws IOException {

        // Scanner s = new Scanner(System.in);
        // System.out.print("Enter a name and a score");

        Scanner s = new Scanner(new File(filename));

        String name = s.next();
        int score = s.nextInt();

        System.out.println(name + " scored a " + score);

        s.close();
    }


    public static void printAllLines(String filename) throws IOException {
        Scanner s = new Scanner(new File(filename));
        // loop over all the lines; 
        while (s.hasNext()) {
            System.out.println(s.nextLine());
            //if i wanted to print all tokens, i'd use s.next()
        }
        s.close();
    }

     /* ===== CHECKPOINT 1: Searching a File =====
     * CHALLENGE:
     * Write fileContains(String filename, String target) that returns true if target
     * appears as a word anywhere in the file.
     * Example: lorem.txt, "dolor"  ->  true      lorem.txt, "cat"  ->  false
     * Tools:   hasNext(), next(), .equals(), boolean flag, close()
     * (Where can you put close() if you return as soon as you find it?)
     */

     public static boolean fileContains(String filename, String target) throws IOException {
        Scanner s = new Scanner(new File(filename));
        boolean found = false;

        while (s.hasNext()) {
            if (s.next().equals(target)) {
                found = true;
            } 
        }
        s.close();
        System.out.println(found);
        return found;
    }

        // count all the lines. we'll use an accumulator. nextLine() will be needed inside the loop

        public static int countLines(String filename) throws IOException {
            Scanner s = new Scanner(new File(filename));
            int count = 0; 

            while (s.hasNext()) {
                s.nextLine(); // reads the line and moves the cursor
                count++;
            }
            s.close();
            System.out.println(count);
            return count;
        }

        public static int countTokens(String filename) throws IOException {
            Scanner s = new Scanner(new File(filename));
            int count = 0; 

            while (s.hasNext()) {
                s.next(); // reads one token at a time, and move the cursor.
                count++;
            }
            s.close();
            System.out.println(count);
            return count;
        }

        public static int countTokensLongerThan(String filename, int minLength) throws IOException {
            Scanner s = new Scanner(new File(filename));
            int count = 0; 

            while (s.hasNext()) {
                String token = s.next(); // store the next token here, not just read it.
                if (token.length() > minLength) count++; // check to see if its length is greater than the minLength, then add 1 to count
            }
            s.close();
            System.out.println(count);
            return count;
        }


  /* ===== CHECKPOINT 2: Max Tracking =====
     * CHALLENGE:
     * Write topStudent(String filename) that returns the NAME of the highest score.
     * Example: [Ada 92, Grace 88, Alan 75, Katherine 97]  ->  "Katherine"
     * Tools:   next(), nextInt(), max tracking, a variable to remember the best name
     * 
     * HINTS: What is the return type you want? 
     * Store name and score in separate variables.
     * check to see if score is greater than current max score. if it is, up date the current max score.
     * also update a name variable, to store the current name of the student with the best score
     * after the while loop, return only the name
    */

  // ----- SAMPLE SOLUTION -----
    public static String topStudent(String filename) throws IOException {
        Scanner s = new Scanner(new File(filename));
        String best = "";
        int max = Integer.MIN_VALUE;    // any real score beats this
        while (s.hasNext()) {
            
            String name = s.next();
            int score = s.nextInt();

            if (score > max) {
                max = score;
                best = name;            // update both together
            }

        }
        s.close();
        return best;
    }

    public static void printRecords(String filename) throws IOException {
        Scanner s = new Scanner(new File(filename));

        while (s.hasNext()) {
            String line = s.nextLine(); // store the whole line as ONE String: "Ada 92"
            String[] parts = line.split(" "); // split at each space {"Ada", "92"}

            String name = parts[0];
            int score = Integer.parseInt(parts[1]); //we need to parse it as an integer
            System.out.println(name + " -> " + (score + 3) + " with curve"); 
        }
        s.close();
    }

    // read the file ONCE into an ArrayList; work with the list after that
    // return an ArrayList of all the scores
    public static ArrayList<Integer> readScores(String filename) throws IOException{

            Scanner s = new Scanner(new File(filename));
            // create empty arraylist
            ArrayList<Integer> scores = new ArrayList<Integer>();

            while (s.hasNext()){
                s.next(); //moves my scanner pointer, does not save it, skip the name
                scores.add(s.nextInt());//add scores to array list
            }
            s.close();
            System.out.println(scores);
            return scores;
    }

    // create helper function to average the scores in an arraylist
    public static double averageScore(ArrayList<Integer> scores) {
        int sum = 0;

        for (int score : scores) {
            sum += score;
        }
        System.out.println((double) sum / scores.size());
        return (double) sum / scores.size();
    }

     /* ===== CHECKPOINT 3: File to Filtered List =====
     * CHALLENGE:
     * Write passing(String filename, int cutoff) that RETURNS A NEW ArrayList containing every
     * name with a score >= cutoff.
     * Example: grades.txt, 90  ->  [Ada, Katherine]
     * Tools:   hasNext(), next(), nextInt(), building a new list with add(obj)
     */

     public static ArrayList<String> passing(String filename, int cutoff) throws IOException {

        Scanner s = new Scanner(new File(filename));
        ArrayList<String> passingStudents = new ArrayList<>();
        while (s.hasNext()) {
            String name = s.next();
            int score = s.nextInt();
            
            if (score >= cutoff) {
                passingStudents.add(name);
            }
        }
        s.close();
        System.out.println(passingStudents);
        return passingStudents;
     }

// Your Task
// Write receiptTotal(String filename) that a) prints each item's line cost and b) prints and returns the total (as a double) for the whole receipt.
// Example output:
// arduino_uno: 27.5
// breadboard: 18.75
// jumper_wires: 15.5
// servo_motor: 38.0
// Prints and returns: 454.0 
// Tools
// hasNext(), nextLine(), split(" "), Double.parseDouble(), Integer.parseInt(), an accumulator, close()

// The File
// microcenter_receipt.txt holds one item per line: name, price, quantity. The first four lines:
// arduino_uno 27.50 1
// breadboard 6.25 3
// jumper_wires 7.75 2
// servo_motor 9.50 4
// ...  (30 items in all)
// Multi-word names use underscores, so every line splits into exactly three pieces.
// Hints
// There are two ways to solve it: read each line with nextLine() and index into split(" "), or read each token directly with next(), nextDouble(), and nextInt() inside the hasNext() loop.
// Open a Scanner on the file; set total = 0.0
// Loop while the file has another line:
// Read the line and split it at spaces
// The name is piece 0
// Parse piece 1 as a double for the price
// Parse piece 2 as an int for the quantity
// cost = price * quantity
// Print the name and the cost
// Add the cost to total
// close() the Scanner
// Return total

// Armaan Singh and Dilshan Singh Challenge 4

    public static double receiptTotal(String filename) throws IOException {
        Scanner s = new Scanner(new File(filename));
        double total = 0.0;

        while (s.hasNext()) {
            String line = s.nextLine();
            String[] parts = line.split(" ");

            String name = parts[0];
            double price = Double.parseDouble(parts[1]);
            int quantity = Integer.parseInt(parts[2]);

            double cost = price * quantity;
            System.out.println(name + ": " + cost);
            total += cost;
        }
        s.close();
        System.out.println("Total: " + total);
        return total;
    }
// Your Task

// Write deadParts(String filename, String category). It reads the file one part at a time (name, category, works) and:
// a) prints each part as name [category] OK if works is true, or name [category] DEAD if works is false
// b) adds the name of every part whose category equals() the category given and that doesn't work to an ArrayList<String>
// c) prints and returns that ArrayList
// Example output: deadParts("bench_test.txt", "motor")
// servo_motor [motor] OK
// piezo_buzzer [sound] DEAD
// vibration_motor [motor] DEAD
// neopixel_strip [light] OK
// ...  (all 30 parts)
// Prints and returns: [vibration_motor, solenoid]
// Tools
// hasNext(), next(), nextBoolean(), equals(), ArrayList, add(), close()
// The File
// bench_test.txt holds one part per line: name, category, works. The first four lines:
// servo_motor motor true
// piezo_buzzer sound false
// vibration_motor motor false
// neopixel_strip light true
// ...  (30 parts in all)
// works is always true or false, so nextBoolean() can read it directly.


 // Armaan Singh and Dilshan Singh Challenge 5

    public static ArrayList<String> deadParts(String filename, String category) throws IOException {
        Scanner s = new Scanner(new File(filename));
        ArrayList<String> deadPartsList = new ArrayList<>();

        while (s.hasNext()) {
            String name = s.next();
            String partCategory = s.next();
            boolean works = s.nextBoolean();

            if (works) {
                System.out.println(name + " [" + partCategory + "] OK");
            } else {
                System.out.println(name + " [" + partCategory + "] DEAD");
                if (partCategory.equals(category)) {
                    deadPartsList.add(name);
                }
            }
        }
        s.close();
        System.out.println(deadPartsList);
        return deadPartsList;
    }
}
        
