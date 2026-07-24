/**
 * Test program for the ERDataProcessor and ERFReader classes
 * 
 * This file tests reads an exchange rate file,
 * Calculates the average exchange rate,
 * Converts pounds to dollars and vice versa,
 * Displays the results.
 * 
 * @author seand
 */

public class ERDataProcessorTest {
	
    /**
     * Main entry point for the test program.
     *
     * @param args command-line arguments, which are not used in this program.
     */
    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println(" Currency Converter Test Program");
        System.out.println("========================================");

        // Location of the exchange-rate file.
        String filePath = 
        		"C:\\Users\\seand\\OneDrive\\Coding\\University Portfolio\\"
        		+ "CIS1112 Eclipse - Challenge Tasks\\Week_03\\Task_03\\example.cf";

        /*
         * Creates an ERFReader object.
         * Opens the file & returns contents as a String.
         */
        ERFReader reader = new ERFReader();

        System.out.println("\nTest 1: Reading exchange-rate file...");
        
        /*
         * Calls the getContents() method,
         * stores the returned file contents,
         * contains all exchange rates separated by carriage-return characters.
         */
        String fileContents = reader.getContents(filePath);

        if (fileContents == null) {
            System.out.println("FAILED - Unable to read file.");
            return;
        }

        System.out.println("PASSED");
        System.out.println("\nFile Contents:");
        System.out.println(fileContents);

        /*
         * Create an ERDataProcessor object.
         *
         * Converts the file contents into numbers,
         * calculates the average rate and performs currency conversions.
         */
        ERDataProcessor processor = new ERDataProcessor();

        System.out.println("----------------------------------------");
        System.out.println("Test 2: Processing exchange-rate data");
        System.out.println("----------------------------------------");

        /*
         * Passes the String returned by ERFReader into process(),
         * performs average exchange rate calculation.
         */
        processor.process(fileContents);

        System.out.println("Average Exchange Rate:");
        System.out.println(processor.getAverageRate());

        System.out.println("----------------------------------------");
        System.out.println("Test 3: Pound to Dollar Conversion");
        System.out.println("----------------------------------------");
        
        //Amount in pounds to be converted
        double pounds = 100.00;
        
        //calculates the expected and actual exchange rate values
        double expectedDollar = pounds * processor.getAverageRate();
        double actualDollar = processor.poundToDollar(pounds);

        System.out.println("Input: £" + pounds);
        System.out.println("Expected: $" + expectedDollar);
        System.out.println("Actual: $" + actualDollar);

        //Compares the exchange rate values to see if they match
        if (expectedDollar == actualDollar) {
            System.out.println("PASSED");
        } else {
            System.out.println("FAILED");
        }

        System.out.println("----------------------------------------");
        System.out.println("Test 4: Dollar to Pound Conversion");
        System.out.println("----------------------------------------");

        //Amount in dollars to be converted
        double dollars = 100.00;
        
        //calculates the expected and actual exchange rate values
        double expectedPound = dollars / processor.getAverageRate();
        double actualPound = processor.dollarToPound(dollars);

        System.out.println("Input: $" + dollars);
        System.out.println("Expected: £" + expectedPound);
        System.out.println("Actual: £" + actualPound);

        //Compares the exchange rate values to see if they match
        if (expectedPound == actualPound) {
            System.out.println("PASSED");
        } else {
            System.out.println("FAILED");
        }

        System.out.println("----------------------------------------");
        System.out.println("Test 5: Getter Methods");
        System.out.println("----------------------------------------");

     
         //Displays the average value stored inside ERDataProcessor.
        System.out.println("Average Rate = " + processor.getAverageRate());
      
        //returns array of exchange rate values created inside the process() method
        double[] rates = processor.getData();
        System.out.println("Exchange Rates:");

        //Loops through the array and display every stored rate.
        for (int i = 0; i < rates.length; i++) {
            System.out.println("Rate " + (i + 1) + ": " + rates[i]);
        }

        System.out.println("\n========================================");
        System.out.println("All tests complete.");
        System.out.println("========================================");
    }
}