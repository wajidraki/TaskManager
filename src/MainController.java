import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import java.net.URL;
import java.util.ResourceBundle;

/**
 *
 * @author wajid
 */

public class MainController implements Initializable {
    
    @FXML private TextField titleField;
    @FXML private TextArea descriptionField;
    @FXML private ComboBox<String> priorityCombo;
    @FXML private ListView<Task> taskListView;
    @FXML private Label statusLabel;
    @FXML private CheckBox completedCheck;
    
    private ObservableList<Task> taskList;
    
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Initialize priority combo box
        priorityCombo.getItems().addAll("Low", "Medium", "High", "Urgent");
        priorityCombo.setValue("Medium");
        
        // Initialize task list
        taskList = FXCollections.observableArrayList();
        taskListView.setItems(taskList);
        
        // Add some sample tasks
        taskList.add(new Task("Buy groceries", "Milk, Eggs, Bread", "Medium"));
        taskList.add(new Task("Finish report", "Complete quarterly report", "High"));
        taskList.add(new Task("Call dentist", "Schedule appointment", "Low"));
        
        updateStatus();
    }
    
    @FXML
    private void handleAddTask() {
        String title = titleField.getText().trim();
        String description = descriptionField.getText().trim();
        String priority = priorityCombo.getValue();
        
        if (!title.isEmpty()) {
            Task newTask = new Task(title, description, priority);
            taskList.add(newTask);
            
            // Clear fields
            titleField.clear();
            descriptionField.clear();
            priorityCombo.setValue("Medium");
            completedCheck.setSelected(false);
            
            updateStatus();
        } else {
            showAlert("Error", "Task title cannot be empty!");
        }
    }
    
    @FXML
    private void handleDeleteTask() {
        Task selectedTask = taskListView.getSelectionModel().getSelectedItem();
        if (selectedTask != null) {
            taskList.remove(selectedTask);
            updateStatus();
        } else {
            showAlert("Error", "Please select a task to delete!");
        }
    }
    
    @FXML
    private void handleMarkComplete() {
        Task selectedTask = taskListView.getSelectionModel().getSelectedItem();
        if (selectedTask != null) {
            selectedTask.setCompleted(!selectedTask.isCompleted());
            taskListView.refresh();
            updateStatus();
        } else {
            showAlert("Error", "Please select a task!");
        }
    }
    
    @FXML
    private void handleEditTask() {
        Task selectedTask = taskListView.getSelectionModel().getSelectedItem();
        if (selectedTask != null) {
            titleField.setText(selectedTask.getTitle());
            descriptionField.setText(selectedTask.getDescription());
            priorityCombo.setValue(selectedTask.getPriority());
            completedCheck.setSelected(selectedTask.isCompleted());
            
            // Remove the task (will be re-added with edited values)
            taskList.remove(selectedTask);
        } else {
            showAlert("Error", "Please select a task to edit!");
        }
    }
    
    @FXML
    private void handleClearAll() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirm Clear");
        alert.setHeaderText("Clear All Tasks");
        alert.setContentText("Are you sure you want to clear all tasks?");
        
        if (alert.showAndWait().get() == ButtonType.OK) {
            taskList.clear();
            updateStatus();
        }
    }
    
    @FXML
    private void handleShowCompleted() {
        StringBuilder completedTasks = new StringBuilder("Completed Tasks:\n");
        for (Task task : taskList) {
            if (task.isCompleted()) {
                completedTasks.append("✓ ").append(task.getTitle()).append("\n");
            }
        }
        showAlert("Completed Tasks", completedTasks.toString());
    }
    
    private void updateStatus() {
        int total = taskList.size();
        int completed = 0;
        for (Task task : taskList) {
            if (task.isCompleted()) completed++;
        }
        statusLabel.setText("Tasks: " + total + " | Completed: " + completed + " | Pending: " + (total - completed));
    }
    
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}