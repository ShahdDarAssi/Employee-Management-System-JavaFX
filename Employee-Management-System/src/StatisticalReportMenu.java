
// Shahd Dar Ass
//ID:1230652
import java.util.ArrayList;
import java.util.Collections;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.MenuBar;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class StatisticalReportMenu {

	// The current stage for the window
	private Stage currentStage;
	private String DisplayOption;

	// Constructor
	public StatisticalReportMenu(Stage previousStage, String DisplayOption) {
		// Close the previous stage
		previousStage.close();
		// Set the display option
		this.DisplayOption = DisplayOption;
		// Create a new stage
		this.currentStage = new Stage();
	}

	public void show() {

		// Get the list of employees from the EmployeeList class
		ArrayList<Employee> listEmployee = new ArrayList<>(EmployeeList.getListEmployee());
		// Create a TableView to display employee data
		TableView<Employee> tableView = ViewEmployee.createTableView();
		// Container to hold the table
		VBox tableContainer = new VBox(tableView);
		tableContainer.setAlignment(Pos.CENTER);

		BorderPane root = new BorderPane();
		// Set the background color
		root.setStyle("-fx-background-color: #4F709C;");

		// Check the display option and call the corresponding method to show data
		if (DisplayOption.equalsIgnoreCase("MaxSalarybyEmployeeType")) {

			MaxSalaryByEmployeeType(root, tableView);

		} else if (DisplayOption.equalsIgnoreCase("TotalPayment")) {

			TotalPayment(root);

		} else if (DisplayOption.equalsIgnoreCase("First name")) {

			sortByField(root, listEmployee, tableView);

		} else if (DisplayOption.equalsIgnoreCase("Last name")) {

			sortByField(root, listEmployee, tableView);

		} else if (DisplayOption.equalsIgnoreCase("Education")) {

			sortByField(root, listEmployee, tableView);

		} else if (DisplayOption.equalsIgnoreCase("Salary")) {
			sortBySalary(root, listEmployee, tableView);
		}

		// Create a menu bar and add it to the top of the window
		MenuBar menuBar = new MainApp().createMenuBar(currentStage);
		root.setTop(menuBar);
		// Create a scene and set it to the stage
		Scene scene = new Scene(root, 400, 300);
		currentStage.setTitle("View Employee");
		currentStage.setFullScreen(true);
		currentStage.setScene(scene);
		currentStage.show();

	}

	// Method to display employees with the highest salary by employee type
	private void MaxSalaryByEmployeeType(BorderPane root, TableView<Employee> tableView) {
		// Set the items to display the max salary by type
		tableView.setItems(EmployeeList.maxSalaryEmpType());
		VBox vBox = new VBox(50, createBackButton(), tableView);
		root.setCenter(vBox);

	}

	// Method to display the total payment for all employees
	private void TotalPayment(BorderPane root) {
		// Calculate the total payment from all employees
		double totalPayment = EmployeeList.totalPaymentEmployee();
		Label labelTotPay = new Label("Total Payment");
		labelTotPay.setTextFill(Color.WHITE);
		labelTotPay.setFont(new Font("Times New Roman", 20));
		// Convert total payment to string
		String totalPaymentStr = String.valueOf(totalPayment);
		// Button to display the total payment
		Button ButtonTP = new Button(totalPaymentStr);
		// Create a VBox container to hold the total payment label and button
		VBox totalPaymentBox = new VBox(20, labelTotPay, ButtonTP);
		totalPaymentBox.setAlignment(Pos.CENTER);
		// Create a final container for total payment and the back button
		VBox totalPaymentContainer = new VBox(20, totalPaymentBox, createBackButton());
		totalPaymentContainer.setAlignment(Pos.CENTER);
		root.setCenter(totalPaymentContainer);

	}

	// Method to sort employees by salary
	private void sortBySalary(BorderPane root, ArrayList<Employee> employeeList, TableView<Employee> tableView) {
		// Sort the employee list by salary
		Collections.sort(employeeList);
		ObservableList<Employee> obserEmployeeList = FXCollections.observableArrayList(employeeList);
		tableView.setItems(obserEmployeeList);
		VBox tableVBox = new VBox(50, createBackButton(), tableView);
		root.setCenter(tableVBox);

	}

	// Method to sort employees by a specific field (First Name, Last Name,
	// Education)
	private void sortByField(BorderPane root, ArrayList<Employee> employeeList, TableView<Employee> tableView) {
		// Sort the list based on the selected field using the Sort class
		Collections.sort(employeeList, new Sort(DisplayOption));
		updateTableView(root, employeeList, tableView);

	}

	// Method to create a back button that navigates to the main screen
	private Button createBackButton() {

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
		return buttonBack;
	}

	// Method to update the table view with sorted employee data
	private void updateTableView(BorderPane root, ArrayList<Employee> employeeList, TableView<Employee> tableView) {

		ObservableList<Employee> obserEmployeeList = FXCollections.observableArrayList(employeeList);
		tableView.setItems(obserEmployeeList);
		VBox tableVBox = new VBox(30, createBackButton(), tableView);

		root.setCenter(tableVBox);

	}

}