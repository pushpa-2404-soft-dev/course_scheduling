package com.course_scheduling.backend;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import com.course_scheduling.backend.config.ApplicationConfig;
import com.course_scheduling.backend.constants.Constants;
import com.course_scheduling.backend.utility.CommandInvoker;

/**
 * Entry point of the course_scheduling Course Scheduling application.
 * 
 * This class is responsible for: - Reading the input file - Initializing repositories, services and
 * commands - Registering commands into the CommandInvoker - Executing commands line by line
 */
public class App {
	/**
	 * Main method used to execute the application. Reads commands from the input file.
	 *
	 * @param args command line arguments containing input file path
	 */
	public static void main(String[] args) {

		if (args.length != 1) {
			System.out.println(Constants.INPUT_DATA_ERROR);
			return;
		}
		try {
			String inputFile = args[0];
			List<String> file_commands = Files.readAllLines(Paths.get(inputFile));
			new App().run(file_commands);
		} catch (IOException e) {
			System.out.println(Constants.INPUT_DATA_ERROR);
		}
	}

	/**
	 * Executes the commands sequentially.
	 *
	 * @param commands list of commands from input file
	 */
	public void run(List<String> commands) {

		CommandInvoker commandInvoker = new ApplicationConfig().buildCommandInvoker();

		for (String command : commands) {
			try {
				commandInvoker.invoke(command);
			} catch (Exception e) {
				System.out.println(Constants.INPUT_DATA_ERROR);
			}
		}
	}
}
