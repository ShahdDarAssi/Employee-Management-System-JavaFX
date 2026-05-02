
// Shahd Dar Assi
// ID : 1230652

import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.MenuBar;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class UpdateEmployee {
	// List of employees to be displayed in the Update Employee screen
	private ArrayList<Employee> listEmployee;
	// Current index of the employee to be updated
	private int currentIndex;
	// Employee object that is being updated
	private Employee UpdateToEmployee;
	// Current stage of the UpdateEmployee screen
	private Stage currentStage;

	// Constructor that initializes the screen with the employee to be updated
	public UpdateEmployee(Employee UpdateToEmployee, Stage previousStage) {
		// Close the previous screen
		previousStage.close();
		// Get the list of employees
		this.listEmployee = EmployeeList.getListEmployee();
		// Get the index of the employee to update
		currentIndex = listEmployee.indexOf(UpdateToEmployee);
		// Set the employee to update
		this.UpdateToEmployee = listEmployee.get(currentIndex);
		// Initialize the current stage window
		this.currentStage = new Stage();
	}

	public void show() {
		// Text labels
		Text empno = new Text("Employee No ");
		setTextProperties(empno);
		Text textFirstName = new Text("First Name ");
		setTextProperties(textFirstName);
		Text textLastName = new Text("Last Name ");
		setTextProperties(textLastName);
		Text textDateOfBirth = new Text("Date of Birth ");
		setTextProperties(textDateOfBirth);
		Text textDesignation = new Text("Designation ");
		setTextProperties(textDesignation);
		Text texTEmail = new Text("Email ");
		setTextProperties(texTEmail);
		Text textPhoneNumber = new Text("phone Number ");
		setTextProperties(textPhoneNumber);
		Text TextAddress = new Text("Address : ");
		setTextProperties(TextAddress);
		Text TextStreet = new Text("Street ");
		setTextProperties(TextStreet);
		Text TextCity = new Text("City ");
		setTextProperties(TextCity);
		Text TextCountry = new Text("Country ");
		setTextProperties(TextCountry);
		Text TextEducation = new Text(" Education : ");
		setTextProperties(TextEducation);
		Text TextEmployeeType = new Text("Employee Type  ");
		setTextProperties(TextEmployeeType);

		// Create TextField input fields with values from the employee to be updated
		TextField employeeNo = new TextField(UpdateToEmployee.getEmpno());
		// Disable mouse interaction
		employeeNo.setFocusTraversable(false);
		employeeNo.setMouseTransparent(true);
		TextField firstNameField = new TextField(UpdateToEmployee.getFirstName());
		TextField lastNameField = new TextField(UpdateToEmployee.getLastName());
		DatePicker datePicker = new DatePicker();
		TextField designationField = new TextField(UpdateToEmployee.getDesignation());
		TextField emailField = new TextField(UpdateToEmployee.getEmail());
		TextField phoneNumberField = new TextField(UpdateToEmployee.getPhoneNumber());
		Address address = UpdateToEmployee.getAddress();
		TextField streetField = new TextField(address.getStreet());
		TextField cityField = new TextField(address.getCity());
		TextField countryField = new TextField(address.getCountry());

		// Parsing date string to DatePicker value
		String dateString = UpdateToEmployee.getDateOfBirth();
		if (dateString != null && !dateString.isEmpty()) {
			try {
				DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
				LocalDate date = LocalDate.parse(dateString, formatter);
				// Set the selected date
				datePicker.setValue(date);
			} catch (DateTimeParseException e) {
				// Show error if format is invalid
				String message = "Invalid date format: " + dateString;
				AlertManager.showError(message, currentStage);
			}
		}

		// Create a ToggleGroup to group the radio buttons together
		ToggleGroup education = new ToggleGroup();

		// Create RadioButton instances for different education levels
		RadioButton phd = new RadioButton("Doctor of philosophy");
		RadioButton mastre = new RadioButton("Mastre");
		RadioButton ba = new RadioButton("Bachelor of Arts");
		RadioButton secondarySchool = new RadioButton("Secondary School");
		RadioButton primarySchool = new RadioButton("Primary School");

		VBox VBoxEducation = new VBox(10, TextEducation, phd, mastre, ba, secondarySchool, primarySchool);
		// Set the ToggleGroup for each radio button
		phd.setToggleGroup(education);
		mastre.setToggleGroup(education);
		ba.setToggleGroup(education);
		secondarySchool.setToggleGroup(education);
		primarySchool.setToggleGroup(education);

		// Setting the education level based on the employee data
		String educationLevelFromObject = UpdateToEmployee.getEducation();
		if (educationLevelFromObject.equals("Doctor of philosophy")) {
			education.selectToggle(phd);
		} else if (educationLevelFromObject.equals("Mastre")) {
			education.selectToggle(mastre);
		} else if (educationLevelFromObject.equals("Bachelor of Arts")) {
			education.selectToggle(ba);
		} else if (educationLevelFromObject.equals("Secondary School")) {
			education.selectToggle(secondarySchool);
		} else if (educationLevelFromObject.equals("Primary School")) {
			education.selectToggle(primarySchool);
		}

		// styles for the radio buttons
		String defaultStyle = "-fx-text-fill: #FFCD4B; -fx-font-family: 'Times New Roman'; -fx-font-size: 15px;";
		// style to all radio buttons initially
		phd.setStyle(defaultStyle);
		mastre.setStyle(defaultStyle);
		ba.setStyle(defaultStyle);
		secondarySchool.setStyle(defaultStyle);
		primarySchool.setStyle(defaultStyle);

		// Create ComboBox for selecting employee type
		ComboBox<String> employeeType = new ComboBox<>();
		// Add different employee types to the ComboBox
		employeeType.getItems().addAll("HourlyEmployee", "SalariedEmployee", "CommessionEmployee",
				"EmployeeBasedComession");

		// Define Text labels for different fields based on employee type
		Text textHours = new Text("Hours");
		setTextProperties(textHours);
		Text textRate = new Text("Rate");
		setTextProperties(textRate);
		Text annualSalaryText = new Text("Annual Salary");
		setTextProperties(annualSalaryText);
		Text soldItemsPerMonthText = new Text("Sold Items Per Month");
		setTextProperties(soldItemsPerMonthText);
		Text basedOnSalaryText = new Text("based On Salary");
		setTextProperties(basedOnSalaryText);
		// Define TextField inputs for user data
		TextField textFieldHours = new TextField();
		TextField textFieldRate = new TextField();
		TextField annualSalaryTextField = new TextField();
		TextField soldItemsPerMonthTextField = new TextField();
		TextField basedOnSalaryTextField = new TextField();
		// Define the Salary text and field
		Text textSalary = new Text("Salary");
		setTextProperties(textSalary);
		String salary = String.valueOf(UpdateToEmployee.Payment());
		TextField textFieldsalary = new TextField(salary);

		// Create a HBox to hold the selected employee type fields
		HBox hBoxemployeeType = new HBox(20);
		// Set the default employee type in the ComboBox based on the UpdateToEmployee
		// instance
		if (UpdateToEmployee instanceof HourlyEmployee)
			employeeType.setValue("HourlyEmployee");
		else if (UpdateToEmployee instanceof SalariedEmployee) {
			employeeType.setValue("SalariedEmployee");
		} else if (UpdateToEmployee instanceof CommessionEmployee) {
			employeeType.setValue("CommessionEmployee");
		} else if (UpdateToEmployee instanceof EmployeeBasedComession) {
			employeeType.setValue("EmployeeBasedComession");
		}
		// Update the fields based on the selected employee type
		if (employeeType.getValue().equals("HourlyEmployee")) {
			hBoxemployeeType.getChildren().addAll(textHours, textFieldHours, textRate, textFieldRate, textSalary,
					textFieldsalary);
			// Cast the UpdateToEmployee to HourlyEmployee and populate the fields
			HourlyEmployee hourlyEmployee = (HourlyEmployee) UpdateToEmployee;
			textFieldHours.setText(String.valueOf(hourlyEmployee.getHours()));
			textFieldRate.setText(String.valueOf(hourlyEmployee.getRate()));
			textFieldsalary.setText(String.valueOf(hourlyEmployee.Payment()));
		}
		if (employeeType.getValue().equals("SalariedEmployee")) {
			hBoxemployeeType.getChildren().addAll(annualSalaryText, annualSalaryTextField, textSalary, textFieldsalary);
			// Cast the UpdateToEmployee to SalariedEmployee and populate the fields
			SalariedEmployee salariedEmployee = (SalariedEmployee) UpdateToEmployee;
			annualSalaryTextField.setText(String.valueOf(salariedEmployee.getAnnualSalary()));
			textFieldsalary.setText(String.valueOf(salariedEmployee.Payment()));
		}
		if (employeeType.getValue().equals("CommessionEmployee")) {
			hBoxemployeeType.getChildren().addAll(soldItemsPerMonthText, soldItemsPerMonthTextField, textSalary,
					textFieldsalary);
			// Cast the UpdateToEmployee to CommessionEmployee and populate the fields
			CommessionEmployee commessionEmployee = (CommessionEmployee) UpdateToEmployee;
			soldItemsPerMonthTextField.setText(String.valueOf(commessionEmployee.getSoldItemsPerMonth()));
			textFieldsalary.setText(String.valueOf(commessionEmployee.Payment()));
		}
		if (employeeType.getValue().equals("EmployeeBasedComession")) {
			hBoxemployeeType.getChildren().addAll(soldItemsPerMonthText, soldItemsPerMonthTextField, basedOnSalaryText,
					basedOnSalaryTextField, textSalary, textFieldsalary);
			// Cast the UpdateToEmployee to EmployeeBasedComession and populate the fields
			EmployeeBasedComession employeeBasedComession = (EmployeeBasedComession) UpdateToEmployee;
			soldItemsPerMonthTextField.setText(String.valueOf(employeeBasedComession.getSoldItemsPerMonth()));
			basedOnSalaryTextField.setText(String.valueOf(employeeBasedComession.getBasedOnSalary()));
			textFieldsalary.setText(String.valueOf(employeeBasedComession.Payment()));
		}

		ChangeEmployeeTypeInformation eventHandler = new ChangeEmployeeTypeInformation(hBoxemployeeType, textFieldHours,
				textFieldRate, annualSalaryTextField, soldItemsPerMonthTextField, basedOnSalaryTextField,
				textFieldsalary, textHours, textRate, textSalary, annualSalaryText, soldItemsPerMonthText,
				basedOnSalaryText);
		// Set the event handler for the employeeType ComboBox to handle action events
		employeeType.setOnAction(eventHandler);

		// Buttons to navigate between employees and icone
		ImageView nextEmployeePhoto = new ImageView(new Image("file:next.png"));
		ImageView BackItemEmployeePhoto = new ImageView(new Image("file:previous.png"));

		Button nextButton = new Button();
		nextButton.setGraphic(nextEmployeePhoto);
		nextButton.setStyle("-fx-background-color: #4F709C;");
		Button BackItemButton = new Button();
		BackItemButton.setGraphic(BackItemEmployeePhoto);
		BackItemButton.setStyle("-fx-background-color: #4F709C;");

		// Button for updating employee
		Button updateEmployeeButton = new Button();
		Image iconUpdate = new Image("file:upd.png");
		ImageView viewIconUpdate = new ImageView(iconUpdate);
		viewIconUpdate.setFitWidth(100);
		viewIconUpdate.setFitHeight(100);
		viewIconUpdate.setPreserveRatio(true);
		updateEmployeeButton.setGraphic(viewIconUpdate);
		updateEmployeeButton.setStyle("-fx-background-color: #4F709C;");

		// Back button
		Button backButton = new Button();
		Image iconBack = new Image("file:Back.png");
		ImageView viewIconBack = new ImageView(iconBack);
		viewIconBack.setFitWidth(100);
		viewIconBack.setFitHeight(100);
		viewIconBack.setPreserveRatio(true);
		backButton.setGraphic(viewIconBack);
		backButton.setStyle("-fx-background-color: #4F709C;");

		// HBox for moving between employees
		HBox moveBetweenItemBox = new HBox(50, BackItemButton, nextButton);
		moveBetweenItemBox.setAlignment(Pos.CENTER);
		// HBox for action buttons back and update
		HBox buttonBox = new HBox(200, backButton, updateEmployeeButton);
		buttonBox.setAlignment(Pos.CENTER_LEFT);

		// Set action for the updateEmployeeButton when clicked
		updateEmployeeButton.setOnAction(e -> {
			// Show confirmation message for employee update
			if (AlertManager.showConfirmation("Are you sure you want to update employee data ? ", currentStage)) {
				// Get the selected employee type from the ComboBox
				String selectedEmployeeType = employeeType.getValue();
				// Validate the input fields
				if (!(AddEmployee.validateInputs(firstNameField, lastNameField, datePicker, designationField,
						emailField, phoneNumberField, streetField, cityField, countryField, education, currentStage))) {
					return;
				}
				// Collect the data from the fields
				String employeeno = employeeNo.getText();
				String getFirstName = firstNameField.getText();
				String getLastName = lastNameField.getText();
				String dateAsString = datePicker.getValue().format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
				Address getAddress = new Address(streetField.getText(), cityField.getText(), countryField.getText());
				String getPhoneNumber = phoneNumberField.getText();
				String getEmail = emailField.getText();
				String getDesignation = designationField.getText();
				String nationality = countryField.getText();
				// Get the selected radio button value for education
				String getSelectedRadioButtonEducation = null;
				if (education.getSelectedToggle() != null) {
					RadioButton selectedRadioButton = (RadioButton) education.getSelectedToggle();
					getSelectedRadioButtonEducation = selectedRadioButton.getText();
				}
				try {
					// Create the appropriate employee object based on the selected employee type
					if (selectedEmployeeType.equals("HourlyEmployee")) {
						// Validate the hours and rate for hourly employee
						short hours = Short.parseShort(textFieldHours.getText());
						float rate = Float.parseFloat(textFieldRate.getText());
						if (!HourlyEmployee.hoursIsValid(hours)) {
							// Show error message
							AlertManager.showError("Invalid hours. Please enter a value between 1 and 288",
									currentStage);
							// Clear the hours field
							textFieldHours.clear();
							return;
						}
						if (!HourlyEmployee.rateIsValid(rate)) {
							// Show error message
							AlertManager.showError("Invalid rate. Rate must be between 2.5 and 6.0 JD", currentStage);
							// Clear the rate field
							textFieldRate.clear();
							return;
						}
						// Create HourlyEmployee object
						UpdateToEmployee = new HourlyEmployee(getFirstName, getLastName, dateAsString, getAddress,
								getPhoneNumber, getEmail, nationality, getDesignation, getSelectedRadioButtonEducation,
								UpdateToEmployee.getEmployeePhoto(), hours, rate);
						UpdateToEmployee.setEmpno(employeeno);

					} else if (selectedEmployeeType.equals("SalariedEmployee")) {
						// Validate annual salary for salaried employee
						double annualSalary = Double.parseDouble(annualSalaryTextField.getText());
						if (!SalariedEmployee.annualSalaryIsValid(annualSalary)) {
							// Show error message
							AlertManager.showError(
									"Invalid annual salary.Salary must be between 4,075 JD and 25,000 JD.",
									currentStage);
							// Clear the annualSalary field
							annualSalaryTextField.clear();
							return;
						}
						// Create SalariedEmployee object
						UpdateToEmployee = new SalariedEmployee(getFirstName, getLastName, dateAsString, getAddress,
								getPhoneNumber, getEmail, nationality, getDesignation, getSelectedRadioButtonEducation,
								UpdateToEmployee.getEmployeePhoto(), annualSalary);
						UpdateToEmployee.setEmpno(employeeno);
					} else if (selectedEmployeeType.equals("EmployeeBasedComession")) {
						// Validate based salary and sold items for commissionbased employee
						double basedOnSalary = Double.parseDouble(basedOnSalaryTextField.getText());
						double soldItemsPerMonth = Double.parseDouble(soldItemsPerMonthTextField.getText());
						if (basedOnSalary < 0) {
							// Show error message
							AlertManager.showError("Based On Salary cannot be negative", currentStage);
							// Clear the basedOnSalary field
							basedOnSalaryTextField.clear();
							return;
						}
						if (soldItemsPerMonth < 0) {
							// Show error message
							AlertManager.showError("Sold items cannot be negative", currentStage);
							// Clear the soldItemsPerMonth field
							soldItemsPerMonthTextField.clear();
							return;
						}
						// Create EmployeeBasedComession object
						UpdateToEmployee = new EmployeeBasedComession(getFirstName, getLastName, dateAsString,
								getAddress, getPhoneNumber, getEmail, nationality, getDesignation,
								getSelectedRadioButtonEducation, UpdateToEmployee.getEmployeePhoto(), soldItemsPerMonth,
								basedOnSalary);
						UpdateToEmployee.setEmpno(employeeno);
					} else if (selectedEmployeeType.equals("CommessionEmployee")) {
						// Validate sold items per month for commission employee
						double soldItemsPerMonth = Double.parseDouble(soldItemsPerMonthTextField.getText());
						if (soldItemsPerMonth < 0) {
							// Show error message
							AlertManager.showError("Sold items cannot be negative", currentStage);
							// Clear the soldItemsPerMonth field
							soldItemsPerMonthTextField.clear();
							return;
						}
						// Create CommessionEmployee object
						UpdateToEmployee = new CommessionEmployee(getFirstName, getLastName, dateAsString, getAddress,
								getPhoneNumber, getEmail, nationality, getDesignation, getSelectedRadioButtonEducation,
								UpdateToEmployee.getEmployeePhoto(), soldItemsPerMonth);
						UpdateToEmployee.setEmpno(employeeno);
					}
					// Update the employee data in the list and show a success message
					listEmployee.set(currentIndex, UpdateToEmployee);
					EmployeeList.updateEmployee();
					AlertManager.showInformationMessage(" Employee updated successfully ", currentStage);
				} catch (NumberFormatException ex) {
					// Show error if there is a problem with the numeric inputs
					AlertManager.showError("Please enter valid numeric values for the required fields", currentStage);
				} catch (Exception ex) {
					// Handle any other unexpected errors
					AlertManager.showError("An error occurred while updating the employee : " + ex.getMessage(),
							currentStage);
				}
			}
		});
		// Set action for nextButton to navigate to the next employee
		nextButton.setOnAction(e -> {
			if (currentIndex < listEmployee.size() - 1) {
				currentIndex++;
				UpdateToEmployee = listEmployee.get(currentIndex);
				show();
			}
		});
		// Set action for BackItemButton to navigate to the previous employee
		BackItemButton.setOnAction(e -> {
			if (currentIndex > 0) {
				currentIndex--;
				UpdateToEmployee = listEmployee.get(currentIndex);
				show();
			}
		});
		// Set action for backButton to go back to the employee view screen
		backButton.setOnAction(e -> {
			new ViewEmployee(currentStage).show();
		});

		// Create the first VBox that contains HBoxEducation, employeeType, and
		// hBoxemployeeType
		VBox vboxTextEmployeeTypeAndeducation = new VBox(10); // Use 10 as the spacing between elements
		vboxTextEmployeeTypeAndeducation.getChildren().addAll(VBoxEducation, employeeType, hBoxemployeeType);
		vboxTextEmployeeTypeAndeducation.setPadding(new Insets(10)); // Add some padding to the VBox
		vboxTextEmployeeTypeAndeducation.setAlignment(Pos.CENTER);

		GridPane gridPane = createEmployeeForm(empno, employeeNo, textFirstName, firstNameField, textLastName,
				lastNameField, textDateOfBirth, datePicker, textDesignation, designationField, texTEmail, emailField,
				textPhoneNumber, phoneNumberField, TextAddress, TextStreet, streetField, TextCity, cityField,
				TextCountry, countryField);

		// Create the second VBox that contains createPhotoBox(),
		// gridPane,moveBetweenItemBox, and buttonBox
		VBox VBoxCenter = new VBox(15, createPhotoBox(), gridPane, moveBetweenItemBox, buttonBox);
		VBoxCenter.setPadding(new Insets(20));
		VBoxCenter.setAlignment(Pos.CENTER);

		// Create an HBox to layout
		HBox hBoxContent = new HBox(20); // Use 20 as the spacing between elements
		hBoxContent.getChildren().addAll(VBoxCenter, vboxTextEmployeeTypeAndeducation);
		hBoxContent.setStyle("-fx-background-color: #4F709C;");

		// Create the BorderPane to place the HBox in the center
		BorderPane root = new BorderPane();
		root.setCenter(hBoxContent); // Place hBoxContent in the center

		// Add the menu bar
		MenuBar menuBar = new MainApp().createMenuBar(currentStage);
		root.setTop(menuBar);

		// Create and show the scene
		Scene scene = new Scene(root, 600, 700);
		currentStage.setTitle("Employee Form");
		currentStage.setMaximized(true);
		currentStage.setScene(scene);
		currentStage.show();

	}

	// Set text color to white and set font style and size
	public static void setTextProperties(Text text) {
		text.setFill(Color.WHITE);
		text.setFont(new Font("Times New Roman", 20));
	}

	private VBox createPhotoBox() {
		// Create a VBox to hold the photo
		VBox photoBox = new VBox(10);
		photoBox.setPadding(new Insets(20));
		// Create an ImageView
		ImageView employeePhoto = new ImageView(UpdateToEmployee.getEmployeePhoto());
		// Set the width of the photo
		employeePhoto.setFitWidth(150);
		// Set the height of the photo
		employeePhoto.setFitHeight(150);
		// Maintain the aspect ratio of the image
		employeePhoto.setPreserveRatio(true);

		// Create a FileChooser for selecting image files
		FileChooser fileChooser = new FileChooser();

		fileChooser.getExtensionFilters()
				.addAll(new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg", "*.gif"));
		// Create a button for selecting an image
		Button imageButton = new Button("Select an Image");
		// Set an action for the button when clicked
		imageButton.setOnAction(e -> {
			// Open the file chooser and get the selected file
			File selectedFile = fileChooser.showOpenDialog(currentStage);
			// If a file is selected, update the employee photo and image button text
			if (selectedFile != null) {
				// Get the absolute path of the selected image
				UpdateToEmployee.setEmployeePhotoPath(selectedFile.getAbsolutePath());
				// Set the new image to the employee
				UpdateToEmployee.setEmployeePhoto(new Image(selectedFile.toURI().toString()));
				// Update the ImageView to show the new photo
				employeePhoto.setImage(UpdateToEmployee.getEmployeePhoto());
				// Change the button text to indicate the photo can be changed
				imageButton.setText(" Change Image ");
			}
		});
		// Add the photo and button to the VBox
		photoBox.getChildren().addAll(employeePhoto, imageButton);
		// Return the VBox containing the photo and button
		return photoBox;

	}

	public static GridPane createEmployeeForm(Text empno, TextField employeeNo, Text textFirstName,
			TextField firstNameField, Text textLastName, TextField lastNameField, Text textDateOfBirth,
			DatePicker datePicker, Text textDesignation, TextField designationField, Text texTEmail,
			TextField emailField, Text textPhoneNumber, TextField phoneNumberField, Text TextAddress, Text TextStreet,
			TextField streetField, Text TextCity, TextField cityField, Text TextCountry, TextField countryField) {

		// Create GridPane
		GridPane gridPane = new GridPane();
		gridPane.setHgap(10);
		gridPane.setVgap(10);
		gridPane.setPadding(new Insets(20));
		// Adding fields to the GridPane
		// Employee Number
		gridPane.add(empno, 0, 0);
		// Employee Number Text Field
		gridPane.add(employeeNo, 1, 0);
		// First Name
		gridPane.add(textFirstName, 0, 1);
		// First Name Text Field
		gridPane.add(firstNameField, 1, 1);
		// Last Name
		gridPane.add(textLastName, 0, 2);
		// Last Name Text Field
		gridPane.add(lastNameField, 1, 2);
		// Date of Birth
		gridPane.add(textDateOfBirth, 0, 3);
		// Date Picker for Date of Birth
		gridPane.add(datePicker, 1, 3);
		// Designation
		gridPane.add(textDesignation, 0, 4);
		// Designation Text Field
		gridPane.add(designationField, 1, 4);
		// Email
		gridPane.add(texTEmail, 0, 5);
		// Email Text Field
		gridPane.add(emailField, 1, 5);
		// Phone Number
		gridPane.add(textPhoneNumber, 0, 6);
		// Phone Number Text Field
		gridPane.add(phoneNumberField, 1, 6);

		HBox addressBox = new HBox(10, TextStreet, streetField, TextCity, cityField, TextCountry, countryField);
		addressBox.setAlignment(Pos.CENTER_LEFT);
		gridPane.add(TextAddress, 0, 7);
		gridPane.add(addressBox, 1, 7, 6, 1);

		return gridPane;
	}

}