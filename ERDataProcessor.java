/*
 * This Class is part of the currency-converter task
 * It processes exchange-rate data,
 * calculates the average rate,
 * performs currency conversions
 */

public class ERDataProcessor {
	
	/**
	 * Stores the exchange rate data read from the file
	 * & the calculated average exchange rate used for conversions.
	 */
	
	private double[] data = new double[0];
	private double averageRate = 0.0d; 
	
	/**
	 * Converts the supplied String data into an array of doubles
	 * Calculates the average exchange rate
	 * 
	 * @param data the exchange rate data separated by \r characters
	 */
	
	public void process(String data) {
		double sum = 0.0d; 
		
		//Split the file contents wherever a carriage return occurs
		String[] splitData = data.split("\r"); 
		
		//Create an array with enough space for all exchange rates
		double[] exchangeRates = new double[splitData.length];
		
		//Convert each String value into a double
		//so it can be stored & used in calculations
		for (int i = 0; i < splitData.length; i++) { 
			
			double number = Double.parseDouble(splitData[i]); 
			
			//Store the converted exchange rate in the array
			exchangeRates[i] = number; 
			
			//Add the current exchange rate to the running total
			sum += number; 
		} 
		
		//Store the completed exchange rate array for accessing later by other methods
		this.data = exchangeRates;
		
		//Calculates and stores the average exchange rate
		this.averageRate = sum / splitData.length; 
	}
	
	/**
	 * Converts pounds sterling to dollars
	 * 
	 * @param p the number of pounds
	 * @return the equivalent number of dollars
	 */
	
	public double poundToDollar(double p) {
		return p * this.averageRate;
	}
	
	/**
	 * Converts dollars to pounds sterling
	 * 
	 * @param d the number of dollars
	 * @return the equivalent number of pounds
	 */
	
	public double dollarToPound(double d) {
		return d / this.averageRate;
	}
	
	
	/**
	 * Returns the processed exchange-rate data.
	 *
	 * @return the array of exchange rates.
	 */
	public double[] getData() {
		return this.data;
	}
	
	/**
	 * Replaces the stored exchange-rate data.
	 *
	 * @param data the new exchange-rate array.
	 */
	public void setData(double[] data) {
		  this.data = data; 
	}
	
	/**
	 * Returns the calculated average exchange rate.
	 *
	 * @return the average exchange rate.
	 */
	public double getAverageRate() {
		return this.averageRate; 
	}
	
	/**
	 * Updates the stored average exchange rate.
	 *
	 * @param averageRate the new average exchange rate.
	 */
	public void setAverageRate(double averageRate) {
		this.averageRate = averageRate;
	}	
}