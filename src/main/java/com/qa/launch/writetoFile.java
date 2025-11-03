package com.qa.launch;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.*;
import java.util.ArrayList;
import java.util.List;

public class writetoFile {
	
	public void writetotxtFile(ArrayList<String> stringList) throws IOException {
		
	FileWriter fileWriter = new FileWriter("output.txt");
	BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
	
	for (String text : stringList) {

			bufferedWriter.write(text);
			bufferedWriter.newLine();
	}

	bufferedWriter.close();
}

}