
// Shahd Dar Assi
// ID : 1230652

import javafx.application.Application;

import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.MenuBar;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class ViewEmployee {

	// Current stage of the ViewEmployee screen
	protected Stage currentStage;

	protected Button buttonUpdate = new Button();
	protected Button buttonDeleteEmployee = new Button();
	protected Button buttonBack = new Button();
	// Input field for employee no
	protected TextField textFieldempno = new TextField();

	// Default constructor
	public ViewEmployee() {
	}

	// Constructor that closes the previous stage and creates a new stage
	public ViewEmployee(Stage previousStage) {
		// Close the previous stage
		previousStage.close();
		// Initialize a new stage
		this.currentStage = new Stage();
	}

	// Method to display the View Employee window
	public void show() {
		// Create a TableView to display employee data
		TableView<Employee> tableView = createTableView();
		// Set the table data to the list of all employees
		tableView.setItems(EmployeeList.getAllEmployees());
		// Create a label for the employee no
		Label EmployeeNoLibal = new Label("Employee No");
		EmployeeNoLibal.setTextFill(Color.BLACK);
		EmployeeNoLibal.setFont(new Font("Times New Roman", 20));

		// Create search button with an icon
		Image iconSearch = new Image("file:Search.png");
		ImageView viewIconSearch = new ImageView(iconSearch);
		viewIconSearch.setFitWidth(100);
		viewIconSearch.setFitHeight(100);
		viewIconSearch.setPreserveRatio(true);
		Button buttonSearch = new Button();
		buttonSearch.setGraphic(viewIconSearch);
		buttonSearch.setStyle("-fx-background-color: #BCCCDC;");

		// Create update button with an icon
		Image iconUpdate = new Image("file:Update.png");
		ImageView viewIconUpdate = new ImageView(iconUpdate);
		viewIconUpdate.setFitWidth(100);
		viewIconUpdate.setFitHeight(100);
		viewIconUpdate.setPreserveRatio(true);
		buttonUpdate.setGraphic(viewIconUpdate);
		buttonUpdate.setStyle("-fx-background-color: #BCCCDC;");

		// Create delete button with an icon
		Image iconDelete = new Image("file:Delete.png");
		ImageView viewIconDelete = new ImageView(iconDelete);
		viewIconDelete.setFitWidth(100);
		viewIconDelete.setFitHeight(100);
		viewIconDelete.setPreserveRatio(true);
		buttonDeleteEmployee.setGraphic(viewIconDelete);
		buttonDeleteEmployee.setStyle("-fx-background-color: #BCCCDC;");

		// Create back button with an icon
		Image iconBack = new Image("file:Back.png");
		ImageView viewIconBack = new ImageView(iconBack);
		viewIconBack.setFitWidth(100);
		viewIconBack.setFitHeight(100);
		viewIconBack.setPreserveRatio(true);
		buttonBack.setGraphic(viewIconBack);
		buttonBack.setStyle("-fx-background-color: #BCCCDC;");

		// Create an HBox for employee number input
		HBox HBoxempno = new HBox(20, EmployeeNoLibal, textFieldempno);
		HBoxempno.setPadding(new Insets(30, 20, 1, 1));
		// Create an HBox for action buttons
		HBox HBoxchois = new HBox(50, buttonSearch, buttonUpdate, buttonDeleteEmployee);
		HBoxchois.setPadding(new Insets(10, 30, 10, 30));
		// Create a VBox for layout
		VBox VBoxCenter = new VBox(40, HBoxempno, HBoxchois, tableView, buttonBack);
		VBoxCenter.setStyle("-fx-background-color: #BCCCDC;");

		// Search button event handler
		buttonSearch.setOnAction(e -> {
			String empno = textFieldempno.getText();
			// Validate input
			if (empno == null || empno.trim().isEmpty()) {
				AlertManager.showError("Please enter a valid Employee No", currentStage);
				return;
			}
			// Search for employees
			ObservableList<Employee> searchResults = EmployeeList.SearchEmployee(empno, currentStage);
			// Show results or display a message if no results are found
			if (searchResults.isEmpty()) {
				String message = "No employee found with Employee No : " + empno;
				AlertManager.showInformationMessage(message, currentStage);
				textFieldempno.clear();
			} else {
				tableView.setItems(searchResults);
			}

		});

		// Set event handlers for the buttons using a custom event handler
		ButtonEventHandler eventHandler = new ButtonEventHandler(this);
		buttonUpdate.setOnAction(eventHandler);
		buttonDeleteEmployee.setOnAction(eventHandler);
		buttonBack.setOnAction(eventHandler);

		// Create a BorderPane layout and add the menu bar and main content
		BorderPane root = new BorderPane();
		root.setCenter(VBoxCenter);

		// Add the menu bar
		MenuBar menuBar = new MainApp().createMenuBar(currentStage);
		root.setTop(menuBar);

		// Create and show the scene
		Scene scene = new Scene(root, 400, 300);
		currentStage.setTitle("View Employee");
		currentStage.setFullScreen(true);
		currentStage.setScene(scene);
		currentStage.show();
	}

	// Method to create the TableView for displaying employees
	public static TableView<Employee> createTableView() {

		TableView<Employee> tableView = new TableView<>();

		tableView.setStyle(
				"-fx-background-color: #BCCCDC; -fx-border-color: #4F709C; -fx-border-width: 3px; -fx-cell-spacing: 100px");
		// Automatically adjusts column widths to fit the TableView's total width.
		tableView.setColumnResizePolicy(tableView.CONSTRAINED_RESIZE_POLICY);

		// Create table columns
		TableColumn<Employee, String> empnoColumn = new TableColumn<>("Employee No");
		empnoColumn.setCellValueFactory(new PropertyValueFactory<>("empno"));

		TableColumn<Employee, String> FirstNameColumn = new TableColumn<>("First Name");
		FirstNameColumn.setCellValueFactory(new PropertyValueFactory<>("firstName"));

		TableColumn<Employee, String> LastNameColumn = new TableColumn<>("Last Name");
		LastNameColumn.setCellValueFactory(new PropertyValueFactory<>("lastName"));

		TableColumn<Employee, String> dateOfBirthColumn = new TableColumn<>("Date Of Birth");
		dateOfBirthColumn.setCellValueFactory(new PropertyValueFactory<>("dateOfBirth"));

		// Create nested columns for address
		TableColumn<Employee, String> streetColumn = new TableColumn<>("Street");
		streetColumn.setCellValueFactory(e -> new SimpleStringProperty(e.getValue().getAddress().getStreet()));

		TableColumn<Employee, String> cityColumn = new TableColumn<>("City");
		cityColumn.setCellValueFactory(e -> new SimpleStringProperty(e.getValue().getAddress().getCity()));

		TableColumn<Employee, String> countryColumn = new TableColumn<>("Country");
		countryColumn.setCellValueFactory(e -> new SimpleStringProperty(e.getValue().getAddress().getCountry()));

		TableColumn<Employee, String> addressColumn = new TableColumn<>("Address");
		addressColumn.getColumns().addAll(streetColumn, cityColumn, countryColumn);

		TableColumn<Employee, String> phoneNumberColumn = new TableColumn<>("Phone Number");
		phoneNumberColumn.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));

		TableColumn<Employee, String> emailColumn = new TableColumn<>("Email");
		emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));

		TableColumn<Employee, String> designationColumn = new TableColumn<>("Designation");
		designationColumn.setCellValueFactory(new PropertyValueFactory<>("designation"));

		TableColumn<Employee, String> educationColumn = new TableColumn<>("Education");
		educationColumn.setCellValueFactory(new PropertyValueFactory<>("education"));

		TableColumn<Employee, String> objectTypeColumn = new TableColumn<>("Employee Type");

		objectTypeColumn.setCellValueFactory(e -> {
			String objectType = e.getValue().getClass().getSimpleName();
			return new SimpleStringProperty(objectType);
		});

		TableColumn<Employee, Double> paymentColumn = new TableColumn<>("Salary");

		paymentColumn.setCellValueFactory(e -> {
			Employee employee = e.getValue();
			return new SimpleDoubleProperty(employee.Payment()).asObject();
		});

		// Add all columns to the TableView
		tableView.getColumns().addAll(empnoColumn, objectTypeColumn, FirstNameColumn, LastNameColumn, dateOfBirthColumn,
				addressColumn, phoneNumberColumn, emailColumn, designationColumn, educationColumn, paymentColumn);

		return tableView;
	}

}
