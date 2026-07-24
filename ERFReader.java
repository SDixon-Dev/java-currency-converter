/*
 * This Class is part of the currency-converter task
 * It reads exchange rate values from a specified file,
 * returns the complete file contents as a single string,
 * preserves each carriage return character (\r).
 *
 */

import java.io.BufferedReader; 
import java.io.FileReader;
import java.io.IOException;

public class ERFReader{
	
	/**
	 * Reads the contents of the file at the specified path
	 * 
	 * @param path the location of the exchange rate file
	 * @return the complete file contents, with each line separated by \r
	 */
	
	public String getContents(String path) { 
		
		// Stores the complete contents of the file as it is being read.
		String contents ="";
		
		// Stores the current line being read from the file.
		String line = ""; 
		
		try {
			
			// Opens a stream that allows the text file to be read one line at a time.
			BufferedReader in = new BufferedReader(new FileReader(path));  
			
			// Continue reading until the end of the file is reached.
			while ((line = in.readLine()) !=null) {
				
                /* Add the current line to the overall file contents,
                * followed by a carriage return to preserve the original format.
				*/
				contents = contents + line + "\r";
			}
			
			// Close the file once reading has finished to free system resources.
			in.close();
		}
		
			// Handles any errors that occur while opening or reading the file.
	        catch(IOException e){
	        	System.out.println("Could not read the file.");
	        	return null;
	    	}
		// Return the complete contents of the exchange-rate file.
		return contents;
	}
}