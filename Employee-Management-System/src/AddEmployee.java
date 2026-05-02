
// Shahd Dar Assi 
// ID : 1230652

import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.MenuBar;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class AddEmployee {

	// Current stage of the AddEmployee screen
	private Stage currentStage;
	// Variable to hold the selected employee image
	private Image imageEmployee;
	private String imagePath;

	// Constructor to initialize AddEmployee screen and close the previous stage
	public AddEmployee(Stage previousStage) {
		// Close the previous stage
		previousStage.close();
		// Initialize a new stage
		this.currentStage = new Stage();
	}

	public void show() {
		// Initialize layout containers for organizing UI elements
		HBox hBox1 = new HBox(40);
		HBox hBox2 = new HBox(40);
		HBox hBox3 = new HBox(40);
		HBox hBox4 = new HBox(40);

		VBox photoBox = new VBox(10);
		photoBox.setPadding(new Insets(20));

		// Default employee image setup
		Image defaultImage = new Image("file:addImage.png");
		ImageView defaultImageView = new ImageView(defaultImage);
		defaultImageView.setFitWidth(150);
		defaultImageView.setFitHeight(150);
		defaultImageView.setPreserveRatio(true);

		// FileChooser for selecting an employee image
		FileChooser fileChooser = new FileChooser();

		fileChooser.getExtensionFilters()
				.addAll(new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg", "*.gif"));
		// Button to open the FileChooser and select an image
		Button imageButton = new Button("Select an Image");

		imageButton.setOnAction(e -> {

			File selectedFile = fileChooser.showOpenDialog(currentStage);

			if (selectedFile != null) {
				// Get the absolute path of the selected image
				imagePath = selectedFile.getAbsolutePath();
				// Set the selected image in the ImageView
				Image newimage = new Image(selectedFile.toURI().toString());
				// Update imageEmployee with the selected image
				imageEmployee = newimage;
				// Display the selected image
				defaultImageView.setImage(newimage);
				// Update button text
				imageButton.setText(" Change Image ");
			}
		});

		photoBox.getChildren().addAll(defaultImageView, imageButton);
		// Text elements for employee details and set styles for text elements
		Text empno = new Text("Employee No ");
		UpdateEmployee.setTextProperties(empno);
		Text textFirstName = new Text("First Name ");
		UpdateEmployee.setTextProperties(textFirstName);
		Text textLastName = new Text("Last Name ");
		UpdateEmployee.setTextProperties(textLastName);
		Text textDateOfBirth = new Text("Date of Birth ");
		UpdateEmployee.setTextProperties(textDateOfBirth);
		Text textDesignation = new Text("Designation ");
		UpdateEmployee.setTextProperties(textDesignation);
		Text texTEmail = new Text("Email ");
		UpdateEmployee.setTextProperties(texTEmail);
		Text textPhoneNumber = new Text("phone Number ");
		UpdateEmployee.setTextProperties(textPhoneNumber);
		Text textAddress = new Text("Address : ");
		UpdateEmployee.setTextProperties(textAddress);
		Text textStreet = new Text("Street ");
		UpdateEmployee.setTextProperties(textStreet);
		Text textCity = new Text("City ");
		UpdateEmployee.setTextProperties(textCity);
		Text textCountry = new Text("Country ");
		UpdateEmployee.setTextProperties(textCountry);
		Text textEmployeeType = new Text("Employee Type  ");
		UpdateEmployee.setTextProperties(textEmployeeType);
		Text textEducation = new Text(" Education : ");
		UpdateEmployee.setTextProperties(textEducation);

		// TextField elements
		TextField employeeNo = new TextField();
		employeeNo.setPromptText(Employee.nextEmployee());
		// Make it non-editable
		employeeNo.setFocusTraversable(false);
		employeeNo.setMouseTransparent(true);
		TextField firstName = new TextField();
		TextField lastName = new TextField();
		DatePicker datePicker = new DatePicker();
		TextField designation = new TextField();
		TextField email = new TextField();
		TextField phoneNumber = new TextField();
		TextField textFieldStreet = new TextField();
		TextField textFieldCity = new TextField();
		TextField textFieldCountry = new TextField();
		// Organizing employee details into HBoxes
		hBox1.getChildren().addAll(empno, employeeNo, textFirstName, firstName, textLastName, lastName, textDateOfBirth,
				datePicker);
		hBox2.getChildren().addAll(textDesignation, designation, texTEmail, email, textPhoneNumber, phoneNumber);
		hBox3.getChildren().addAll(textAddress, textStreet, textFieldStreet, textCity, textFieldCity, textCountry,
				textFieldCountry);

		// Employee type selection using ComboBox
		ComboBox<String> employeeType = new ComboBox<>();
		employeeType.getItems().addAll("HourlyEmployee", "SalariedEmployee", "CommessionEmployee",
				"EmployeeBasedComession");
		employeeType.setValue("HourlyEmployee");
		employeeType.setStyle("-fx-border-color: #4F709C;-fx-border-width: 2px;");

		hBox4.getChildren().addAll(textEmployeeType, employeeType);

		// Create RadioButton instances for different education levels
		RadioButton phd = new RadioButton("Doctor of philosophy");
		RadioButton mastre = new RadioButton("Mastre");
		RadioButton ba = new RadioButton("Bachelor of Arts");
		RadioButton secondarySchool = new RadioButton("Secondary School");
		RadioButton primarySchool = new RadioButton("Primary School");
		// Create a ToggleGroup to group the radio buttons together
		ToggleGroup education = new ToggleGroup();

		// Set the ToggleGroup for each radio button
		phd.setToggleGroup(education);
		mastre.setToggleGroup(education);
		ba.setToggleGroup(education);
		secondarySchool.setToggleGroup(education);
		primarySchool.setToggleGroup(education);

		// styles for the radio buttons
		String defaultStyle = "-fx-text-fill: #FFCD4B; -fx-font-family: 'Times New Roman'; -fx-font-size: 15px;";
		// style to all radio buttons initially
		phd.setStyle(defaultStyle);
		mastre.setStyle(defaultStyle);
		ba.setStyle(defaultStyle);
		secondarySchool.setStyle(defaultStyle);
		primarySchool.setStyle(defaultStyle);

		// Create a HBox to hold the Text and the radio buttons with spacing between
		// them
		HBox HBoxEducation = new HBox(100, textEducation, phd, mastre, ba, secondarySchool, primarySchool);
		// Main layout for form
		VBox vBoxCenter = new VBox(50);
		vBoxCenter.getChildren().addAll(hBox1, hBox2, hBox3, hBox4, HBoxEducation);

		// icon to add employee details
		Image iconAddDetails = new Image("file:add.png");
		ImageView viewiconAddDetails = new ImageView(iconAddDetails);
		viewiconAddDetails.setFitWidth(100);
		viewiconAddDetails.setFitHeight(100);
		viewiconAddDetails.setPreserveRatio(true);
		// Button to add employee details
		Button buttonAddDetails = new Button();
		buttonAddDetails.setGraphic(viewiconAddDetails);
		buttonAddDetails.setStyle("-fx-background-color: #4F709C;");
		// Event handler for the add details button
		buttonAddDetails.setOnAction(e -> {
			// Display a confirmation alert before proceeding
			if (AlertManager.showConfirmation("Are you sure about the Add Details ? ", currentStage)) {
				// Get the selected employee type from the ComboBox
				String selectedEmployeeType = employeeType.getValue();
				// Validate all input fields
				if (!(validateInputs(firstName, lastName, datePicker, designation, email, phoneNumber, textFieldStreet,
						textFieldCity, textFieldCountry, education, currentStage))) {
					return;
				}
				// Gather input values from form fields
				String getFirstName = firstName.getText();
				String getLastName = lastName.getText();
				String dateAsString = datePicker.getValue().format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
				Address getAddress = new Address(textFieldStreet.getText(), textFieldCity.getText(),
						textFieldCountry.getText());
				String getPhoneNumber = phoneNumber.getText();
				String getEmail = email.getText();
				String getDesignation = designation.getText();
				String getSelectedRadioButtonEducation = null;
				String nationality = textFieldCountry.getText();
				// Get the selected education level from the ToggleGroup
				if (education.getSelectedToggle() != null) {
					RadioButton selectedRadioButton = (RadioButton) education.getSelectedToggle();
					getSelectedRadioButtonEducation = selectedRadioButton.getText();
				}
				// Check if no image has been selected or if the default image is still in use
				if (imageEmployee == null || imageEmployee.equals(defaultImage)) {
					// Show an error message if no image is selected
					AlertManager.showError("No images selected", currentStage);
					return;
				}
				// Create and add the appropriate employee object based on the selected type
				if (selectedEmployeeType.equals("HourlyEmployee")) {
					short hours = 1;
					float rate = 2.5f;
					Employee hourlyEmployee = new HourlyEmployee(getFirstName, getLastName, dateAsString, getAddress,
							getPhoneNumber, getEmail, nationality, getDesignation, getSelectedRadioButtonEducation,
							imageEmployee, hours, rate);
					hourlyEmployee.setEmployeePhotoPath(imagePath);
					EmployeeList.addEmployee(hourlyEmployee);

				} else if (selectedEmployeeType.equals("SalariedEmployee")) {
					double annualSalary = 4075;
					Employee salariedEmployee = new SalariedEmployee(getFirstName, getLastName, dateAsString,
							getAddress, getPhoneNumber, getEmail, nationality, getDesignation,
							getSelectedRadioButtonEducation, imageEmployee, annualSalary);
					salariedEmployee.setEmployeePhotoPath(imagePath);
					EmployeeList.addEmployee(salariedEmployee);
				} else if (selectedEmployeeType.equals("CommessionEmployee")) {
					double soldItemsPerMonth = 0.0;
					Employee commissionEmployee = new CommessionEmployee(getFirstName, getLastName, dateAsString,
							getAddress, getPhoneNumber, getEmail, nationality, getDesignation,
							getSelectedRadioButtonEducation, imageEmployee, soldItemsPerMonth);
					commissionEmployee.setEmployeePhotoPath(imagePath);
					EmployeeList.addEmployee(commissionEmployee);
				} else if (selectedEmployeeType.equals("EmployeeBasedComession")) {
					double basedOnSalary = 0.0;
					double soldItemsPerMonth = 0.0;
					Employee employeeBasedCommission = new EmployeeBasedComession(getFirstName, getLastName,
							dateAsString, getAddress, getPhoneNumber, getEmail, nationality, getDesignation,
							getSelectedRadioButtonEducation, imageEmployee, soldItemsPerMonth, basedOnSalary);
					employeeBasedCommission.setEmployeePhotoPath(imagePath);
					EmployeeList.addEmployee(employeeBasedCommission);
				}
				// Show success message
				AlertManager.showInformationMessage(" The employee has been added successfully ", currentStage);
				// Clear all input fields for the next entry
				firstName.clear();
				lastName.clear();
				designation.clear();
				email.clear();
				phoneNumber.clear();
				textFieldStreet.clear();
				textFieldCity.clear();
				textFieldCountry.clear();
				datePicker.setValue(null);
				employeeType.setValue("HourlyEmployee");
				education.selectToggle(null);
				defaultImageView.setImage(defaultImage);
				// update employee number for next entry
				employeeNo.setPromptText(Employee.nextEmployee());
			}
		});

		// icon to clear form inputs
		Image iconClear = new Image("file:Clear.png");
		ImageView viewiconClear = new ImageView(iconClear);
		viewiconClear.setFitWidth(100);
		viewiconClear.setFitHeight(100);
		viewiconClear.setPreserveRatio(true);
		// Button to clear form inputs
		Button buttonClear = new Button();
		buttonClear.setGraphic(viewiconClear);
		buttonClear.setStyle("-fx-background-color: #4F709C;");
		// Event handler for the Clear button
		buttonClear.setOnAction(e -> {
			// Show deletion confirmation message
			if (AlertManager.showConfirmation("Are you sure about the deletion process ? ", currentStage)) {
				firstName.clear();
				lastName.clear();
				designation.clear();
				email.clear();
				phoneNumber.clear();
				textFieldStreet.clear();
				textFieldCity.clear();
				textFieldCountry.clear();
				datePicker.setValue(null);
				employeeType.setValue("HourlyEmployee");
				education.selectToggle(null);
				defaultImageView.setImage(defaultImage);
			}
		});

		Image iconBack = new Image("file:Back.png");
		ImageView viewiconBack = new ImageView(iconBack);
		viewiconBack.setFitWidth(100);
		viewiconBack.setFitHeight(100);
		viewiconBack.setPreserveRatio(true);
		// Button to navigate back to the main screen
		Button buttonBack = new Button();
		buttonBack.setGraphic(viewiconBack);
		buttonBack.setStyle("-fx-background-color: #4F709C;");
		// Event handler for the back button
		buttonBack.setOnAction(e -> {
			try {
				new MainApp().start(currentStage);
			} catch (Exception e1) {
				e1.printStackTrace();
			}
		});

		HBox BottomHBox = new HBox(150);
		BottomHBox.getChildren().addAll(buttonAddDetails, buttonClear, buttonBack);
		BottomHBox.setAlignment(Pos.CENTER);
		// BorderPane layout
		BorderPane borderPaneCenter = new BorderPane();
		borderPaneCenter.setTop(photoBox);
		borderPaneCenter.setCenter(vBoxCenter);
		borderPaneCenter.setBottom(BottomHBox);
		borderPaneCenter.setStyle("-fx-background-color: #4F709C;");
		// Set up the main scene
		BorderPane root = new BorderPane();
		root.setCenter(borderPaneCenter);

		// Add the menu bar
		MenuBar menuBar = new MainApp().createMenuBar(currentStage);
		root.setTop(menuBar);

		// Create and show the scene
		Scene scene = new Scene(root, 400, 400);
		currentStage.setFullScreen(true);
		currentStage.setScene(scene);
		currentStage.show();
	}

	public static boolean validateInputs(TextField firstName, TextField lastName, DatePicker datePicker,
			TextField designation, TextField email, TextField phoneNumber, TextField TextFieldStreet,
			TextField TextFieldCity, TextField TextFieldCountry, ToggleGroup education, Stage primaryStage) {

		// Validate first name
		String getFirstName = firstName.getText();
		if (getFirstName == null || !Employee.isValidName(getFirstName)) {
			// Show error message
			AlertManager.showError("Invalid first name", primaryStage);
			// Clear the input field
			firstName.clear();
			// Return false if invalid
			return false;
		}
		// Validate last name
		String getLastName = lastName.getText();
		if (getLastName == null || !Employee.isValidName(getLastName)) {
			// Show error message
			AlertManager.showError("Invalid last name", primaryStage);
			// Clear the input field
			lastName.clear();
			// Return false if invalid
			return false;
		}
		// Validate Date of birth(age over 16 years)
		LocalDate selectedDate = datePicker.getValue();
		// Check if the date is null
		if (selectedDate == null) {
			// Show error message
			AlertManager.showError("Please select a date of birth", primaryStage);
			// Return false if the date is not selected
			return false;
		}
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
		String dateAsString = selectedDate.format(formatter);
		if (!Employee.isOverSixteen(dateAsString)) {
			// Show error message
			AlertManager.showError("Age must be over 16 years", primaryStage);
			// Reset the DatePicker value
			datePicker.setValue(null);
			// Return false if invalid
			return false;
		}
		String getDesignation = designation.getText();
		// Validate email
		String getEmail = email.getText();
		if (getEmail == null || !Employee.isValidEmail(getEmail)) {
			// Show error message
			AlertManager.showError("Invalid email address", primaryStage);
			// Clear the email field
			email.clear();
			// Return false if invalid
			return false;
		}
		// Validate phone number
		String getPhoneNumber = phoneNumber.getText();
		if (getPhoneNumber == null || !Employee.isValidPhoneNumber(getPhoneNumber)) {
			// Show error message
			AlertManager.showError("Invalid phone number It must be 9 digits and start with 056 or 059", primaryStage);
			// Clear the phone number field
			phoneNumber.clear();
			// Return false if invalid
			return false;
		}
		// Validate street, city, and country for address
		String getStreet = TextFieldStreet.getText();
		String getCity = TextFieldCity.getText();
		String getCountry = TextFieldCountry.getText();
		if (getStreet == null || !Address.isValidString(getStreet)) {
			// Show error message
			AlertManager.showError("Invalid street address", primaryStage);
			// Clear the street field
			TextFieldStreet.clear();
			// Return false if invalid
			return false;
		}
		if (getCity == null || !Address.isValidString(getCity)) {
			// Show error message
			AlertManager.showError("Invalid city", primaryStage);
			// Clear the city field
			TextFieldCity.clear();
			// Return false if invalid
			return false;
		}
		if (getCountry == null || !Address.isValidString(getCountry)) {
			// Show error message
			AlertManager.showError("Invalid country", primaryStage);
			// Clear the country field
			TextFieldCountry.clear();
			// Return false if invalid
			return false;
		}
		// Create Address object
		Address getAddress = new Address(getStreet, getCity, getCountry);
		// Check the selected instruction from the radio buttons
		String getSelectedRadioButtonEducation = null;
		if (education.getSelectedToggle() != null) {
			RadioButton selectedRadioButton = (RadioButton) education.getSelectedToggle();
			getSelectedRadioButtonEducation = selectedRadioButton.getText();
		}
		// Return true if all validations pass
		return true;
	}

}
