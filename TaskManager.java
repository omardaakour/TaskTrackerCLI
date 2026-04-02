import java.util.ArrayList;
import java.util.List;

public class TaskManager {
	private List<Task> tasks;

	public TaskManager() {
		tasks = TaskStorage.loadTasks();
	}

	private int generateNextId() {
		int maxId = 0;
		for (Task t : tasks) {
			if (t.id > maxId)
				maxId = t.id;
		}
		return maxId + 1;
	}

	private void printTask(Task t) {
		System.out.println("ID: " + t.id + " | Description: " + t.description + " | Status: " + t.status
				+ " | Created: " + t.createdAt + " | Updated: " + t.updatedAt);
	}

	void addTask(String description) {
		int newId = generateNextId();
		Task t = new Task(newId, description);
		tasks.add(t);
		TaskStorage.saveTasks(tasks);
		System.out.println("Task added with ID: " + newId);

	}

	private Task findTaskById(int id) {
		for (Task t : tasks) {
			if (t.id == id)
				return t;
		}
		return null;
	}

	public void updateTask(int id, String newDescription) {
		Task t = findTaskById(id);
		if (t != null) {
			t.description = newDescription;
			t.updatedAt = java.time.LocalDateTime.now().toString();
			TaskStorage.saveTasks(tasks);
			System.out.println("Task ID " + id + " updated!");
		} else {
			System.out.println("Task ID " + id + " not found!");
		}
	}

	public void deleteTask(int id) {
		Task t = findTaskById(id);
		if (t != null) {
			tasks.remove(t);
			TaskStorage.saveTasks(tasks);
			System.out.println("Task ID " + id + " deleted!");
		} else {
			System.out.println("Task ID " + id + " not found!");
		}
	}

	public void markDone(int id) {
		Task t = findTaskById(id);
		if (t != null) {
			t.status = "done";
			t.updatedAt = java.time.LocalDateTime.now().toString();
			TaskStorage.saveTasks(tasks);
			System.out.println("Task ID " + id + " marked as done!");
		} else {
			System.out.println("Task ID " + id + " not found!");
		}
	}

	public void markInProgress(int id) {
		Task t = findTaskById(id);
		if (t != null) {
			t.status = "in-progress";
			t.updatedAt = java.time.LocalDateTime.now().toString();
			TaskStorage.saveTasks(tasks);
			System.out.println("Task ID " + id + " marked as in-progress!");
		} else {
			System.out.println("Task ID " + id + " not found!");
		}
	}

	public void listAllTasks() {
		if (tasks.isEmpty()) {
			System.out.println("No tasks found.");
			return;
		}
		for (Task t : tasks) {
			printTask(t);
		}
	}

	public void listTasksByStatus(String status) {
		boolean found = false;
		for (Task t : tasks) {
			if (t.status.equalsIgnoreCase(status)) {
				printTask(t);
				found = true;
			}
		}
		if (!found) {
			System.out.println("No tasks with status: " + status);
		}
	}

}
