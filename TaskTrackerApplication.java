import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TaskTrackerApplication {

    private static final ArrayList<Task> tasks = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean stopApplication = false;
        do {
            System.out.println("Started");
            String inpuString = scanner.nextLine();
            List<String> inputs = List.of(inpuString.split(" "));

            if("task-cli".equals(inputs.get(0))) {
                switch(inputs.get(1)) {
                    case "add":
                        doAdd(inputs);
                        break;
                    case "update":
                        doUpdate(inputs);
                        break;
                    case "delete":
                        doDelete(inputs);
                        break;
                    case "mark-in-progress":
                        doMarkInProgress(inputs);
                        break;
                    case "mark-done":
                        doMarkDone(inputs);
                        break;
                    case "list":
                        doList();
                        break;
                    default:
                        break;

                }
            }

            if(inputs.size() == 1 && inputs.get(0).isEmpty()) {
                stopApplication = true;
                System.out.println("Stopped");
            }
        } while(!stopApplication);
        scanner.close();
    }

    private static void doList() {
        System.out.println("-------------- Task List --------------");
        for(var task : tasks) {
            System.out.println(task);
        }
    }

    private static void doAdd(List<String> inputs) {
        String description = getFullDescription(inputs, 2);

        Task task = new Task(description, "todo");
        tasks.add(task);
        System.out.println("Task added successfully (ID: " + task.id + ")");
    }

    private static void doUpdate(List<String> inputs) {
        int id =  Integer.parseInt(inputs.get(2));
        String newDescription = getFullDescription(inputs, 3);
        tasks.stream().filter(task -> task.id == id).findFirst().ifPresent(task -> task.description = newDescription);
        System.out.println("Updated task " + id);
    }

    private static void doMarkDone(List<String> inputs) {
        int id =  Integer.parseInt(inputs.get(2));
        tasks.stream().filter(task -> task.id == id).findFirst().ifPresent(task -> task.status = "done");
        System.out.println("Task " + id + " is marked done.");
    }

    private static void doMarkInProgress(List<String> inputs) {
        System.out.println("doMarkInProgress called.");
        int id = Integer.parseInt(inputs.get(2));
        tasks.stream().filter(task -> task.id == id).findFirst().ifPresent(task -> task.status = "in-progress");
        System.out.println("Task " + id + " is marked in progress.");
    }

    private static void doDelete(List<String> inputs) {
        int id =  Integer.parseInt(inputs.get(2));
        tasks.stream().filter(task -> task.id == id).findFirst().ifPresent(tasks::remove);
        System.out.println("Task " + id + " is deleted.");
    }

    private static String getFullDescription(List<String> inputs, int startingIndex) {
        StringBuilder taskStr = new StringBuilder();
        int n = inputs.size();
        for(int i=startingIndex;i<inputs.size();i++) {
            if(i != n-1) {
                taskStr.append(inputs.get(i)).append(" ");
            } else {
                taskStr.append(inputs.get(i));
            }
        }
        return taskStr.toString().replace("\"", "");
    }


}
