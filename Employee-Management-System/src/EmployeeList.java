
// Shahd Dar Assi 
// ID : 1230652

import java.io.File;

import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.InputMismatchException;
import java.util.Scanner;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class EmployeeList {

	// Define a static ArrayList to store the list of Employee objects
	private static ArrayList<Employee> listEmployee = new ArrayList<>();
	// Define a static ObservableList to store the list of Employee objects for use
	// with TableView
	private static ObservableList<Employee> observableEmployeeList = FXCollections.observableArrayList();

	// Getter method for the listEmployee (ArrayList)
	public static ArrayList<Employee> getListEmployee() {
		return listEmployee;
	}

	// Getter method for the observableEmployeeList (ObservableList)
	public static ObservableList<Employee> getAllEmployees() {
		return observableEmployeeList;
	}

	public void setListEmployee(ArrayList<Employee> listEmployee) {
		// Check if the provided list is null
		if (listEmployee == null) {
			// Assign an empty list to ensure the internal list is never null
			this.listEmployee = new ArrayList<>();
		} else {
			this.listEmployee = new ArrayList<>(listEmployee);
		}
	}

	// Method to update the observableEmployeeList with the data from listEmployee
	public static void updateEmployee() {
		observableEmployeeList.setAll(listEmployee);
	}

	public static void addEmployee(Object obj) {
		// Add to ArrayList
		listEmployee.add((Employee) obj);
		// Refresh ObservableList
		observableEmployeeList.setAll(listEmployee);
	}

	public static void readFromFile(String fileName, Stage primaryStage) {
		// Create an object from the file
		File file = new File(fileName);
		if (!file.exists()) {
			AlertManager.showError("The file does not exist", primaryStage);
			return;
		}
		String fileTxT = getFileExtension(file);
		if (!fileTxT.equalsIgnoreCase("txt")) {
			AlertManager.showError("The file is not txt", primaryStage);
			return;
		}
		// Check if the file is empty by verifying its length
		if (file.length() == 0) {
			AlertManager.showError("The file is empty", primaryStage);
			return;
		}
		// Declare a Scanner object to read input
		Scanner scanner;
		// A variable indicating whether the operation completed without exceptions
		// (true if no exceptions occurred)
		boolean noExceptionOccurs = true;
		// Initialize the counter variable to keep track of the number of lines being
		// read
		int lineCount = 1;
		// Initialize the Scanner object to read from the specified file
		try {
			// Initialize the scanner to read
			scanner = new Scanner(file);
			// Loop through the lines in the file
			while (scanner.hasNext()) {
				try {
					// read the next line of the file
					String readLine = scanner.nextLine();
					// Divide the line into parts using a comm
					String[] readParts = readLine.split(",");
					// Trim each part to remove extra spaces
					for (int i = 0; i < readParts.length; i++) {
						readParts[i] = readParts[i].trim();
					}
					// Process the data based on employee type
					if (readParts[0].equalsIgnoreCase("HourlyEmployee")) {
						// Extract data elements for HourlyEmployee
						String firstName = readParts[1];
						String lastName = readParts[2];
						String dateOfBirth = readParts[3];
						String street = readParts[4];
						String city = readParts[5];
						String country = readParts[6];
						String phoneNumber = readParts[7];
						String email = readParts[8];
						String nationality = readParts[9];
						String designation = readParts[10];
						String education = readParts[11];
						Short hours = Short.parseShort(readParts[12]);
						float rate = Float.parseFloat(readParts[13]);
						String employeePhotoPath = readParts[14];
						// Validate the employee data
						if (validateEmployeeData(firstName, lastName, dateOfBirth, street, city, country, phoneNumber,
								email, primaryStage, lineCount)) {
							// Check if the employee already exists
							if (IsTheEmployeeDuplicated(firstName, lastName, dateOfBirth, street, city, country,
									phoneNumber, email)) {
								String message = "Line " + lineCount
										+ " was skipped because this employee already exists ";
								AlertManager.showInformationMessage(message, primaryStage);
								lineCount++;
								continue;
							}
							// Validate and load the employee photo
							Image employeePhoto = validateAndLoadImage(employeePhotoPath, primaryStage);
							if (employeePhoto == null) {
								String message = "Line " + lineCount
										+ "was skipped due to invalid image path required (file:image name. (png, jpg, jpeg) ";
								AlertManager.showError(message, primaryStage);
								lineCount++;
								continue;
							}
							// Create an Address object
							Address address = new Address(street, city, country);
							// Validate the work hours and rate for HourlyEmployee
							if (!HourlyEmployee.hoursIsValid(hours)) {
								String message = "Line " + lineCount + " was skipped due to Invalid hours";
								AlertManager.showError(message, primaryStage);
								lineCount++;
								continue;
							}
							if (!HourlyEmployee.rateIsValid(rate)) {
								String message = "Line " + lineCount + " was skipped due to Invalid rate";
								AlertManager.showError(message, primaryStage);
								lineCount++;
								continue;
							}
							// Create the HourlyEmployee object and add it to the list
							HourlyEmployee hourlyEmployee = new HourlyEmployee(firstName, lastName, dateOfBirth,
									address, phoneNumber, email, nationality, designation, education, employeePhoto,
									hours, rate);
							hourlyEmployee.setEmployeePhotoPath(employeePhotoPath);
							addEmployee(hourlyEmployee);
							lineCount++;
						}
					} else if (readParts[0].equalsIgnoreCase("SalariedEmployee")) {
						// Extract data elements for SalariedEmployee
						String firstName = readParts[1];
						String lastName = readParts[2];
						String dateOfBirth = readParts[3];
						String street = readParts[4];
						String city = readParts[5];
						String country = readParts[6];
						String phoneNumber = readParts[7];
						String email = readParts[8];
						String nationality = readParts[9];
						String designation = readParts[10];
						String education = readParts[11];
						double annualSalary = Double.parseDouble(readParts[12]);
						String employeePhotoPath = readParts[13];
						if (validateEmployeeData(firstName, lastName, dateOfBirth, street, city, country, phoneNumber,
								email, primaryStage, lineCount)) {

							if (IsTheEmployeeDuplicated(firstName, lastName, dateOfBirth, street, city, country,
									phoneNumber, email)) {
								String message = "Line " + lineCount
										+ " was skipped because this employee already exists ";
								AlertManager.showInformationMessage(message, primaryStage);
								lineCount++;
								continue;
							}
							Image employeePhoto = validateAndLoadImage(employeePhotoPath, primaryStage);
							if (employeePhoto == null) {
								String message = "Line " + lineCount
										+ "was skipped due to invalid image path required (file:image name. (png, jpg, jpeg) ";
								AlertManager.showError(message, primaryStage);
								lineCount++;
								continue;
							}

							Address address = new Address(country, city, street);
							if (!SalariedEmployee.annualSalaryIsValid(annualSalary)) {
								String message = "Line " + lineCount + " was skipped due to Invalid Annual Salary";
								AlertManager.showError(message, primaryStage);
								lineCount++;
								continue;
							}
							SalariedEmployee salariedEmployee = new SalariedEmployee(firstName, lastName, dateOfBirth,
									address, phoneNumber, email, nationality, designation, education, employeePhoto,
									annualSalary);
							salariedEmployee.setEmployeePhotoPath(employeePhotoPath);
							addEmployee(salariedEmployee);
							lineCount++;
						}
					} else if (readParts[0].equalsIgnoreCase("CommessionEmployee")) {
						// Extract data elements for CommessionEmployee
						String firstName = readParts[1];
						String lastName = readParts[2];
						String dateOfBirth = readParts[3];
						String street = readParts[4];
						String city = readParts[5];
						String country = readParts[6];
						String phoneNumber = readParts[7];
						String email = readParts[8];
						String nationality = readParts[9];
						String designation = readParts[10];
						String education = readParts[11];
						double soldItemsPerMonth = Double.parseDouble(readParts[12]);
						String employeePhotoPath = readParts[13];

						if (validateEmployeeData(firstName, lastName, dateOfBirth, street, city, country, phoneNumber,
								email, primaryStage, lineCount)) {
							if (IsTheEmployeeDuplicated(firstName, lastName, dateOfBirth, street, city, country,
									phoneNumber, email)) {
								String message = "Line " + lineCount
										+ " was skipped because this employee already exists ";
								AlertManager.showInformationMessage(message, primaryStage);
								lineCount++;
								continue;
							}
							if (soldItemsPerMonth < 0) {
								String message = "Line " + lineCount
										+ " was skipped due to Invalid sold Items Per Month";
								AlertManager.showError(message, primaryStage);
								lineCount++;
								continue;
							}
							Image employeePhoto = validateAndLoadImage(employeePhotoPath, primaryStage);
							if (employeePhoto == null) {
								String message = "Line " + lineCount
										+ "was skipped due to invalid image path required (file:image name. (png, jpg, jpeg) ";
								AlertManager.showError(message, primaryStage);
								lineCount++;
								continue;
							}
							Address address = new Address(country, city, street);
							CommessionEmployee commessionEmployee = new CommessionEmployee(firstName, lastName,
									dateOfBirth, address, phoneNumber, email, nationality, designation, education,
									employeePhoto, soldItemsPerMonth);
							commessionEmployee.setEmployeePhotoPath(employeePhotoPath);
							addEmployee(commessionEmployee);
							lineCount++;
						}
					} else if (readParts[0].equalsIgnoreCase("EmployeeBasedCommission")) {
						// Extract data elements for EmployeeBasedCommission
						String firstName = readParts[1];
						String lastName = readParts[2];
						String dateOfBirth = readParts[3];
						String street = readParts[4];
						String city = readParts[5];
						String country = readParts[6];
						String phoneNumber = readParts[7];
						String email = readParts[8];
						String nationality = readParts[9];
						String designation = readParts[10];
						String education = readParts[11];
						double soldItemsPerMonth = Double.parseDouble(readParts[12]);
						double basedOnSalary = Double.parseDouble(readParts[13]);
						String employeePhotoPath = readParts[14];

						if (validateEmployeeData(firstName, lastName, dateOfBirth, street, city, country, phoneNumber,
								email, primaryStage, lineCount)) {
							if (IsTheEmployeeDuplicated(firstName, lastName, dateOfBirth, street, city, country,
									phoneNumber, email)) {
								String message = "Line " + lineCount
										+ " was skipped because this employee already exists ";
								AlertManager.showInformationMessage(message, primaryStage);
								continue;
							}
							if (soldItemsPerMonth < 0 && basedOnSalary < 0) {
								String message = "Line " + lineCount
										+ " was skipped due to Invalid sold Items Per Month or based On Salary";
								AlertManager.showError(message, primaryStage);
								lineCount++;
								continue;
							}
							Image employeePhoto = validateAndLoadImage(employeePhotoPath, primaryStage);
							if (employeePhoto == null) {
								String message = "Line " + lineCount
										+ "was skipped due to invalid image path required (file:image name. (png, jpg, jpeg) ";
								AlertManager.showError(message, primaryStage);
								lineCount++;
								continue;
							}
							Address address = new Address(country, city, street);
							EmployeeBasedComession EmployeeBasedComession = new EmployeeBasedComession(firstName,
									lastName, dateOfBirth, address, phoneNumber, email, nationality, designation,
									education, employeePhoto, soldItemsPerMonth, basedOnSalary);
							EmployeeBasedComession.setEmployeePhotoPath(employeePhotoPath);
							addEmployee(EmployeeBasedComession);
							lineCount++;
						}
					} else {
						String message = "Line " + lineCount
								+ " of the file was skipped because it is not a type of employee  ";
						AlertManager.showError(message, primaryStage);
						lineCount++;
						continue;
					}
				} catch (InputMismatchException e) {
					String message = "Line " + lineCount
							+ " was skipped due to input mismatch. Please check the file format " + "\n" + "(" + e
							+ ")";
					AlertManager.showError(message, primaryStage);
					lineCount++;
					continue;
				} catch (NumberFormatException e) {
					String message = "Line " + lineCount
							+ " was skipped. Invalid number format. Please ensure that the data in the file is valid and try again."
							+ "( " + e + " )";
					lineCount++;
					continue;
				}
			}
			// When you finish reading, close
			scanner.close();
			AlertManager.showInformationMessage("The process of reading from the file succeeded", primaryStage);
		} catch (FileNotFoundException e) {
			String message = "The file ( " + fileName
					+ " )could not be found please check if the file exists in the specified location and try again "
					+ e.getMessage();
			AlertManager.showError("  File Not Found !! ", primaryStage);
		}
	}

	public static Image validateAndLoadImage(String imagePath, Stage primaryStage) {
		if (imagePath == null || imagePath.isEmpty()) {
			AlertManager.showError("Error: Image path is null or empty", primaryStage);
			return null;
		}
		File file = new File(imagePath);
		if (!file.exists() || !file.isFile()) {
			AlertManager.showError("Error: File Image does not exist or is not a valid file", primaryStage);
			return null;
		}
		// Validate file extension
		String extension = getFileExtension(file);
		if (!(extension.equalsIgnoreCase("png") || extension.equalsIgnoreCase("jpg")
				|| extension.equalsIgnoreCase("jpeg"))) {
			AlertManager.showError("Error: File is not a supported image format (png, jpg, jpeg)", primaryStage);
			return null;
		}
		try {
			// Create an Image object
			Image image = new Image(file.toURI().toString());
			return image;
		} catch (IllegalArgumentException e) {
			AlertManager.showError("Error: Unable to load the image ", primaryStage);
			return null;
		}
	}

	private static String getFileExtension(File file) {
		// Get the file name
		String fileName = file.getName();
		// Find the last occurrence of the dot (.)
		int dotIndex = fileName.lastIndexOf('.');
		// If there is a dot in the name (dotIndex greater than 0)
		if (dotIndex > 0) {
			// Return the extension after the dot
			return fileName.substring(dotIndex + 1);
		} else {
			// If there is no dot in the name, return an empty string
			return "";
		}
	}

	public static boolean validateEmployeeData(String firstName, String lastName, String dateOfBirth, String street,
			String city, String country, String phoneNumber, String email, Stage primaryStage, int lineCount) {
		if (!Employee.isValidName(firstName)) {
			showError(lineCount, "Invalid first name", primaryStage);
			return false;
		}
		if (!Employee.isValidName(lastName)) {
			showError(lineCount, "Invalid last name", primaryStage);
			return false;
		}
		if (!Employee.isOverSixteen(dateOfBirth)) {
			showError(lineCount, "Age must be over 16 years", primaryStage);
			return false;
		}
		if (!Address.isValidString(country)) {
			showError(lineCount, "Invalid country", primaryStage);
			return false;
		}
		if (!Address.isValidString(city)) {
			showError(lineCount, "Invalid city", primaryStage);
			return false;
		}
		if (!Address.isValidString(street)) {
			showError(lineCount, "Invalid street address", primaryStage);
			return false;
		}
		if (!Employee.isValidPhoneNumber(phoneNumber)) {
			showError(lineCount, "Invalid phone number", primaryStage);
			return false;
		}
		if (!Employee.isValidEmail(email)) {
			showError(lineCount, "Invalid email address", primaryStage);
			return false;
		}
		return true;
	}

	public static void showError(int lineCount, String errorMessage, Stage primaryStage) {
		String message = "Line " + lineCount + " was skipped due to " + errorMessage;
		AlertManager.showError(message, primaryStage);
	}

	public static boolean IsTheEmployeeDuplicated(String firstName, String lastName, String dateOfBirth, String street,
			String city, String country, String phoneNumber, String email) {

		for (Employee employee : listEmployee) {
			// Check if all the entered details match the details of an employee in the list
			if (employee.getFirstName().equalsIgnoreCase(firstName) && employee.getLastName().equalsIgnoreCase(lastName)
					&& employee.getDateOfBirth().equals(dateOfBirth)
					&& employee.getAddress().getStreet().equalsIgnoreCase(street)
					&& employee.getAddress().getCity().equalsIgnoreCase(city)
					&& employee.getAddress().getCountry().equalsIgnoreCase(country)
					&& employee.getPhoneNumber().equals(phoneNumber) && employee.getEmail().equalsIgnoreCase(email)) {
				// If a matching employee is found, return true indicating that the employee is
				// duplicated
				return true;
			}
		}
		// If no matching employee is found return false
		return false;
	}

	public static void SaveItemToFile(String fileName, Stage primaryStage) {
		// Create a File object from the provided file name
		File file = new File(fileName);

		try {
			// Create a PrintWriter object to write data to the file
			PrintWriter output = new PrintWriter(file);
			for (int i = 0; i < listEmployee.size(); i++) {
				// Check if the employee is an instance of HourlyEmployee
				if (listEmployee.get(i) instanceof HourlyEmployee) {
					HourlyEmployee HourlyEmployee = (HourlyEmployee) listEmployee.get(i);
					// Write the details of the HourlyEmployee to the file
					output.println("HourlyEmployee" + ", " + HourlyEmployee.getFirstName() + ", "
							+ HourlyEmployee.getLastName() + ", " + HourlyEmployee.getDateOfBirth() + ", "
							+ HourlyEmployee.getAddress().getStreet() + ", " + HourlyEmployee.getAddress().getCity()
							+ ", " + HourlyEmployee.getAddress().getCountry() + ", " + HourlyEmployee.getPhoneNumber()
							+ ", " + HourlyEmployee.getEmail() + ", " + HourlyEmployee.getNationality() + ", "
							+ HourlyEmployee.getDesignation() + ", " + HourlyEmployee.getEducation() + ", "
							+ HourlyEmployee.getHours() + ", " + HourlyEmployee.getRate() + ","
							+ HourlyEmployee.getEmployeePhotoPath());
				} else if (listEmployee.get(i) instanceof SalariedEmployee) {
					// If the employee is an instance of SalariedEmployee write their details
					SalariedEmployee salariedEmployee = (SalariedEmployee) listEmployee.get(i);
					output.println("SalariedEmployee" + ", " + salariedEmployee.getFirstName() + ", "
							+ salariedEmployee.getLastName() + ", " + salariedEmployee.getDateOfBirth() + ", "
							+ salariedEmployee.getAddress().getStreet() + ", " + salariedEmployee.getAddress().getCity()
							+ ", " + salariedEmployee.getAddress().getCountry() + ", "
							+ salariedEmployee.getPhoneNumber() + ", " + salariedEmployee.getEmail() + ", "
							+ salariedEmployee.getNationality() + ", " + salariedEmployee.getDesignation() + ", "
							+ salariedEmployee.getEducation() + ", " + salariedEmployee.getAnnualSalary() + ","
							+ salariedEmployee.getEmployeePhotoPath());
				} else if (listEmployee.get(i) instanceof CommessionEmployee) {
					// If the employee is an instance of CommessionEmployee write their details
					CommessionEmployee commessionEmployee = (CommessionEmployee) listEmployee.get(i);
					output.println("CommessionEmployee" + ", " + commessionEmployee.getFirstName() + ", "
							+ commessionEmployee.getLastName() + ", " + commessionEmployee.getDateOfBirth() + ", "
							+ commessionEmployee.getAddress().getStreet() + ", "
							+ commessionEmployee.getAddress().getCity() + ", "
							+ commessionEmployee.getAddress().getCountry() + ", " + commessionEmployee.getPhoneNumber()
							+ ", " + commessionEmployee.getEmail() + ", " + commessionEmployee.getNationality() + ", "
							+ commessionEmployee.getDesignation() + ", " + commessionEmployee.getEducation() + ", "
							+ commessionEmployee.getSoldItemsPerMonth() + ","
							+ commessionEmployee.getEmployeePhotoPath());
				} else if (listEmployee.get(i) instanceof EmployeeBasedComession) {
					// If the employee is an instance of EmployeeBasedComession write their details
					EmployeeBasedComession employeeBasedComession = (EmployeeBasedComession) listEmployee.get(i);
					output.println("EmployeeBasedComession" + ", " + employeeBasedComession.getFirstName() + ", "
							+ employeeBasedComession.getLastName() + ", " + employeeBasedComession.getDateOfBirth()
							+ ", " + employeeBasedComession.getAddress().getStreet() + ", "
							+ employeeBasedComession.getAddress().getCity() + ", "
							+ employeeBasedComession.getAddress().getCountry() + ", "
							+ employeeBasedComession.getPhoneNumber() + ", " + employeeBasedComession.getEmail() + ", "
							+ employeeBasedComession.getNationality() + ", " + employeeBasedComession.getDesignation()
							+ ", " + employeeBasedComession.getEducation() + ", "
							+ employeeBasedComession.getSoldItemsPerMonth() + ","
							+ employeeBasedComession.getEmployeePhotoPath());
				}
			}
			// Close the output
			output.close();
			// Inform the user that the data has been saved successfully
			AlertManager.showInformationMessage(" Data saved in the file successfully ", primaryStage);
		} catch (FileNotFoundException e) {
			// If the file is not found show an error message
			String message = "The file " + fileName
					+ " )could not be found please check if the file exists in the specified location and try again ";
			AlertManager.showError(message, primaryStage);
		}
	}

	public static void deleteEmployee(Employee employee) {
		// Remove from ArrayList
		listEmployee.remove(employee);
		// Refresh ObservableList
		observableEmployeeList.setAll(listEmployee);
	}

	// Method to search for an employee by their employee number (empno)
	public static ObservableList<Employee> SearchEmployee(String empno, Stage primaryStage) {
		// Initialize an ObservableList to store the search results
		ObservableList<Employee> searchResults = FXCollections.observableArrayList();

		// Check if the list of employees is empty or null
		if (listEmployee == null || listEmployee.isEmpty()) {
			// Show an error message if the employee list is empty
			AlertManager.showError(" The employee list is empty ", primaryStage);
			return searchResults;
		}
		for (Employee employee : listEmployee) {
			// Check if the employee's empno matches the provided empno
			if (employee.getEmpno().equals(empno)) {
				// Add the matching employee to the search results list
				searchResults.add(employee);
			}
		}
		// Return the list of search results
		return searchResults;
	}

	// Method to find an employee by their employee number (empno)
	public static Employee findEmployeeByEmpno(String empno) {
		for (Employee employee : listEmployee) {
			// Check if the employee's empno matches the given empno
			if (employee.getEmpno().equals(empno)) {
				// Return the employee if a match is found
				return employee;
			}
		}
		// Return null if no employee with the given empno is found
		return null;
	}

	// Method to calculate the total payment for all employees
	public static double totalPaymentEmployee() {
		// Initialize a variable to store the total payment
		double total = 0;
		for (Employee employee : listEmployee) {
			// Add the payment of each employee to the total
			total += employee.Payment();
		}
		// Return the total payment of all employees
		return total;
	}

	public static ObservableList<Employee> maxSalaryEmpType() {
		// List to store employees with the highest salary for each type
		ObservableList<Employee> maxSalary = FXCollections.observableArrayList();

		// Variables to store the maximum salary for each employee type
		double maxHourlyEmployeeSalary = 0.0;
		double maxSalariedEmployeeSalary = 0.0;
		double maxCommessionEmployeeSalary = 0.0;
		double maxEmployeeBasedComessionSalary = 0.0;

		// Variables to store the employee with the highest salary for each type
		HourlyEmployee maxHourlyEmployee = null;
		SalariedEmployee maxSalariedEmployee = null;
		CommessionEmployee maxCommessionEmployee = null;
		EmployeeBasedComession maxEmployeeBasedComession = null;

		// Loop through all employees in the employee list
		for (int i = 0; i < listEmployee.size(); i++) {
			// Get the current employee
			Employee employee = listEmployee.get(i);

			// If the current employee is an HourlyEmployee
			if (employee instanceof HourlyEmployee) {
				HourlyEmployee hourlyEmployee = (HourlyEmployee) employee; // Cast employee to HourlyEmployee
				// Update the highest paid employee if the current employee's salary is higher
				if (hourlyEmployee.Payment() > maxHourlyEmployeeSalary) {
					maxHourlyEmployeeSalary = hourlyEmployee.Payment(); // Update the highest salary
					maxHourlyEmployee = hourlyEmployee; // Update the employee with the highest salary
				}
			}
			// If the current employee is a SalariedEmployee
			else if (employee instanceof SalariedEmployee) {
				SalariedEmployee salariedEmployee = (SalariedEmployee) employee; // Cast employee to SalariedEmployee
				// Update the highest paid employee if the current employee's salary is higher
				if (salariedEmployee.Payment() > maxSalariedEmployeeSalary) {
					maxSalariedEmployeeSalary = salariedEmployee.Payment(); // Update the highest salary
					maxSalariedEmployee = salariedEmployee; // Update the employee with the highest salary
				}
			}
			// If the current employee is an EmployeeBasedComession
			else if (employee instanceof EmployeeBasedComession) {
				EmployeeBasedComession employeeBasedComession = (EmployeeBasedComession) employee; // Cast employee to
																									// EmployeeBasedComession
				// Update the highest paid employee if the current employee's salary is higher
				if (employeeBasedComession.Payment() > maxEmployeeBasedComessionSalary) {
					maxEmployeeBasedComessionSalary = employeeBasedComession.Payment(); // Update the highest salary
					maxEmployeeBasedComession = employeeBasedComession; // Update the employee with the highest salary
				}
			}
			// If the current employee is a CommessionEmployee
			else if (employee instanceof CommessionEmployee) {
				CommessionEmployee commessionEmployee = (CommessionEmployee) employee; // Cast employee to
																						// CommessionEmployee
				// Update the highest paid employee if the current employee's salary is higher
				if (commessionEmployee.Payment() > maxCommessionEmployeeSalary) {
					maxCommessionEmployeeSalary = commessionEmployee.Payment(); // Update the highest salary
					maxCommessionEmployee = commessionEmployee; // Update the employee with the highest salary
				}
			}
		}

		// Add the highest paid employee of each type to the maxSalary list if they
		// exist
		if (maxHourlyEmployee != null) {
			maxSalary.add(maxHourlyEmployee); // Add HourlyEmployee with max salary
		}
		if (maxSalariedEmployee != null) {
			maxSalary.add(maxSalariedEmployee); // Add SalariedEmployee with max salary
		}
		if (maxCommessionEmployee != null) {
			maxSalary.add(maxCommessionEmployee); // Add CommessionEmployee with max salary
		}
		if (maxEmployeeBasedComession != null) {
			maxSalary.add(maxEmployeeBasedComession); // Add EmployeeBasedComession with max salary
		}

		// Return the list of employees with the highest salary in each type
		return maxSalary;
	}

}
