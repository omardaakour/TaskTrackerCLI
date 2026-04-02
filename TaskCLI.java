public class TaskCLI {

    public static void main(String[] args) {

        if (args.length < 1) {
            printUsage();
            return;
        }

        TaskManager manager = new TaskManager();
        String command = args[0].toLowerCase();

        try {
            switch (command) {
                case "add":
                    if (args.length < 2) {
                        System.out.println("Please provide a task description.");
                    } else {
                        String description = joinArgs(args, 1);
                        manager.addTask(description);
                    }
                    break;

                case "update":
                    if (args.length < 3) {
                        System.out.println("Usage: update <id> <new description>");
                    } else {
                        int id = Integer.parseInt(args[1]);
                        String newDesc = joinArgs(args, 2);
                        manager.updateTask(id, newDesc);
                    }
                    break;

                case "delete":
                    if (args.length < 2) {
                        System.out.println("Usage: delete <id>");
                    } else {
                        int id = Integer.parseInt(args[1]);
                        manager.deleteTask(id);
                    }
                    break;

                case "mark-done":
                    if (args.length < 2) {
                        System.out.println("Usage: mark-done <id>");
                    } else {
                        int id = Integer.parseInt(args[1]);
                        manager.markDone(id);
                    }
                    break;

                case "mark-in-progress":
                    if (args.length < 2) {
                        System.out.println("Usage: mark-in-progress <id>");
                    } else {
                        int id = Integer.parseInt(args[1]);
                        manager.markInProgress(id);
                    }
                    break;

                case "list":
                    if (args.length == 1) {
                        manager.listAllTasks();
                    } else {
                        String status = args[1].toLowerCase();
                        manager.listTasksByStatus(status);
                    }
                    break;

                default:
                    System.out.println("Unknown command: " + command);
                    printUsage();
            }
        } catch (NumberFormatException e) {
            System.out.println("ID must be a number.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static String joinArgs(String[] args, int startIndex) {
        StringBuilder sb = new StringBuilder();
        for (int i = startIndex; i < args.length; i++) {
            sb.append(args[i]);
            if (i < args.length - 1) sb.append(" ");
        }
        return sb.toString();
    }

    private static void printUsage() {
        System.out.println("Task CLI Commands:");
        System.out.println("  add <description>");
        System.out.println("  update <id> <new description>");
        System.out.println("  delete <id>");
        System.out.println("  mark-done <id>");
        System.out.println("  mark-in-progress <id>");
        System.out.println("  list [todo|in-progress|done]");
    }
}