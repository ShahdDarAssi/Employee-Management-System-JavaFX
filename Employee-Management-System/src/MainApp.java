

import javafx.application.Application;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class MainApp extends Application {

	private Stage primaryStage;

	@Override
	public void start(Stage primaryStage) throws Exception {

		this.primaryStage = primaryStage;

		// Create the root layout
		BorderPane root = new BorderPane();
		// Set the top menu bar and the main layout (center) of the BorderPane
		root.setTop(createMenuBar(primaryStage));
		root.setCenter(createMainLayout(primaryStage));
		// create a scene
		Scene scene = new Scene(root, 400, 400);
		primaryStage.setTitle("Employee Management System ");
		primaryStage.setMaximized(true);
		// set the scene
		primaryStage.setScene(scene);
		primaryStage.show();

	}

	// Create the menu bar
	public MenuBar createMenuBar(Stage primaryStage) {
		// Create the menu bar
		MenuBar menuBar = new MenuBar();
		// create a menu
		Menu employeeMenu1 = new Menu("Employee");
		Menu statiscalReportMenu2 = new Menu("Statiscal Report");
		Menu closemenu3 = new Menu("Close");
		Menu sortedEmployees = new Menu("Sorted Employee ");
		// Create menu items for the Employee menu
		MenuItem menuItemAddEmployee = new MenuItem("Add Employee ");
		MenuItem menuItemViewEmpoyee = new MenuItem("View Empoyee ");
		MenuItem menuItemReadFile = new MenuItem("Read File ");
		MenuItem menuItemSave = new MenuItem("Save ");
		// Create menu items for the Statistical Report menu
		MenuItem maxSalaryType = new MenuItem("Max Salary by Employee Type");
		MenuItem totalPayment = new MenuItem("Total Payment for All Employees");
		MenuItem sortByFirstName = new MenuItem("Sort by First Name");
		MenuItem sortByLastName = new MenuItem("Sort by Last Name");
		MenuItem sortByEducation = new MenuItem("Sort by Education");
		MenuItem sortBySalary = new MenuItem("Sort by Salary");

		MenuItem CloseItem = new MenuItem("Close");

		// Set keyboard accelerators for menu items
		menuItemAddEmployee.setAccelerator(KeyCombination.keyCombination("Ctrl+A"));
		menuItemViewEmpoyee.setAccelerator(KeyCombination.keyCombination("Ctrl+V"));
		menuItemReadFile.setAccelerator(KeyCombination.keyCombination("Ctrl+R"));
		menuItemSave.setAccelerator(KeyCombination.keyCombination("Ctrl+S"));
		maxSalaryType.setAccelerator(KeyCombination.keyCombination("Ctrl+M"));
		totalPayment.setAccelerator(KeyCombination.keyCombination("Ctrl+T"));
		sortByFirstName.setAccelerator(KeyCombination.keyCombination("Ctrl+1"));
		sortByLastName.setAccelerator(KeyCombination.keyCombination("Ctrl+2"));
		sortByEducation.setAccelerator(KeyCombination.keyCombination("Ctrl+3"));
		sortBySalary.setAccelerator(KeyCombination.keyCombination("Ctrl+4"));
		CloseItem.setAccelerator(KeyCombination.keyCombination("Ctrl+C"));

		// Add the menus to the menu bar
		menuBar.getMenus().addAll(employeeMenu1, statiscalReportMenu2, closemenu3);
		// Add items to the Employee menu
		employeeMenu1.getItems().addAll(menuItemAddEmployee, menuItemViewEmpoyee, menuItemReadFile, menuItemSave);
		// Add sorting options to the Sorted Employee menu
		sortedEmployees.getItems().addAll(sortByFirstName, sortByLastName, sortByEducation, sortBySalary);
		// Add the statistical report
		statiscalReportMenu2.getItems().addAll(maxSalaryType, totalPayment, sortedEmployees);

		closemenu3.getItems().add(CloseItem);

		// Set actions for menu items
		menuItemAddEmployee.setOnAction(event -> {
			new AddEmployee(primaryStage).show();
		});
		menuItemViewEmpoyee.setOnAction(event -> {
			new ViewEmployee(primaryStage).show();
		});

		menuItemReadFile.setOnAction(event -> {
			new ReadandSaveFile(primaryStage, "read").show();
		});
		menuItemSave.setOnAction(event -> {
			new ReadandSaveFile(primaryStage, "save").show();

		});
		// Statistical report actions
		maxSalaryType.setOnAction(event -> {
			new StatisticalReportMenu(primaryStage, "MaxSalarybyEmployeeType").show();
		});

		totalPayment.setOnAction(event -> {
			new StatisticalReportMenu(primaryStage, "TotalPayment").show();
		});

		sortByFirstName.setOnAction(event -> {
			new StatisticalReportMenu(primaryStage, "First Name").show();
		});

		sortByLastName.setOnAction(event -> {
			new StatisticalReportMenu(primaryStage, "Last Name").show();
		});

		sortByEducation.setOnAction(event -> {
			new StatisticalReportMenu(primaryStage, "Education").show();
		});

		sortBySalary.setOnAction(event -> {
			new StatisticalReportMenu(primaryStage, "Salary").show();
		});
		// Close menu action
		CloseItem.setOnAction(e -> {
			if (AlertManager.showConfirmation(" Do you want to confirm the close ? ", primaryStage)) {
				primaryStage.close();
			}
		});
		return menuBar;
	}

	// Create the main layout (tabs)
	private BorderPane createMainLayout(Stage primaryStage) {

		TabPane tabPane = createTabPane();
		BorderPane mainLayout = new BorderPane();
		mainLayout.setCenter(tabPane);

		return mainLayout;
	}

	// Create TabPane with tabs
	private TabPane createTabPane() {

		Tab tab1 = new Tab("Employee Record");
		tab1.setClosable(false);
		tab1.setContent(createEmployeeRecordContent());

		Tab tab2 = new Tab("Statistical Report");
		tab2.setClosable(false);
		tab2.setContent(createStatisticalReportContent());

		TabPane tabPane = new TabPane(tab1, tab2);
		tabPane.setStyle("-fx-background-color: #4F709C;");

		return tabPane;
	}

	// Create content for Employee Record tab
	private BorderPane createEmployeeRecordContent() {
		Image image = new Image("file:Employee Management.png");
		ImageView imageView = new ImageView(image);
		imageView.setPreserveRatio(true);
		imageView.setFitHeight(500);
		imageView.setFitWidth(500);

		VBox leftContent = new VBox(20);
		leftContent.setAlignment(Pos.CENTER);
		leftContent.getChildren().addAll(createButtonsForEmployeeRecord(primaryStage));

		HBox centerBox = new HBox(20);
		centerBox.setPadding(new Insets(20));
		centerBox.setAlignment(Pos.CENTER);
		centerBox.getChildren().addAll(leftContent, imageView);

		BorderPane employeeRecordLayout = new BorderPane();
		employeeRecordLayout.setCenter(centerBox);

		return employeeRecordLayout;
	}

	// Create content for Statistical Report tab
	private BorderPane createStatisticalReportContent() {
		Image image = new Image("file:EmployeeManagement.jpg");
		ImageView imageView = new ImageView(image);
		imageView.setPreserveRatio(true);
		imageView.setFitHeight(500);
		imageView.setFitWidth(500);

		VBox leftContent = new VBox(20);
		leftContent.setAlignment(Pos.CENTER);
		leftContent.getChildren().addAll(createButtonsForStatisticalReport(primaryStage));

		HBox centerBox = new HBox(20);
		centerBox.setPadding(new Insets(20));
		centerBox.setAlignment(Pos.CENTER);
		centerBox.getChildren().addAll(leftContent, imageView);

		BorderPane employeeRecordLayout = new BorderPane();
		employeeRecordLayout.setCenter(centerBox);

		return employeeRecordLayout;

	}

	// Create buttons for Employee Record tab
	private VBox createButtonsForEmployeeRecord(Stage primaryStage) {

		// Create buttons with icons for Add, View, Read, and Save
		Image addIconImage = new Image("file:addIcone.png");
		ImageView addIcon = new ImageView(addIconImage);
		addIcon.setFitWidth(100);
		addIcon.setFitHeight(100);

		Image viewIconImage = new Image("file:viewIcon.png");
		ImageView viewIcon = new ImageView(viewIconImage);
		viewIcon.setFitWidth(100);
		viewIcon.setFitHeight(100);

		Image readIconImage = new Image("file:read.png");
		ImageView readIcon = new ImageView(readIconImage);
		readIcon.setFitWidth(100);
		readIcon.setFitHeight(100);

		Image saveIconImage = new Image("file:save.png");
		ImageView saveIcon = new ImageView(saveIconImage);
		saveIcon.setFitWidth(100);
		saveIcon.setFitHeight(100);

		Button buttonAddIcon = new Button();
		buttonAddIcon.setGraphic(addIcon);
		buttonAddIcon.setStyle("-fx-background-color: #4F709C;");

		Button buttonViewIcon = new Button();
		buttonViewIcon.setGraphic(viewIcon);
		buttonViewIcon.setStyle("-fx-background-color: #4F709C;");

		Button buttonReadIcon = new Button();
		buttonReadIcon.setGraphic(readIcon);
		buttonReadIcon.setStyle("-fx-background-color: #4F709C;");

		Button buttonSaveIcon = new Button();
		buttonSaveIcon.setGraphic(saveIcon);
		buttonSaveIcon.setStyle("-fx-background-color: #4F709C;");

		// Set button size
		buttonAddIcon.setPrefSize(200, 100);
		buttonViewIcon.setPrefSize(200, 100);
		buttonReadIcon.setPrefSize(200, 100);
		buttonSaveIcon.setPrefSize(200, 100);

		// Set button actions
		buttonAddIcon.setOnAction(event -> {
			new AddEmployee(primaryStage).show();
		});
		buttonViewIcon.setOnAction(event -> {
			new ViewEmployee(primaryStage).show();
		});
		buttonReadIcon.setOnAction(event -> {
			new ReadandSaveFile(primaryStage, "read").show();
		});
		buttonSaveIcon.setOnAction(event -> {
			new ReadandSaveFile(primaryStage, "save").show();

		});
		// Layout for buttons
		HBox hBoxbutton1 = new HBox(20, buttonAddIcon, buttonViewIcon);
		HBox hBoxbutton2 = new HBox(20, buttonReadIcon, buttonSaveIcon);

		// VBox for buttons
		VBox LeftBox = new VBox(50);
		LeftBox.getChildren().addAll(hBoxbutton1, hBoxbutton2);

		return LeftBox;

	}

	// Create buttons for Statistical Report tab
	private VBox createButtonsForStatisticalReport(Stage primaryStage) {

		// Create buttons with icons for report actions

		Image IconMaxSalary = new Image("file:Max.png");
		ImageView viewIconMaxSalary = new ImageView(IconMaxSalary);
		viewIconMaxSalary.setFitWidth(100);
		viewIconMaxSalary.setFitHeight(100);

		Image IconTotalPayment = new Image("file:total.png");
		ImageView viewIconTotalPayment = new ImageView(IconTotalPayment);
		viewIconTotalPayment.setFitWidth(100);
		viewIconTotalPayment.setFitHeight(100);

		Image sortIcon = new Image("file:Sort.png");
		ImageView ViewSortIcon = new ImageView(sortIcon);
		ViewSortIcon.setFitWidth(100);
		ViewSortIcon.setFitHeight(100);

		Button btnMaxSalary = new Button();
		btnMaxSalary.setGraphic(viewIconMaxSalary);
		btnMaxSalary.setStyle("-fx-background-color: #4F709C;");

		Button btnTotalPayment = new Button();
		btnTotalPayment.setGraphic(viewIconTotalPayment);
		btnTotalPayment.setStyle("-fx-background-color: #4F709C;");

		ComboBox<String> employeeType = new ComboBox<>();
		employeeType.getItems().addAll("Salary", "First name", "last name", "Education");
		employeeType.setStyle("-fx-border-color: #EDE682;-fx-background-color: #DDEAF6; -fx-border-width: 2px;");

		Text text = new Text("Sort By ");
		text.setFill(Color.BLACK);
		text.setFont(new Font("Times New Roman", 20));

		VBox vboxSort = new VBox(ViewSortIcon, text);

		Button btnSortEmployees = new Button();
		btnSortEmployees.setGraphic(vboxSort);
		btnSortEmployees.setStyle("-fx-background-color: #4F709C;");

		HBox hBoxSort = new HBox(5, btnSortEmployees, employeeType);
		hBoxSort.setAlignment(Pos.CENTER);

		// Set button size
		btnMaxSalary.setPrefSize(200, 100);
		btnTotalPayment.setPrefSize(200, 100);
		btnSortEmployees.setPrefSize(200, 100);

		// Set button actions
		btnMaxSalary.setOnAction(event -> {
			new StatisticalReportMenu(primaryStage, "MaxSalarybyEmployeeType").show();
		});
		btnTotalPayment.setOnAction(event -> {
			new StatisticalReportMenu(primaryStage, "TotalPayment").show();
		});
		btnSortEmployees.setOnAction(event -> {
			new StatisticalReportMenu(primaryStage, employeeType.getValue()).show();
		});

		// Layout for buttons
		HBox hBoxbutton1 = new HBox(20, btnMaxSalary, btnTotalPayment);
		HBox hBoxbutton2 = new HBox(20, hBoxSort);

		// VBox for buttons
		VBox LeftBox = new VBox(50);
		LeftBox.getChildren().addAll(hBoxbutton1, hBoxbutton2);

		return LeftBox;

	}

	public static void main(String[] args) {
		launch(args);
	}

}