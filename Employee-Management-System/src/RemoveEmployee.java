
// Shahd Dar Assi 
// ID : 1230652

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
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class RemoveEmployee {

	// List of employees
	private ArrayList<Employee> listEmployee;
	// Current index of the employee being viewed
	private int currentIndex;
	// Employee to be removed
	private Employee removeEmployee;
	// Current stage
	private Stage currentStage;

	public RemoveEmployee(Employee removeEmployee, Stage previousStage) {
		// Close the previous screen
		previousStage.close();
		// Get the list of employees
		this.listEmployee = EmployeeList.getListEmployee();
		// Get the index of the employee to remove
		currentIndex = listEmployee.indexOf(removeEmployee);
		// Set the employee to remove
		this.removeEmployee = listEmployee.get(currentIndex);
		// Create a new stage
		this.currentStage = new Stage();
	}

	public void show() {

		// Create Text labels for employee fields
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
		Text TextAddress = new Text("Address : ");
		UpdateEmployee.setTextProperties(TextAddress);
		Text TextStreet = new Text("Street ");
		UpdateEmployee.setTextProperties(TextStreet);
		Text TextCity = new Text("City ");
		UpdateEmployee.setTextProperties(TextCity);
		Text TextCountry = new Text("Country ");
		UpdateEmployee.setTextProperties(TextCountry);
		Text TextEmployeeType = new Text("Employee Type  ");
		UpdateEmployee.setTextProperties(TextEmployeeType);

		// Set TextFields with employee data
		TextField employeeNo = new TextField(removeEmployee.getEmpno());
		setTextFieldProperties(employeeNo);
		TextField firstNameField = new TextField(removeEmployee.getFirstName());
		setTextFieldProperties(firstNameField);
		TextField lastNameField = new TextField(removeEmployee.getLastName());
		setTextFieldProperties(lastNameField);
		TextField designationField = new TextField(removeEmployee.getDesignation());
		setTextFieldProperties(designationField);
		TextField emailField = new TextField(removeEmployee.getEmail());
		setTextFieldProperties(emailField);
		TextField phoneNumberField = new TextField(removeEmployee.getPhoneNumber());
		setTextFieldProperties(phoneNumberField);
		// Get employee address details
		Address address = removeEmployee.getAddress();
		TextField streetField = new TextField(address.getStreet());
		setTextFieldProperties(streetField);
		TextField cityField = new TextField(address.getCity());
		setTextFieldProperties(cityField);
		TextField countryField = new TextField(address.getCountry());
		setTextFieldProperties(countryField);

		// Set DatePicker for date of birth with proper formatting
		String dateString = removeEmployee.getDateOfBirth();
		DatePicker datePicker = new DatePicker();
		if (dateString != null && !dateString.isEmpty()) {
			try {
				DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
				LocalDate date = LocalDate.parse(dateString, formatter);
				datePicker.setValue(date);
				// Disable interactions with the DatePicker
				datePicker.setMouseTransparent(true);
				// Disable focus traversal
				datePicker.setFocusTraversable(false);

			} catch (DateTimeParseException e) {
				// Show error if date format is invalid
				String message = "Invalid date format: " + dateString;
				AlertManager.showError(message, currentStage);
			}
		}

		// ImageViews for navigation buttons (next , previous)
		ImageView nextEmployeePhoto = new ImageView(new Image("file:next.png"));
		ImageView BackItemEmployeePhoto = new ImageView(new Image("file:previous.png"));
		nextEmployeePhoto.setFitWidth(100);
		nextEmployeePhoto.setFitHeight(100);
		BackItemEmployeePhoto.setFitWidth(100);
		BackItemEmployeePhoto.setFitHeight(100);

		Button nextButton = new Button();
		nextButton.setGraphic(nextEmployeePhoto);
		nextButton.setStyle("-fx-background-color: #4F709C;");
		Button BackItemButton = new Button();
		BackItemButton.setGraphic(BackItemEmployeePhoto);
		BackItemButton.setStyle("-fx-background-color: #4F709C;");

		// Remove employee button with delete icon
		Button removeEmployeeButton = new Button();
		Image iconremove = new Image("file:del.png");
		ImageView viewIconremove = new ImageView(iconremove);
		viewIconremove.setFitWidth(100);
		viewIconremove.setFitHeight(100);
		viewIconremove.setPreserveRatio(true);
		removeEmployeeButton.setGraphic(viewIconremove);
		removeEmployeeButton.setStyle("-fx-background-color: #4F709C;");

		// Back button with icon to go back to the employee list view
		Button backButton = new Button();
		Image iconBack = new Image("file:Back.png");
		ImageView viewIconBack = new ImageView(iconBack);
		viewIconBack.setFitWidth(100);
		viewIconBack.setFitHeight(100);
		viewIconBack.setPreserveRatio(true);
		backButton.setGraphic(viewIconBack);
		backButton.setStyle("-fx-background-color: #4F709C;");

		// HBox for navigation between employees (next , previous)
		HBox moveBetweenItemBox = new HBox(20, BackItemButton, nextButton);
		moveBetweenItemBox.setAlignment(Pos.CENTER);
		// HBox for action buttons (back , remove)
		HBox buttonBox = new HBox(10, backButton, removeEmployeeButton);
		buttonBox.setAlignment(Pos.CENTER_LEFT);

		// Action event for removing employee
		removeEmployeeButton.setOnAction(e -> {
			if (AlertManager.showConfirmation("Are you sure you want to remove employee data ? ", currentStage)) {
				// Delete the employee from the list
				EmployeeList.deleteEmployee(removeEmployee);
			}
		});

		// Navigation action for next employee
		nextButton.setOnAction(e -> {
			if (currentIndex < listEmployee.size() - 1) {
				currentIndex++;
				removeEmployee = listEmployee.get(currentIndex);
				// Refresh the form with the next employee
				show();
			}
		});

		// Navigation action for previous employee
		BackItemButton.setOnAction(e -> {
			if (currentIndex > 0) {
				currentIndex--;
				removeEmployee = listEmployee.get(currentIndex);
				// Refresh the form with the previous employee
				show();
			}

		});

		// Back button action to return to the employee view
		backButton.setOnAction(e -> {
			// Go back to the ViewEmployee screen
			new ViewEmployee(currentStage).show();
		});

		// Employee photo view
		ImageView employeePhoto = new ImageView(removeEmployee.getEmployeePhoto());
		employeePhoto.setFitWidth(150);
		employeePhoto.setFitHeight(150);
		employeePhoto.setPreserveRatio(true);

		// Create the employee form using GridPane for the fields
		GridPane gridPane = UpdateEmployee.createEmployeeForm(empno, employeeNo, textFirstName, firstNameField,
				textLastName, lastNameField, textDateOfBirth, datePicker, textDesignation, designationField, texTEmail,
				emailField, textPhoneNumber, phoneNumberField, TextAddress, TextStreet, streetField, TextCity,
				cityField, TextCountry, countryField);

		// Create VBox for the employee type and education sections
		VBox vboxTextEmployeeTypeAndeducation = new VBox(10); // Use 10 as the spacing between elements
		vboxTextEmployeeTypeAndeducation.getChildren().addAll(createEducation(), createEmployeeType());// ******
		vboxTextEmployeeTypeAndeducation.setPadding(new Insets(10)); // Add some padding to the VBox
		vboxTextEmployeeTypeAndeducation.setAlignment(Pos.CENTER);

		// Create VBox for the main form content
		VBox VBoxCenter = new VBox(15, employeePhoto, gridPane, moveBetweenItemBox, buttonBox);
		VBoxCenter.setPadding(new Insets(20));
		VBoxCenter.setAlignment(Pos.CENTER);

		HBox hBoxContent = new HBox(20);
		hBoxContent.getChildren().addAll(VBoxCenter, vboxTextEmployeeTypeAndeducation);
		hBoxContent.setStyle("-fx-background-color: #4F709C;");

		// Create the BorderPane to place the HBox in the Content
		BorderPane root = new BorderPane();
		root.setCenter(hBoxContent);

		// Add the menu bar
		MenuBar menuBar = new MainApp().createMenuBar(currentStage);
		root.setTop(menuBar);

		// Create and show the scene
		Scene scene = new Scene(root, 600, 700);
		currentStage.setTitle("Employee Form");
		currentStage.setFullScreen(true);
		currentStage.setScene(scene);
		currentStage.show();

	}

	// Set properties for TextFields
	public void setTextFieldProperties(TextField textField) {
		textField.setFocusTraversable(false);
		textField.setMouseTransparent(true);
	}

	private VBox createEmployeeType() {

		// Declare a ComboBox
		ComboBox<String> employeeType = new ComboBox<>();
		// Add different employee types to the ComboBox
		employeeType.getItems().addAll("HourlyEmployee", "SalariedEmployee", "CommessionEmployee",
				"EmployeeBasedComession");

		// Define Text labels for different fields based on employee type
		Text textHours = new Text("Hours");
		UpdateEmployee.setTextProperties(textHours);
		Text textRate = new Text("Rate");
		UpdateEmployee.setTextProperties(textRate);
		Text annualSalaryText = new Text("Annual Salary");
		UpdateEmployee.setTextProperties(annualSalaryText);
		Text soldItemsPerMonthText = new Text("Sold Items Per Month");
		UpdateEmployee.setTextProperties(soldItemsPerMonthText);
		Text basedOnSalaryText = new Text("based On Salary");
		UpdateEmployee.setTextProperties(basedOnSalaryText);
		// Define TextField inputs for user data
		TextField textFieldHours = new TextField();
		TextField textFieldRate = new TextField();
		TextField annualSalaryTextField = new TextField();
		TextField soldItemsPerMonthTextField = new TextField();
		TextField basedOnSalaryTextField = new TextField();
		// Define the Salary text and field
		Text textSalary = new Text("Salary");
		UpdateEmployee.setTextProperties(textSalary);
		String salary = String.valueOf(removeEmployee.Payment());
		TextField textFieldsalary = new TextField(salary);
		// Create a HBox to hold the selected employee type fields
		HBox hBoxemployeeType = new HBox(20);
		// Set the default employee type in the ComboBox based on the UpdateToEmployee
		// instance
		if (removeEmployee instanceof HourlyEmployee)
			employeeType.setValue("HourlyEmployee");
		else if (removeEmployee instanceof SalariedEmployee) {
			employeeType.setValue("SalariedEmployee");
		} else if (removeEmployee instanceof CommessionEmployee) {
			employeeType.setValue("CommessionEmployee");
		} else if (removeEmployee instanceof EmployeeBasedComession) {
			employeeType.setValue("EmployeeBasedComession");
		}
		// Update the fields based on the selected employee type
		if (employeeType.getValue().equals("HourlyEmployee")) {
			hBoxemployeeType.getChildren().addAll(textHours, textFieldHours, textRate, textFieldRate, textSalary,
					textFieldsalary);
			// Cast the UpdateToEmployee to HourlyEmployee and populate the fields
			HourlyEmployee hourlyEmployee = (HourlyEmployee) removeEmployee;
			textFieldHours.setText(String.valueOf(hourlyEmployee.getHours()));
			textFieldRate.setText(String.valueOf(hourlyEmployee.getRate()));
			textFieldsalary.setText(String.valueOf(hourlyEmployee.Payment()));
		}
		if (employeeType.getValue().equals("SalariedEmployee")) {
			hBoxemployeeType.getChildren().addAll(annualSalaryText, annualSalaryTextField, textSalary, textFieldsalary);
			// Cast the UpdateToEmployee to SalariedEmployee and populate the fields
			SalariedEmployee salariedEmployee = (SalariedEmployee) removeEmployee;
			annualSalaryTextField.setText(String.valueOf(salariedEmployee.getAnnualSalary()));
			textFieldsalary.setText(String.valueOf(salariedEmployee.Payment()));
		}
		if (employeeType.getValue().equals("CommessionEmployee")) {
			hBoxemployeeType.getChildren().addAll(soldItemsPerMonthText, soldItemsPerMonthTextField, textSalary,
					textFieldsalary);
			// Cast the UpdateToEmployee to CommessionEmployee and populate the fields
			CommessionEmployee commessionEmployee = (CommessionEmployee) removeEmployee;
			soldItemsPerMonthTextField.setText(String.valueOf(commessionEmployee.getSoldItemsPerMonth()));
			textFieldsalary.setText(String.valueOf(commessionEmployee.Payment()));
		}
		if (employeeType.getValue().equals("EmployeeBasedComession")) {
			hBoxemployeeType.getChildren().addAll(soldItemsPerMonthText, soldItemsPerMonthTextField, basedOnSalaryText,
					basedOnSalaryTextField, textSalary, textFieldsalary);
			// Cast the UpdateToEmployee to EmployeeBasedComession and populate the fields
			EmployeeBasedComession employeeBasedComession = (EmployeeBasedComession) removeEmployee;
			soldItemsPerMonthTextField.setText(String.valueOf(employeeBasedComession.getSoldItemsPerMonth()));
			basedOnSalaryTextField.setText(String.valueOf(employeeBasedComession.getBasedOnSalary()));
			textFieldsalary.setText(String.valueOf(employeeBasedComession.Payment()));
		}

		// Disable mouse interaction for the ComboBox
		employeeType.setMouseTransparent(true);
		textFieldHours.setMouseTransparent(true);
		textFieldRate.setMouseTransparent(true);
		annualSalaryTextField.setMouseTransparent(true);
		soldItemsPerMonthTextField.setMouseTransparent(true);
		basedOnSalaryTextField.setMouseTransparent(true);
		textFieldsalary.setMouseTransparent(true);

		// Create a VBox
		VBox vBox = new VBox(20);
		vBox.getChildren().addAll(employeeType, hBoxemployeeType);
		return vBox;
	}

	private VBox createEducation() {

		// Create a ToggleGroup to group the radio buttons together
		ToggleGroup education = new ToggleGroup();

		// Create RadioButton instances for different education levels
		RadioButton phd = new RadioButton("Doctor of philosophy");
		RadioButton mastre = new RadioButton("Mastre");
		RadioButton ba = new RadioButton("Bachelor of Arts");
		RadioButton secondarySchool = new RadioButton("Secondary School");
		RadioButton primarySchool = new RadioButton("Primary School");

		Text TextEducation = new Text(" Education : ");
		UpdateEmployee.setTextProperties(TextEducation);

		VBox VBoxEducation = new VBox(10, TextEducation, phd, mastre, ba, secondarySchool, primarySchool);
		// Set the ToggleGroup for each radio button
		phd.setToggleGroup(education);
		mastre.setToggleGroup(education);
		ba.setToggleGroup(education);
		secondarySchool.setToggleGroup(education);
		primarySchool.setToggleGroup(education);

		String defaultStyle = "-fx-text-fill: #FFCD4B; -fx-font-family: 'Times New Roman'; -fx-font-size: 15px;";
		String pressedStyle = "-fx-text-fill: #FFCD4B; -fx-font-family: 'Times New Roman'; -fx-font-size: 20px;";
		phd.setStyle(defaultStyle);
		mastre.setStyle(defaultStyle);
		ba.setStyle(defaultStyle);
		secondarySchool.setStyle(defaultStyle);
		primarySchool.setStyle(defaultStyle);

		String educationLevelFromObject = removeEmployee.getEducation();
		if (educationLevelFromObject.equals("Doctor of philosophy")) {
			education.selectToggle(phd);
			phd.setStyle(pressedStyle);
		} else if (educationLevelFromObject.equals("Mastre")) {
			education.selectToggle(mastre);
			mastre.setStyle(pressedStyle);
		} else if (educationLevelFromObject.equals("Bachelor of Arts")) {
			education.selectToggle(ba);
			ba.setStyle(pressedStyle);
		} else if (educationLevelFromObject.equals("Secondary School")) {
			education.selectToggle(secondarySchool);
			secondarySchool.setStyle(pressedStyle);
		} else if (educationLevelFromObject.equals("Primary School")) {
			education.selectToggle(primarySchool);
			primarySchool.setStyle(pressedStyle);
		}
		// Make radio buttons immutable
		phd.setMouseTransparent(true);
		mastre.setMouseTransparent(true);
		ba.setMouseTransparent(true);
		secondarySchool.setMouseTransparent(true);
		primarySchool.setMouseTransparent(true);

		return VBoxEducation;

	}

}
